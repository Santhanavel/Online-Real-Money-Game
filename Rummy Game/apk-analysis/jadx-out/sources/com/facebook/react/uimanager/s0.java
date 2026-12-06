package com.facebook.react.uimanager;

import java.util.Comparator;

/* JADX INFO: compiled from: ViewAtIndex.java */
/* JADX INFO: loaded from: classes2.dex */
public class s0 {
    public static Comparator<s0> c = new a();
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3200b;

    /* JADX INFO: compiled from: ViewAtIndex.java */
    static class a implements Comparator<s0> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(s0 s0Var, s0 s0Var2) {
            return s0Var.f3200b - s0Var2.f3200b;
        }
    }

    public s0(int i, int i2) {
        this.a = i;
        this.f3200b = i2;
    }

    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != s0.class) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f3200b == s0Var.f3200b && this.a == s0Var.a;
    }

    public String toString() {
        return "[" + this.a + ", " + this.f3200b + "]";
    }
}
