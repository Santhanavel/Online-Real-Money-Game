package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: TopicOperation.java */
/* JADX INFO: loaded from: classes2.dex */
final class c1 {
    private static final Pattern d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4753b;
    private final String c;

    private c1(@TopicOperation.TopicOperations String str, String str2) {
        this.a = d(str2, str);
        this.f4753b = str;
        this.c = str + "!" + str2;
    }

    static c1 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new c1(strArrSplit[0], strArrSplit[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static c1 f(String str) {
        return new c1("S", str);
    }

    public static c1 g(String str) {
        return new c1("U", str);
    }

    public String b() {
        return this.f4753b;
    }

    public String c() {
        return this.a;
    }

    public String e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.a.equals(c1Var.a) && this.f4753b.equals(c1Var.f4753b);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.p.c(this.f4753b, this.a);
    }
}
