package g2.a.a;

/* JADX INFO: loaded from: classes4.dex */
class n {
    p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f5652b;
    p c;
    String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f5653e;
    n f;

    n() {
    }

    static n a(n nVar, p pVar, p pVar2) {
        if (nVar == null) {
            return null;
        }
        nVar.f = a(nVar.f, pVar, pVar2);
        int i = nVar.a.c;
        int i2 = nVar.f5652b.c;
        int i3 = pVar.c;
        int i4 = pVar2 == null ? Integer.MAX_VALUE : pVar2.c;
        if (i3 >= i2 || i4 <= i) {
            return nVar;
        }
        if (i3 <= i) {
            if (i4 >= i2) {
                return nVar.f;
            }
            nVar.a = pVar2;
            return nVar;
        }
        if (i4 >= i2) {
            nVar.f5652b = pVar;
            return nVar;
        }
        n nVar2 = new n();
        nVar2.a = pVar2;
        nVar2.f5652b = nVar.f5652b;
        nVar2.c = nVar.c;
        nVar2.d = nVar.d;
        nVar2.f5653e = nVar.f5653e;
        nVar2.f = nVar.f;
        nVar.f5652b = pVar;
        nVar.f = nVar2;
        return nVar;
    }
}
