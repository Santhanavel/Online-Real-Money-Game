package com.gameskraft.fraudsdk.features;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.Signature;
import android.os.Build;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ApkSignaturesOld.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class ApkSignaturesOld extends ContextWrapper {
    private final String HASH_TYPE;
    private String packageThings;
    private String signatureHash;

    public ApkSignaturesOld(Context context) {
        super(context);
        this.HASH_TYPE = "SHA-256";
    }

    private final String CheckCertifcate(Signature[] signatureArr, String str) throws Exception {
        int length = signatureArr.length;
        int i = 0;
        while (i < length) {
            Signature signature = signatureArr[i];
            i++;
            X509Certificate certificate = getCertificate(signature);
            if (certificate == null) {
                return null;
            }
            String strEncoded = encoded(certificate, str);
            String sig = getSig(certificate, str);
            String strName = name(certificate, str);
            StringBuilder sb = new StringBuilder();
            sb.append((Object) str);
            sb.append((Object) strEncoded);
            sb.append((Object) sig);
            sb.append((Object) strName);
            str = sb.toString();
            System.out.println((Object) l.l("FSDK certificate: ", certificate));
            System.out.println((Object) l.l("FSDK publicKey: ", strEncoded));
            System.out.println((Object) l.l("FSDK signature: ", sig));
            System.out.println((Object) l.l("FSDK issuerName: ", strName));
            System.out.println((Object) l.l("FSDK packageThings: ", str));
        }
        return str;
    }

    private final String encoded(X509Certificate x509Certificate, String str) throws Exception {
        try {
            return Base64.encodeToString(MessageDigest.getInstance(this.HASH_TYPE).digest(x509Certificate.getEncoded()), 3);
        } catch (NoSuchAlgorithmException e2) {
            throw new Exception(e2);
        } catch (CertificateEncodingException e3) {
            throw new Exception(e3);
        }
    }

    private final X509Certificate getCertificate(Signature signature) throws Exception {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X509");
            try {
                l.c(certificateFactory);
                Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(byteArrayInputStream);
                if (certificateGenerateCertificate != null) {
                    return (X509Certificate) certificateGenerateCertificate;
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            } catch (CertificateException e2) {
                throw new Exception(e2);
            }
        } catch (CertificateException e3) {
            throw new Exception(e3);
        }
    }

    private final String getSig(X509Certificate x509Certificate, String str) {
        return Base64.encodeToString((byte[]) x509Certificate.getSignature().clone(), 3);
    }

    private final String hash(String str) throws Exception {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(this.HASH_TYPE);
            Charset charset = StandardCharsets.UTF_8;
            l.d(charset, "UTF_8");
            byte[] bytes = str.getBytes(charset);
            l.d(bytes, "this as java.lang.String).getBytes(charset)");
            messageDigest.update(bytes);
            return Base64.encodeToString(messageDigest.digest(), 3);
        } catch (NoSuchAlgorithmException e2) {
            throw new Exception(e2);
        }
    }

    private final String name(X509Certificate x509Certificate, String str) {
        return x509Certificate.getIssuerDN().getName();
    }

    public final String getAppSignature() throws Exception {
        String str = this.signatureHash;
        if (str != null) {
            return str;
        }
        String packageName = getPackageName();
        this.packageThings = packageName;
        try {
            Signature[] apkContentsSigners = Build.VERSION.SDK_INT >= 28 ? getPackageManager().getPackageInfo(packageName, 134217728).signingInfo.getApkContentsSigners() : getPackageManager().getPackageInfo(packageName, 64).signatures;
            if (apkContentsSigners != null && apkContentsSigners.length > 0) {
                String strL = l.l(this.packageThings, Integer.valueOf(apkContentsSigners.length));
                this.packageThings = strL;
                String strCheckCertifcate = CheckCertifcate(apkContentsSigners, strL);
                this.packageThings = strCheckCertifcate;
                String strHash = hash(strCheckCertifcate);
                this.signatureHash = strHash;
                System.out.println((Object) l.l("FSDK signatureHash: ", strHash));
                return this.signatureHash;
            }
            return null;
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }
}
