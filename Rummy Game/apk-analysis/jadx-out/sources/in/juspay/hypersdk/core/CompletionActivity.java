package in.juspay.hypersdk.core;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.amazon.apay.hardened.external.model.APayError;
import u.f.a.a;

/* JADX INFO: loaded from: classes3.dex */
public class CompletionActivity extends Activity {
    static final String TAG = "CompletionActivity";

    /* JADX INFO: renamed from: in.juspay.hypersdk.core.CompletionActivity$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType;

        static {
            int[] iArr = new int[APayError.ErrorType.values().length];
            $SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType = iArr;
            try {
                iArr[APayError.ErrorType.AUTH_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType[APayError.ErrorType.PAYMENT_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType[APayError.ErrorType.BROWSING_EXPERIENCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    String getErrorInfo(APayError aPayError) {
        int i = AnonymousClass1.$SwitchMap$com$amazon$apay$hardened$external$model$APayError$ErrorType[aPayError.c().ordinal()];
        if (i == 1) {
            return String.format("Auth Error type: %s\nError Message: %s", "AUTH_ERROR", aPayError);
        }
        if (i != 2) {
            return i != 3 ? "Unknown Apay Error" : String.format("Low memory Error type: %s\nError Message: %s", "Low memory Error", aPayError);
        }
        return String.format("\"Payment Error type: %s\\nError Message: %s", "PAYMENT_ERROR", aPayError);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String errorInfo;
        super.onCreate(bundle);
        try {
            Intent intent = getIntent();
            if (intent == null) {
                sendEmptyResponse("");
                return;
            }
            APayError aPayErrorA = APayError.a(intent);
            if (aPayErrorA == null) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Intent intent2 = new Intent("amazonpay-result");
                    intent2.putExtra(PaymentConstants.SIGNATURE, extras.getString(PaymentConstants.SIGNATURE));
                    intent2.putExtra("transactionId", extras.getString("transactionId"));
                    intent2.putExtra("orderTotalAmount", extras.getString("orderTotalAmount"));
                    intent2.putExtra("reasonCode", extras.getString("reasonCode"));
                    intent2.putExtra("description", extras.getString("description"));
                    intent2.putExtra("transactionDate", extras.getString("transactionDate"));
                    intent2.putExtra("sellerOrderId", extras.getString("sellerOrderId"));
                    intent2.putExtra("customInformation", extras.getString("customInformation"));
                    intent2.putExtra("orderTotalCurrencyCode", extras.getString("orderTotalCurrencyCode"));
                    String string = extras.getString("status", null);
                    if (string != null) {
                        intent2.putExtra("status", string);
                    }
                    a.b(this).d(intent2);
                    finish();
                    return;
                }
                errorInfo = "CANCELLED";
            } else {
                errorInfo = getErrorInfo(aPayErrorA);
            }
            sendEmptyResponse(errorInfo);
        } catch (Exception e2) {
            JuspayLogger.e(TAG, "exception", e2);
            sendEmptyResponse("");
        }
    }

    public void sendEmptyResponse(String str) {
        Intent intent = new Intent("amazonpay-result");
        intent.putExtra("status", str);
        intent.putExtra(PaymentConstants.SIGNATURE, "");
        intent.putExtra("transactionId", "");
        intent.putExtra("orderTotalAmount", "");
        intent.putExtra("reasonCode", "");
        intent.putExtra("description", str);
        intent.putExtra("transactionDate", "");
        intent.putExtra("sellerOrderId", "");
        intent.putExtra("customInformation", "");
        a.b(this).d(intent);
        finish();
    }
}
