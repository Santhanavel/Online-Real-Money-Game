package com.xiaomi.push;

/* JADX INFO: loaded from: classes3.dex */
public enum du {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final int f367a;

    du(int i) {
        this.f367a = i;
    }

    public static du a(int i) {
        if (i == 0) {
            return RegIdExpired;
        }
        if (i == 1) {
            return PackageUnregistered;
        }
        if (i != 2) {
            return null;
        }
        return Init;
    }

    public int a() {
        return this.f367a;
    }
}
