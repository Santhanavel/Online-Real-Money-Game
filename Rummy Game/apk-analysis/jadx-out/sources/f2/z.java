package f2;

/* JADX INFO: compiled from: SegmentedByteString.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class z extends i {
    private final transient byte[][] f;
    private final transient int[] g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(byte[][] bArr, int[] iArr) {
        super(i.d.g());
        kotlin.u.d.l.e(bArr, "segments");
        kotlin.u.d.l.e(iArr, "directory");
        this.f = bArr;
        this.g = iArr;
    }

    private final i F() {
        return new i(y());
    }

    @Override // f2.i
    public void A(f fVar, int i, int i2) {
        kotlin.u.d.l.e(fVar, "buffer");
        int i3 = i + i2;
        int iB = f2.e0.e.b(this, i);
        while (i < i3) {
            int i4 = iB == 0 ? 0 : B()[iB - 1];
            int i5 = B()[iB] - i4;
            int i6 = B()[C().length + iB];
            int iMin = Math.min(i3, i5 + i4) - i;
            int i7 = i6 + (i - i4);
            x xVar = new x(C()[iB], i7, i7 + iMin, true, false);
            x xVar2 = fVar.a;
            if (xVar2 == null) {
                xVar.g = xVar;
                xVar.f = xVar;
                fVar.a = xVar;
            } else {
                kotlin.u.d.l.c(xVar2);
                x xVar3 = xVar2.g;
                kotlin.u.d.l.c(xVar3);
                xVar3.c(xVar);
            }
            i += iMin;
            iB++;
        }
        fVar.F0(fVar.J0() + ((long) i2));
    }

    public final int[] B() {
        return this.g;
    }

    public final byte[][] C() {
        return this.f;
    }

    @Override // f2.i
    public String a() {
        return F().a();
    }

    @Override // f2.i
    public i d(String str) {
        kotlin.u.d.l.e(str, "algorithm");
        return f2.e0.b.e(this, str);
    }

    @Override // f2.i
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (iVar.v() == v() && p(0, iVar, 0, v())) {
                return true;
            }
        }
        return false;
    }

    @Override // f2.i
    public int hashCode() {
        int iH = h();
        if (iH != 0) {
            return iH;
        }
        int length = C().length;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (i < length) {
            int i4 = B()[length + i];
            int i5 = B()[i];
            byte[] bArr = C()[i];
            int i6 = (i5 - i3) + i4;
            while (i4 < i6) {
                i2 = (i2 * 31) + bArr[i4];
                i4++;
            }
            i++;
            i3 = i5;
        }
        r(i2);
        return i2;
    }

    @Override // f2.i
    public int i() {
        return B()[C().length - 1];
    }

    @Override // f2.i
    public String k() {
        return F().k();
    }

    @Override // f2.i
    public byte[] l() {
        return y();
    }

    @Override // f2.i
    public byte m(int i) {
        c.b(B()[C().length - 1], i, 1L);
        int iB = f2.e0.e.b(this, i);
        return C()[iB][(i - (iB == 0 ? 0 : B()[iB - 1])) + B()[C().length + iB]];
    }

    @Override // f2.i
    public boolean p(int i, i iVar, int i2, int i3) {
        kotlin.u.d.l.e(iVar, "other");
        if (i < 0 || i > v() - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iB = f2.e0.e.b(this, i);
        while (i < i4) {
            int i5 = iB == 0 ? 0 : B()[iB - 1];
            int i6 = B()[iB] - i5;
            int i7 = B()[C().length + iB];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!iVar.q(i2, C()[iB], i7 + (i - i5), iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iB++;
        }
        return true;
    }

    @Override // f2.i
    public boolean q(int i, byte[] bArr, int i2, int i3) {
        kotlin.u.d.l.e(bArr, "other");
        if (i < 0 || i > v() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int i4 = i3 + i;
        int iB = f2.e0.e.b(this, i);
        while (i < i4) {
            int i5 = iB == 0 ? 0 : B()[iB - 1];
            int i6 = B()[iB] - i5;
            int i7 = B()[C().length + iB];
            int iMin = Math.min(i4, i6 + i5) - i;
            if (!c.a(C()[iB], i7 + (i - i5), bArr, i2, iMin)) {
                return false;
            }
            i2 += iMin;
            i += iMin;
            iB++;
        }
        return true;
    }

    @Override // f2.i
    public String toString() {
        return F().toString();
    }

    @Override // f2.i
    public i x() {
        return F().x();
    }

    @Override // f2.i
    public byte[] y() {
        byte[] bArr = new byte[v()];
        int length = C().length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int i4 = B()[length + i];
            int i5 = B()[i];
            int i6 = i5 - i2;
            kotlin.collections.f.c(C()[i], bArr, i3, i4, i4 + i6);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }
}
