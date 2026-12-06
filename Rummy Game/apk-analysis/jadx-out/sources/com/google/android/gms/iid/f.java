package com.google.android.gms.iid;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    private static f a;

    public static synchronized f b() {
        if (a == null) {
            a = new b();
        }
        return a;
    }

    public abstract g<Boolean> a(String str, boolean z);
}
