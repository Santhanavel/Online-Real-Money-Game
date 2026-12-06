package org.webrtc;

/* JADX INFO: compiled from: Size.java */
/* JADX INFO: loaded from: classes4.dex */
public class q1 {
    public int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6887b;

    public q1(int i, int i2) {
        this.a = i;
        this.f6887b = i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return this.a == q1Var.a && this.f6887b == q1Var.f6887b;
    }

    public int hashCode() {
        return (this.a * 65537) + 1 + this.f6887b;
    }

    public String toString() {
        return this.a + "x" + this.f6887b;
    }
}
