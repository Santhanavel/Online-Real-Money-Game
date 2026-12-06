package com.google.android.play.core.internal;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes2.dex */
final class i1 extends j1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f4384b;

    public i1(X509Certificate x509Certificate, byte[] bArr) {
        super(x509Certificate);
        this.f4384b = bArr;
    }

    @Override // java.security.cert.Certificate
    public final byte[] getEncoded() throws CertificateEncodingException {
        return this.f4384b;
    }
}
