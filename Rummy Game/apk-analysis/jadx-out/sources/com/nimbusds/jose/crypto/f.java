package com.nimbusds.jose.crypto;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.h;
import com.nimbusds.jose.i;
import java.security.InvalidKeyException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPublicKey;
import java.util.Set;

/* JADX INFO: compiled from: RSASSAVerifier.java */
/* JADX INFO: loaded from: classes2.dex */
public class f extends e implements i {
    private final c c;
    private final RSAPublicKey d;

    public f(RSAPublicKey rSAPublicKey) {
        this(rSAPublicKey, null);
    }

    @Override // com.nimbusds.jose.i
    public boolean a(h hVar, byte[] bArr, com.nimbusds.jose.util.c cVar) throws JOSEException {
        if (!this.c.a(hVar)) {
            return false;
        }
        Signature signatureA = d.a(hVar.e(), b().a());
        try {
            signatureA.initVerify(this.d);
            try {
                signatureA.update(bArr);
                return signatureA.verify(cVar.a());
            } catch (SignatureException unused) {
                return false;
            }
        } catch (InvalidKeyException e2) {
            throw new JOSEException("Invalid public RSA key: " + e2.getMessage(), e2);
        }
    }

    public f(RSAPublicKey rSAPublicKey, Set<String> set) {
        c cVar = new c();
        this.c = cVar;
        if (rSAPublicKey == null) {
            throw new IllegalArgumentException("The public RSA key must not be null");
        }
        this.d = rSAPublicKey;
        cVar.b(set);
    }
}
