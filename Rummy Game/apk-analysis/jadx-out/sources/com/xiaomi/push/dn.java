package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public enum dn {
    MISC_CONFIG(1),
    PLUGIN_CONFIG(2);


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f312a;

    dn(int i) {
        this.f312a = i;
    }

    public static dn a(int i) {
        if (i == 1) {
            return MISC_CONFIG;
        }
        if (i != 2) {
            return null;
        }
        return PLUGIN_CONFIG;
    }

    public int a() {
        return this.f312a;
    }
}
