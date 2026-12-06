import type { NextFunction, Request, Response } from 'express';
import jwt from 'jsonwebtoken';
import { env } from '../config/env';
import { HttpError } from '../middleware/errorHandler';

export interface AuthTokenPayload {
  userId: string;
  role: 'player' | 'admin' | 'compliance';
}

export interface AuthenticatedRequest extends Request {
  auth?: AuthTokenPayload;
}

export function signAuthToken(payload: AuthTokenPayload): string {
  return jwt.sign(payload, env.jwtSecret, { expiresIn: '12h' });
}

export function verifyAuthToken(token: string): AuthTokenPayload {
  try {
    return jwt.verify(token, env.jwtSecret) as AuthTokenPayload;
  } catch {
    throw new HttpError(401, 'Invalid or expired authentication token');
  }
}

export function requireAuth(
  req: AuthenticatedRequest,
  _res: Response,
  next: NextFunction,
): void {
  const header = req.headers.authorization;
  if (!header || !header.startsWith('Bearer ')) {
    next(new HttpError(401, 'Missing Bearer token'));
    return;
  }
  const token = header.slice('Bearer '.length).trim();
  req.auth = verifyAuthToken(token);
  next();
}

export function requireRole(allowedRoles: readonly ('admin' | 'compliance')[]) {
  return (req: AuthenticatedRequest, _res: Response, next: NextFunction): void => {
    if (!req.auth) {
      next(new HttpError(401, 'Authentication required'));
      return;
    }
    if (!allowedRoles.includes(req.auth.role as 'admin' | 'compliance')) {
      next(new HttpError(403, 'Insufficient role permissions'));
      return;
    }
    next();
  };
}
