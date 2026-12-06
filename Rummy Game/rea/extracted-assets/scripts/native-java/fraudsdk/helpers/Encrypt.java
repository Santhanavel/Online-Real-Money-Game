package com.gameskraft.fraudsdk.helpers;

import android.os.Build;
import android.util.Base64;
import in.juspay.hypersdk.core.Labels;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.d;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Encrypt.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class Encrypt {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: Encrypt.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String createHmacSha256(byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException {
            l.e(bArr, Labels.Device.DATA);
            l.e(str, "key");
            Mac mac = Mac.getInstance("HmacSHA256");
            byte[] bytes = str.getBytes(d.f5844b);
            l.d(bytes, "this as java.lang.String).getBytes(charset)");
            mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
            if (Build.VERSION.SDK_INT <= 25) {
                return Base64.decode(mac.doFinal(bArr), 0).toString();
            }
            String strEncodeToString = java.util.Base64.getEncoder().encodeToString(mac.doFinal(bArr));
            l.d(strEncodeToString, "getEncoder().encodeToStr…sha256Hmac.doFinal(data))");
            return strEncodeToString;
        }
    }

    public static final String createHmacSha256(byte[] bArr, String str) {
        return Companion.createHmacSha256(bArr, str);
    }
}
