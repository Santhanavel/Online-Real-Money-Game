package defpackage;

import android.util.Base64;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cg {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f1938b = !cg.class.desiredAssertionStatus();
    private static final String a = cg.class.getName();

    enum a {
        HEADER,
        PAYLOAD,
        SIGNATURE
    }

    private String a(String str) throws UnsupportedEncodingException {
        return new String(e(str), "UTF-8");
    }

    private void c(String[] strArr) throws SignatureException, NoSuchAlgorithmException, InvalidKeyException, IOException, CertificateException, NoSuchProviderException {
        if (!d(e(strArr[a.SIGNATURE.ordinal()]), (strArr[a.HEADER.ordinal()].trim() + "." + strArr[a.PAYLOAD.ordinal()].trim()).getBytes("UTF-8"), n1.a())) {
            throw new SecurityException("Decoding fails: signature mismatch!");
        }
    }

    private boolean d(byte[] bArr, byte[] bArr2, Certificate certificate) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, NoSuchProviderException {
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(certificate);
        signature.update(bArr2);
        return signature.verify(bArr);
    }

    private byte[] e(String str) throws UnsupportedEncodingException {
        return Base64.decode(str.trim().getBytes("UTF-8"), 0);
    }

    private String[] f(String str) {
        if (!f1938b && str == null) {
            throw new AssertionError();
        }
        String[] strArrSplit = str.split("[.]");
        if (strArrSplit.length == 3) {
            return strArrSplit;
        }
        throw new IllegalArgumentException("Invalid JWT format");
    }

    public JSONObject b(String str) {
        String str2;
        StringBuilder sb;
        String message;
        if (str == null) {
            return null;
        }
        try {
            String[] strArrF = f(str.trim());
            c(strArrF);
            return new JSONObject(a(strArrF[a.PAYLOAD.ordinal()]));
        } catch (UnsupportedEncodingException e2) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e2.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (IOException e3) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e3.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (IllegalArgumentException e4) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e4.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (SecurityException e5) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e5.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (InvalidKeyException e6) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e6.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (NoSuchAlgorithmException e7) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e7.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (NoSuchProviderException e8) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e8.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (SignatureException e9) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e9.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (CertificateException e10) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e10.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        } catch (JSONException e11) {
            str2 = a;
            sb = new StringBuilder();
            sb.append("Failed to decode: ");
            message = e11.getMessage();
            sb.append(message);
            q1.j(str2, sb.toString());
            return null;
        }
    }
}
