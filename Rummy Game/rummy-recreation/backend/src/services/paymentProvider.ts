import crypto from 'node:crypto';
import { env } from '../config/env';

export interface ProviderOrderInput {
  orderId: string;
  userId: string;
  amountPaise: number;
  currency: string;
}

export interface ProviderOrderResult {
  provider: string;
  providerOrderId: string;
  checkoutSessionToken: string;
}

export interface PaymentProviderAdapter {
  readonly providerName: string;
  createOrder(input: ProviderOrderInput): Promise<ProviderOrderResult>;
  verifyWebhookSignature(rawPayload: string, signature: string): boolean;
  initiateRefund(providerPaymentId: string, amountPaise: number): Promise<{ refundId: string }>;
}

/**
 * Sandbox payment provider adapter.
 * Uses HMAC-SHA256 webhook signatures backed by PAYMENT_WEBHOOK_SECRET.
 */
export class SandboxPaymentProvider implements PaymentProviderAdapter {
  readonly providerName = 'sandbox_gateway';

  async createOrder(input: ProviderOrderInput): Promise<ProviderOrderResult> {
    const providerOrderId = `sbx_ord_${input.orderId}`;
    const checkoutSessionToken = crypto
      .createHmac('sha256', env.paymentWebhookSecret)
      .update(`${providerOrderId}:${input.amountPaise}`)
      .digest('hex');

    return {
      provider: this.providerName,
      providerOrderId,
      checkoutSessionToken,
    };
  }

  verifyWebhookSignature(rawPayload: string, signature: string): boolean {
    if (!signature || !rawPayload) {
      return false;
    }
    const expected = crypto
      .createHmac('sha256', env.paymentWebhookSecret)
      .update(rawPayload)
      .digest('hex');

    const expectedBuf = Buffer.from(expected, 'utf8');
    const providedBuf = Buffer.from(signature, 'utf8');
    if (expectedBuf.length !== providedBuf.length) {
      return false;
    }
    return crypto.timingSafeEqual(expectedBuf, providedBuf);
  }

  async initiateRefund(
    providerPaymentId: string,
    _amountPaise: number,
  ): Promise<{ refundId: string }> {
    return {
      refundId: `sbx_ref_${providerPaymentId}_${crypto.randomUUID().slice(0, 8)}`,
    };
  }
}
