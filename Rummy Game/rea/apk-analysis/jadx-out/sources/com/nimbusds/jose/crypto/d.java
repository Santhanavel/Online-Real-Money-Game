package com.nimbusds.jose.crypto;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.g;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* JADX INFO: compiled from: RSASSA.java */
/* JADX INFO: loaded from: classes2.dex */
class d {
    protected static Signature a(g gVar, Provider provider) throws JOSEException {
        String str;
        String str2;
        PSSParameterSpec pSSParameterSpec = null;
        if (gVar.equals(g.f)) {
            str2 = "SHA256withRSA";
        } else if (gVar.equals(g.g)) {
            str2 = "SHA384withRSA";
        } else if (gVar.equals(g.h)) {
            str2 = "SHA512withRSA";
        } else {
            if (gVar.equals(g.l)) {
                pSSParameterSpec = new PSSParameterSpec("SHA256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1);
                str = "SHA256withRSAandMGF1";
            } else if (gVar.equals(g.m)) {
                pSSParameterSpec = new PSSParameterSpec("SHA384", "MGF1", MGF1ParameterSpec.SHA384, 48, 1);
                str = "SHA384withRSAandMGF1";
            } else {
                if (!gVar.equals(g.n)) {
                    throw new JOSEException(a.b(gVar, e.f5077b));
                }
                pSSParameterSpec = new PSSParameterSpec("SHA512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1);
                str = "SHA512withRSAandMGF1";
            }
            str2 = str;
        }
        try {
            Signature signature = provider != null ? Signature.getInstance(str2, provider) : Signature.getInstance(str2);
            if (pSSParameterSpec != null) {
                try {
                    signature.setParameter(pSSParameterSpec);
                } catch (InvalidAlgorithmParameterException e2) {
                    throw new JOSEException("Invalid RSASSA-PSS salt length parameter: " + e2.getMessage(), e2);
                }
            }
            return signature;
        } catch (NoSuchAlgorithmException e3) {
            throw new JOSEException("Unsupported RSASSA algorithm: " + e3.getMessage(), e3);
        }
    }
}
