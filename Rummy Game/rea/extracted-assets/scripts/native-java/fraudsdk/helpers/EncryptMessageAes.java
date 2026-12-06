package com.gameskraft.fraudsdk.helpers;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.d;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: EncryptMessageAes.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class EncryptMessageAes {
    public static final Companion Companion = new Companion(null);
    private static byte[] key;
    private static SecretKeySpec secretKey;

    /* JADX INFO: compiled from: EncryptMessageAes.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String decrypt(String str, String str2) {
            l.e(str2, "secret");
            try {
                setKey(str2);
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5PADDING");
                cipher.init(2, EncryptMessageAes.secretKey);
                byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str, 3));
                l.d(bArrDoFinal, "cipher.doFinal(cipherText)");
                return new String(bArrDoFinal, d.f5844b);
            } catch (Exception e2) {
                System.out.println((Object) l.l("Error while decrypting: ", e2));
                return null;
            }
        }

        public final String encrypt(String str, String str2) {
            l.e(str, "strToEncrypt");
            l.e(str2, "secret");
            try {
                setKey(str2);
                Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                cipher.init(1, EncryptMessageAes.secretKey);
                Charset charsetForName = Charset.forName("UTF-8");
                l.d(charsetForName, "forName(charsetName)");
                byte[] bytes = str.getBytes(charsetForName);
                l.d(bytes, "this as java.lang.String).getBytes(charset)");
                return Base64.encodeToString(cipher.doFinal(bytes), 3);
            } catch (Exception e2) {
                System.out.println((Object) l.l("Error while encrypting: ", e2));
                return null;
            }
        }

        public final void setKey(String str) {
            l.e(str, "myKey");
            try {
                Charset charsetForName = Charset.forName("UTF-8");
                l.d(charsetForName, "forName(charsetName)");
                byte[] bytes = str.getBytes(charsetForName);
                l.d(bytes, "this as java.lang.String).getBytes(charset)");
                EncryptMessageAes.key = bytes;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                byte[] bArr = EncryptMessageAes.key;
                if (bArr == null) {
                    l.q("key");
                    throw null;
                }
                byte[] bArrDigest = messageDigest.digest(bArr);
                l.d(bArrDigest, "sha.digest(key)");
                EncryptMessageAes.key = bArrDigest;
                byte[] bArr2 = EncryptMessageAes.key;
                if (bArr2 == null) {
                    l.q("key");
                    throw null;
                }
                byte[] bArrCopyOf = Arrays.copyOf(bArr2, 16);
                l.d(bArrCopyOf, "copyOf(key, 16)");
                EncryptMessageAes.key = bArrCopyOf;
                byte[] bArr3 = EncryptMessageAes.key;
                if (bArr3 != null) {
                    EncryptMessageAes.secretKey = new SecretKeySpec(bArr3, "AES");
                } else {
                    l.q("key");
                    throw null;
                }
            } catch (NoSuchAlgorithmException e2) {
                e2.printStackTrace();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}
