package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
final class k extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f5647b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5648e;
    private int f;
    private int g;
    private b h;
    private b i;
    private b j;
    private b k;
    private c l;

    k(g gVar, int i, String str, String str2, String str3, Object obj) {
        super(327680);
        if (gVar.G == null) {
            gVar.G = this;
        } else {
            gVar.H.a = this;
        }
        gVar.H = this;
        this.f5647b = gVar;
        this.c = i;
        this.d = gVar.N(str);
        this.f5648e = gVar.N(str2);
        if (str3 != null) {
            this.f = gVar.N(str3);
        }
        if (obj != null) {
            this.g = gVar.s(obj).a;
        }
    }

    @Override // g2.a.a.j
    public a a(String str, boolean z) {
        d dVar = new d();
        dVar.i(this.f5647b.N(str));
        dVar.i(0);
        b bVar = new b(this.f5647b, true, dVar, dVar, 2);
        if (z) {
            bVar.g = this.h;
            this.h = bVar;
        } else {
            bVar.g = this.i;
            this.i = bVar;
        }
        return bVar;
    }

    @Override // g2.a.a.j
    public void b(c cVar) {
        cVar.c = this.l;
        this.l = cVar;
    }

    @Override // g2.a.a.j
    public void c() {
    }

    @Override // g2.a.a.j
    public a d(int i, u uVar, String str, boolean z) {
        d dVar = new d();
        b.g(i, uVar, dVar);
        dVar.i(this.f5647b.N(str));
        dVar.i(0);
        b bVar = new b(this.f5647b, true, dVar, dVar, dVar.f5636b - 2);
        if (z) {
            bVar.g = this.j;
            this.j = bVar;
        } else {
            bVar.g = this.k;
            this.k = bVar;
        }
        return bVar;
    }

    int e() {
        int iF;
        if (this.g != 0) {
            this.f5647b.N("ConstantValue");
            iF = 16;
        } else {
            iF = 8;
        }
        int i = this.c;
        if ((i & 4096) != 0 && ((this.f5647b.f5639b & 65535) < 49 || (i & 262144) != 0)) {
            this.f5647b.N("Synthetic");
            iF += 6;
        }
        if ((this.c & 131072) != 0) {
            this.f5647b.N("Deprecated");
            iF += 6;
        }
        if (this.f != 0) {
            this.f5647b.N("Signature");
            iF += 8;
        }
        if (this.h != null) {
            this.f5647b.N("RuntimeVisibleAnnotations");
            iF += this.h.f() + 8;
        }
        if (this.i != null) {
            this.f5647b.N("RuntimeInvisibleAnnotations");
            iF += this.i.f() + 8;
        }
        if (this.j != null) {
            this.f5647b.N("RuntimeVisibleTypeAnnotations");
            iF += this.j.f() + 8;
        }
        if (this.k != null) {
            this.f5647b.N("RuntimeInvisibleTypeAnnotations");
            iF += this.k.f() + 8;
        }
        c cVar = this.l;
        return cVar != null ? iF + cVar.b(this.f5647b, null, 0, -1, -1) : iF;
    }

    void f(d dVar) {
        int i = this.c;
        dVar.i(i & (~(((i & 262144) / 64) | 393216)));
        dVar.i(this.d);
        dVar.i(this.f5648e);
        int iA = this.g != 0 ? 1 : 0;
        int i2 = this.c;
        if ((i2 & 4096) != 0 && ((this.f5647b.f5639b & 65535) < 49 || (i2 & 262144) != 0)) {
            iA++;
        }
        if ((this.c & 131072) != 0) {
            iA++;
        }
        if (this.f != 0) {
            iA++;
        }
        if (this.h != null) {
            iA++;
        }
        if (this.i != null) {
            iA++;
        }
        if (this.j != null) {
            iA++;
        }
        if (this.k != null) {
            iA++;
        }
        c cVar = this.l;
        if (cVar != null) {
            iA += cVar.a();
        }
        dVar.i(iA);
        if (this.g != 0) {
            dVar.i(this.f5647b.N("ConstantValue"));
            dVar.g(2);
            dVar.i(this.g);
        }
        int i3 = this.c;
        if ((i3 & 4096) != 0 && ((65535 & this.f5647b.f5639b) < 49 || (i3 & 262144) != 0)) {
            dVar.i(this.f5647b.N("Synthetic"));
            dVar.g(0);
        }
        if ((this.c & 131072) != 0) {
            dVar.i(this.f5647b.N("Deprecated"));
            dVar.g(0);
        }
        if (this.f != 0) {
            dVar.i(this.f5647b.N("Signature"));
            dVar.g(2);
            dVar.i(this.f);
        }
        if (this.h != null) {
            dVar.i(this.f5647b.N("RuntimeVisibleAnnotations"));
            this.h.h(dVar);
        }
        if (this.i != null) {
            dVar.i(this.f5647b.N("RuntimeInvisibleAnnotations"));
            this.i.h(dVar);
        }
        if (this.j != null) {
            dVar.i(this.f5647b.N("RuntimeVisibleTypeAnnotations"));
            this.j.h(dVar);
        }
        if (this.k != null) {
            dVar.i(this.f5647b.N("RuntimeInvisibleTypeAnnotations"));
            this.k.h(dVar);
        }
        c cVar2 = this.l;
        if (cVar2 != null) {
            cVar2.c(this.f5647b, null, 0, -1, -1, dVar);
        }
    }
}
