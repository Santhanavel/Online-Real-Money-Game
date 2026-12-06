package defpackage;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes3.dex */
class j2 {
    private static final String d = "j2";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static j2 f5811e;
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5812b;
    private String c;

    private j2() {
    }

    private String c(String str, String str2) throws NoSuchAlgorithmException {
        return "S256".equalsIgnoreCase(str2) ? d(MessageDigest.getInstance("SHA-256").digest(str.getBytes())) : str;
    }

    private String d(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    public static j2 e() {
        if (f5811e == null) {
            f5811e = new j2();
        }
        return f5811e;
    }

    @SuppressLint({"TrulyRandom"})
    private byte[] f() {
        byte[] bArr = new byte[32];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    private String g() {
        return d(f());
    }

    public Bundle a() {
        String strG = g();
        this.a = strG;
        try {
            this.f5812b = "S256";
            this.c = c(strG, "S256");
        } catch (NoSuchAlgorithmException e2) {
            q1.e(d, "Error generating Proof Key parmeter", e2);
            this.f5812b = "plain";
            this.c = this.a;
        }
        Bundle bundle = new Bundle();
        bundle.putString("code_challenge_method", this.f5812b);
        bundle.putString("code_challenge", this.c);
        return bundle;
    }

    public String b() {
        return this.a;
    }
}
