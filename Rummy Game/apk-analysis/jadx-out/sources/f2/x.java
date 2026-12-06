package f2;

import in.juspay.hypersdk.core.Labels;
import java.util.Arrays;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class x {
    public final byte[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5624b;
    public int c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5625e;
    public x f;
    public x g;

    public x() {
        this.a = new byte[8192];
        this.f5625e = true;
        this.d = false;
    }

    public final void a() {
        int i = 0;
        if (!(this.g != this)) {
            throw new IllegalStateException("cannot compact".toString());
        }
        x xVar = this.g;
        kotlin.u.d.l.c(xVar);
        if (xVar.f5625e) {
            int i2 = this.c - this.f5624b;
            x xVar2 = this.g;
            kotlin.u.d.l.c(xVar2);
            int i3 = 8192 - xVar2.c;
            x xVar3 = this.g;
            kotlin.u.d.l.c(xVar3);
            if (!xVar3.d) {
                x xVar4 = this.g;
                kotlin.u.d.l.c(xVar4);
                i = xVar4.f5624b;
            }
            if (i2 > i3 + i) {
                return;
            }
            x xVar5 = this.g;
            kotlin.u.d.l.c(xVar5);
            g(xVar5, i2);
            b();
            y.b(this);
        }
    }

    public final x b() {
        x xVar = this.f;
        if (xVar == this) {
            xVar = null;
        }
        x xVar2 = this.g;
        kotlin.u.d.l.c(xVar2);
        xVar2.f = this.f;
        x xVar3 = this.f;
        kotlin.u.d.l.c(xVar3);
        xVar3.g = this.g;
        this.f = null;
        this.g = null;
        return xVar;
    }

    public final x c(x xVar) {
        kotlin.u.d.l.e(xVar, "segment");
        xVar.g = this;
        xVar.f = this.f;
        x xVar2 = this.f;
        kotlin.u.d.l.c(xVar2);
        xVar2.g = xVar;
        this.f = xVar;
        return xVar;
    }

    public final x d() {
        this.d = true;
        return new x(this.a, this.f5624b, this.c, true, false);
    }

    public final x e(int i) {
        x xVarC;
        if (!(i > 0 && i <= this.c - this.f5624b)) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (i >= 1024) {
            xVarC = d();
        } else {
            xVarC = y.c();
            byte[] bArr = this.a;
            byte[] bArr2 = xVarC.a;
            int i2 = this.f5624b;
            kotlin.collections.f.e(bArr, bArr2, 0, i2, i2 + i, 2, null);
        }
        xVarC.c = xVarC.f5624b + i;
        this.f5624b += i;
        x xVar = this.g;
        kotlin.u.d.l.c(xVar);
        xVar.c(xVarC);
        return xVarC;
    }

    public final x f() {
        byte[] bArr = this.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        kotlin.u.d.l.d(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
        return new x(bArrCopyOf, this.f5624b, this.c, false, true);
    }

    public final void g(x xVar, int i) {
        kotlin.u.d.l.e(xVar, "sink");
        if (!xVar.f5625e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i2 = xVar.c;
        if (i2 + i > 8192) {
            if (xVar.d) {
                throw new IllegalArgumentException();
            }
            int i3 = xVar.f5624b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = xVar.a;
            kotlin.collections.f.e(bArr, bArr, 0, i3, i2, 2, null);
            xVar.c -= xVar.f5624b;
            xVar.f5624b = 0;
        }
        byte[] bArr2 = this.a;
        byte[] bArr3 = xVar.a;
        int i4 = xVar.c;
        int i5 = this.f5624b;
        kotlin.collections.f.c(bArr2, bArr3, i4, i5, i5 + i);
        xVar.c += i;
        this.f5624b += i;
    }

    public x(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        kotlin.u.d.l.e(bArr, Labels.Device.DATA);
        this.a = bArr;
        this.f5624b = i;
        this.c = i2;
        this.d = z;
        this.f5625e = z2;
    }
}
