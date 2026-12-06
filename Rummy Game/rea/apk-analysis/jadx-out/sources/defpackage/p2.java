package defpackage;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class p2 {
    private static final String a = "p2";

    public static String a(String[] strArr) {
        return TextUtils.join(" ", strArr);
    }

    public static String[] b(String str) {
        q1.i(a, "Extracting scope string array from " + str);
        return str.contains(" ") ? TextUtils.split(str, " ") : TextUtils.split(str, "\\+");
    }
}
