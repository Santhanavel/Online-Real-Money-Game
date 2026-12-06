package u1;

import android.util.Base64;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Hex;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static Mac a;

    static {
        try {
            a = Mac.getInstance("HmacSHA384");
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static String a(String str, t1.a aVar) throws JSONException {
        String strValueOf = String.valueOf(aVar.d.get("x-amz-date"));
        String str2 = strValueOf.split("T")[0];
        StringBuilder sb = new StringBuilder();
        sb.append(aVar.d.get("x-amz-algorithm"));
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append(strValueOf);
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append(str2 + "/eu-west-1/AmazonPay/aws4_request");
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aVar.a);
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(aVar.f7003b);
        sb2.append(aVar.c);
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(c.b(aVar.d));
        sb2.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        JSONObject jSONObject = aVar.f7004e;
        sb2.append(jSONObject == null ? "" : c.b(c.d(jSONObject)));
        String string = sb2.toString();
        Timber.i("AWS4 Canonical request: %s", new Object[]{string});
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-384");
            messageDigest.reset();
            messageDigest.update(string.getBytes());
            sb.append(new String(Hex.encodeHex(messageDigest.digest())));
            return new String(Base64.encode(b(b(b(b(b(("AWS4" + new String(b.b(str))).getBytes(), strValueOf.split("T")[0]), "eu-west-1"), "AmazonPay"), "aws4_request"), sb.toString()), 9));
        } catch (NoSuchAlgorithmException e2) {
            throw new IllegalArgumentException("Exception occurred while creating digest of request:{}" + string, e2);
        }
    }

    public static byte[] b(byte[] bArr, String str) {
        try {
            a.init(new SecretKeySpec(bArr, "HmacSHA384"));
            return a.doFinal(str.getBytes());
        } catch (InvalidKeyException e2) {
            throw new IllegalArgumentException("Invalid key exception while mac init:" + str, e2);
        }
    }
}
