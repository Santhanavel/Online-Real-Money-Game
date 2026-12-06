package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
class CompositeGeneratedAdaptersObserver implements j {
    private final g[] a;

    CompositeGeneratedAdaptersObserver(g[] gVarArr) {
        this.a = gVarArr;
    }

    @Override // androidx.lifecycle.j
    public void a(l lVar, Lifecycle.Event event) {
        p pVar = new p();
        for (g gVar : this.a) {
            gVar.a(lVar, event, false, pVar);
        }
        for (g gVar2 : this.a) {
            gVar2.a(lVar, event, true, pVar);
        }
    }
}
