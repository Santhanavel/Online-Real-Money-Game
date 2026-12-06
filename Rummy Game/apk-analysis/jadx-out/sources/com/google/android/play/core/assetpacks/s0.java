package com.google.android.play.core.assetpacks;

/* JADX INFO: loaded from: classes2.dex */
final class s0 extends RuntimeException {
    final int a;

    s0(String str) {
        super(str);
        this.a = -1;
    }

    s0(String str, int i) {
        super(str);
        this.a = i;
    }

    s0(String str, Exception exc) {
        super(str, exc);
        this.a = -1;
    }

    s0(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
