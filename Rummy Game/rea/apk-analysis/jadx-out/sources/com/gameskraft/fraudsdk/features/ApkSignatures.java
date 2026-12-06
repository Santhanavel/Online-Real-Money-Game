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
import kotlin.text.d;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ApkSignatures.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class ApkSignatures extends ContextWrapper {
    private final String HASH_TYPE;
    private String packageThings;
    private String signatureHash;

    public ApkSignatures(Context context) {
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
            byte[] bytes = null;
            if (certificate == null) {
                return null;
            }
            String strEncoded = encoded(certificate, str);
            String sig = getSig(certificate, str);
            String strName = name(certificate, str);
            if (sig != null) {
                sig.hashCode();
            }
            if (sig != null) {
                bytes = sig.getBytes(d.f5844b);
                l.d(bytes, "this as java.lang.String).getBytes(charset)");
            }
            getSHA1(bytes);
            StringBuilder sb = new StringBuilder();
            sb.append((Object) str);
            sb.append((Object) strEncoded);
            sb.append((Object) sig);
            sb.append((Object) strName);
            str = sb.toString();
        }
        return str;
    }

    private final String encoded(X509Certificate x509Certificate, String str) throws Exception {
        try {
            return Base64.encodeToString(MessageDigest.getInstance("SHA1").digest(x509Certificate.getEncoded()), 3);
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

    public final String bytesToHex(byte[] bArr) {
        l.e(bArr, "bytes");
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int length = bArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = bArr[i] & 255;
            int i4 = i * 2;
            cArr2[i4] = cArr[i3 >>> 4];
            cArr2[i4 + 1] = cArr[i3 & 15];
            i = i2;
        }
        return new String(cArr2);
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
                String strCheckCertifcate = CheckCertifcate(apkContentsSigners, this.packageThings);
                this.packageThings = strCheckCertifcate;
                String strHash = hash(strCheckCertifcate);
                this.signatureHash = strHash;
                return strHash;
            }
            return null;
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }

    public final String getSHA1(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        l.d(bArrDigest, "hashtext");
        return bytesToHex(bArrDigest);
    }
}
