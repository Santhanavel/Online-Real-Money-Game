package in.juspay.hypersdk.security;

import android.os.Build;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JOSEUtils {
    public static RSAPublicKey JWKtoRSAPublicKey(JSONObject jSONObject) throws JSONException {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(1, Base64Codec.decode(jSONObject.getString("n"))), new BigInteger(1, Base64Codec.decode(jSONObject.getString("e")))));
    }

    public static void assertIfMatches(String str, String str2) throws Exception {
        if (str.equals(str2)) {
            return;
        }
        throw new Exception("Assert failed, org=" + str + ", expected=" + str2);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    public static void assertIfSupportedEncAlg(String str) throws Exception {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != -1868738169) {
            if (iHashCode != -890830960) {
                if (iHashCode == -565207670 && str.equals("RSA-OAEP")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (str.equals("RSA-OAEP-256")) {
                b2 = 2;
            } else {
                b2 = -1;
            }
        } else if (str.equals("RSA1_5")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0 || b2 == 1 || b2 == 2) {
            return;
        }
        throw new Exception("Not supported signing alg " + str);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0024  */
    public static void assertIfSupportedSigningAlg(String str) throws Exception {
        byte b2;
        int iHashCode = str.hashCode();
        if (iHashCode != 78251122) {
            if (iHashCode == 78253877 && str.equals("RS512")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (str.equals("RS256")) {
            b2 = 0;
        } else {
            b2 = -1;
        }
        if (b2 == 0 || b2 == 1) {
            return;
        }
        throw new Exception("Not supported signing alg " + str);
    }

    public static byte[] concat(byte[]... bArr) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                for (byte[] bArr2 : bArr) {
                    if (bArr2 != null) {
                        byteArrayOutputStream.write(bArr2);
                    }
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException e2) {
            throw new IllegalStateException(e2.getMessage(), e2);
        }
    }

    public static String extractKey(String str, String str2) throws Exception {
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        throw new Exception("JWS Sign - header missing " + str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003e  */
    public static String getJavaAlg(String str) throws Exception {
        byte b2;
        switch (str) {
            case "RSA1_5":
                b2 = 2;
                break;
            case "RSA-OAEP-256":
                b2 = 4;
                break;
            case "RSA-OAEP":
                b2 = 3;
                break;
            case "RS256":
                b2 = 0;
                break;
            case "RS512":
                b2 = 1;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return "SHA256withRSA";
        }
        if (b2 == 1) {
            return "SHA512withRSA";
        }
        if (b2 == 2) {
            return "RSA/ECB/PKCS1Padding";
        }
        if (b2 == 3) {
            return "RSA/ECB/OAEPWithSHA-1AndMGF1Padding";
        }
        if (b2 == 4) {
            return "RSA/ECB/OAEPWithSHA-256AndMGF1Padding";
        }
        throw new Exception("Not supported signing alg " + str);
    }

    public static JSONObject jweDecrypt(String str, PrivateKey privateKey) throws Exception {
        AlgorithmParameterSpec gCMParameterSpec;
        if (Build.VERSION.SDK_INT < 19) {
            throw new Exception("Android API Version below 19 is not supported");
        }
        String[] strArrSplit = str.split("\\.");
        String str2 = new String(Base64Codec.decode(strArrSplit[0]));
        String strExtractKey = extractKey("alg", str2);
        assertIfSupportedEncAlg(strExtractKey);
        assertIfMatches(extractKey("enc", str2), "A256GCM");
        new SecureRandom().nextBytes(new byte[2048]);
        String str3 = strArrSplit[1];
        Cipher cipher = Cipher.getInstance(getJavaAlg(strExtractKey));
        cipher.init(2, privateKey);
        SecretKeySpec secretKeySpec = new SecretKeySpec(cipher.doFinal(Base64Codec.decode(str3)), "AES");
        byte[] bytes = Base64Codec.encodeToString(str2.getBytes(StandardCharsets.UTF_8), true).getBytes(StandardCharsets.US_ASCII);
        SecretKeySpec secretKeySpec2 = new SecretKeySpec(secretKeySpec.getEncoded(), "AES");
        Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
        try {
            gCMParameterSpec = Build.VERSION.SDK_INT <= 23 ? new IvParameterSpec(Base64Codec.decode(strArrSplit[2])) : new GCMParameterSpec(128, Base64Codec.decode(strArrSplit[2]));
        } catch (Exception unused) {
            gCMParameterSpec = new GCMParameterSpec(128, Base64Codec.decode(strArrSplit[2]));
        }
        cipher2.init(2, secretKeySpec2, gCMParameterSpec);
        cipher2.updateAAD(bytes);
        byte[] bArrDoFinal = cipher2.doFinal(concat(Base64Codec.decode(strArrSplit[3]), Base64Codec.decode(strArrSplit[4])));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("headers", str2);
        jSONObject.put(PaymentConstants.PAYLOAD, new String(bArrDoFinal));
        return jSONObject;
    }

    public static String jweEncrypt(String str, String str2, byte[] bArr) {
        return jweEncrypt(str.getBytes(StandardCharsets.UTF_8), str2, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr)));
    }

    public static String jweEncrypt(byte[] bArr, String str, RSAPublicKey rSAPublicKey) throws Exception {
        AlgorithmParameterSpec gCMParameterSpec;
        byte[] iv;
        if (Build.VERSION.SDK_INT < 19) {
            throw new Exception("Android API Version below 19 is not supported");
        }
        String strExtractKey = extractKey("alg", str);
        assertIfSupportedEncAlg(strExtractKey);
        assertIfMatches(extractKey("enc", str), "A256GCM");
        byte[] bArr2 = new byte[32];
        new SecureRandom().nextBytes(bArr2);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        Cipher cipher = Cipher.getInstance(getJavaAlg(strExtractKey));
        cipher.init(1, rSAPublicKey);
        String strEncodeToString = Base64Codec.encodeToString(cipher.doFinal(secretKeySpec.getEncoded()), true);
        byte[] bytes = Base64Codec.encodeToString(str.getBytes(StandardCharsets.UTF_8), true).getBytes(StandardCharsets.US_ASCII);
        byte[] bArr3 = new byte[12];
        new SecureRandom().nextBytes(bArr3);
        Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
        try {
            gCMParameterSpec = Build.VERSION.SDK_INT <= 23 ? new IvParameterSpec(bArr3) : new GCMParameterSpec(128, bArr3);
        } catch (Exception unused) {
            gCMParameterSpec = new GCMParameterSpec(128, bArr3);
        }
        cipher2.init(1, secretKeySpec, gCMParameterSpec);
        cipher2.updateAAD(bytes);
        byte[] bArrDoFinal = cipher2.doFinal(bArr);
        int length = bArrDoFinal.length - 16;
        byte[] bArrSubArray = subArray(bArrDoFinal, 0, length);
        byte[] bArrSubArray2 = subArray(bArrDoFinal, length, 16);
        try {
            iv = Build.VERSION.SDK_INT <= 23 ? ((IvParameterSpec) cipher2.getParameters().getParameterSpec(IvParameterSpec.class)).getIV() : ((GCMParameterSpec) cipher2.getParameters().getParameterSpec(GCMParameterSpec.class)).getIV();
        } catch (Exception unused2) {
            iv = ((GCMParameterSpec) cipher2.getParameters().getParameterSpec(GCMParameterSpec.class)).getIV();
        }
        return Base64Codec.encodeToString(str.getBytes(StandardCharsets.UTF_8), true) + "." + strEncodeToString + "." + Base64Codec.encodeToString(iv, true) + "." + Base64Codec.encodeToString(bArrSubArray, true) + "." + Base64Codec.encodeToString(bArrSubArray2, true);
    }

    public static String jwsSign(String str, String str2, PrivateKey privateKey) throws Exception {
        String str3 = Base64Codec.encodeToString(str2.getBytes(StandardCharsets.UTF_8), true) + "." + Base64Codec.encodeToString(str.getBytes(StandardCharsets.UTF_8), true);
        String strExtractKey = extractKey("alg", str2);
        assertIfSupportedSigningAlg(strExtractKey);
        Signature signature = Signature.getInstance(getJavaAlg(strExtractKey));
        signature.initSign(privateKey);
        signature.update(str3.getBytes(StandardCharsets.UTF_8));
        return str3 + "." + Base64Codec.encodeToString(signature.sign(), true);
    }

    public static boolean jwsVerify(String str, byte[] bArr) throws Exception {
        RSAPublicKey rSAPublicKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(bArr));
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 3) {
            throw new Exception("JWS Verify - mandatory params missing " + strArrSplit.length);
        }
        String str2 = strArrSplit[0] + "." + strArrSplit[1];
        String strExtractKey = extractKey("alg", new String(Base64Codec.decode(strArrSplit[0])));
        assertIfSupportedSigningAlg(strExtractKey);
        Signature signature = Signature.getInstance(getJavaAlg(strExtractKey));
        signature.initVerify(rSAPublicKey);
        signature.update(str2.getBytes(StandardCharsets.UTF_8));
        return signature.verify(Base64Codec.decode(strArrSplit[2]));
    }

    public static byte[] subArray(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }
}
