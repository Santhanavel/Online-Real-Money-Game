package androidx.cardview.a;

import android.content.res.ColorStateList;

/* JADX INFO: compiled from: CardViewApi21Impl.java */
/* JADX INFO: loaded from: classes.dex */
class c implements f {
    c() {
    }

    private g n(e eVar) {
        return (g) eVar.e();
    }

    @Override // androidx.cardview.a.f
    public void a(e eVar, float f) {
        n(eVar).h(f);
    }

    @Override // androidx.cardview.a.f
    public float b(e eVar) {
        return eVar.f().getElevation();
    }

    @Override // androidx.cardview.a.f
    public float c(e eVar) {
        return n(eVar).d();
    }

    @Override // androidx.cardview.a.f
    public void d(e eVar) {
        m(eVar, f(eVar));
    }

    @Override // androidx.cardview.a.f
    public void e(e eVar, float f) {
        eVar.f().setElevation(f);
    }

    @Override // androidx.cardview.a.f
    public float f(e eVar) {
        return n(eVar).c();
    }

    @Override // androidx.cardview.a.f
    public ColorStateList g(e eVar) {
        return n(eVar).b();
    }

    @Override // androidx.cardview.a.f
    public void h() {
    }

    @Override // androidx.cardview.a.f
    public float i(e eVar) {
        return c(eVar) * 2.0f;
    }

    @Override // androidx.cardview.a.f
    public float j(e eVar) {
        return c(eVar) * 2.0f;
    }

    @Override // androidx.cardview.a.f
    public void k(e eVar) {
        m(eVar, f(eVar));
    }

    @Override // androidx.cardview.a.f
    public void l(e eVar, ColorStateList colorStateList) {
        n(eVar).f(colorStateList);
    }

    @Override // androidx.cardview.a.f
    public void m(e eVar, float f) {
        n(eVar).g(f, eVar.d(), eVar.c());
        o(eVar);
    }

    public void o(e eVar) {
        if (!eVar.d()) {
            eVar.a(0, 0, 0, 0);
            return;
        }
        float f = f(eVar);
        float fC = c(eVar);
        int iCeil = (int) Math.ceil(h.c(f, fC, eVar.c()));
        int iCeil2 = (int) Math.ceil(h.d(f, fC, eVar.c()));
        eVar.a(iCeil, iCeil2, iCeil, iCeil2);
    }
}
