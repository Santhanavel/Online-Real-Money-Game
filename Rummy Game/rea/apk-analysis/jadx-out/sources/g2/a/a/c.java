package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    byte[] f5635b;
    c c;

    protected c(String str) {
        this.a = str;
    }

    final int a() {
        int i = 0;
        for (c cVar = this; cVar != null; cVar = cVar.c) {
            i++;
        }
        return i;
    }

    final int b(g gVar, byte[] bArr, int i, int i2, int i3) {
        int i4 = 0;
        for (c cVar = this; cVar != null; cVar = cVar.c) {
            gVar.N(cVar.a);
            i4 += cVar.g(gVar, bArr, i, i2, i3).f5636b + 6;
        }
        return i4;
    }

    final void c(g gVar, byte[] bArr, int i, int i2, int i3, d dVar) {
        for (c cVar = this; cVar != null; cVar = cVar.c) {
            d dVarG = cVar.g(gVar, bArr, i, i2, i3);
            dVar.i(gVar.N(cVar.a));
            dVar.g(dVarG.f5636b);
            dVar.f(dVarG.a, 0, dVarG.f5636b);
        }
    }

    protected p[] d() {
        return null;
    }

    public boolean e() {
        return false;
    }

    protected c f(e eVar, int i, int i2, char[] cArr, int i3, p[] pVarArr) {
        c cVar = new c(this.a);
        byte[] bArr = new byte[i2];
        cVar.f5635b = bArr;
        System.arraycopy(eVar.a, i, bArr, 0, i2);
        return cVar;
    }

    protected d g(g gVar, byte[] bArr, int i, int i2, int i3) {
        d dVar = new d();
        byte[] bArr2 = this.f5635b;
        dVar.a = bArr2;
        dVar.f5636b = bArr2.length;
        return dVar;
    }
}
