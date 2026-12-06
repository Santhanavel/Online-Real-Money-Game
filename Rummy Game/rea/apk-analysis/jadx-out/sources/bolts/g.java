package bolts;

/* JADX INFO: compiled from: UnobservedErrorNotifier.java */
/* JADX INFO: loaded from: classes.dex */
class g {
    private e<?> a;

    public g(e<?> eVar) {
        this.a = eVar;
    }

    public void a() {
        this.a = null;
    }

    protected void finalize() throws Throwable {
        e.d dVarK;
        try {
            e<?> eVar = this.a;
            if (eVar != null && (dVarK = e.k()) != null) {
                dVarK.a(eVar, new UnobservedTaskException(eVar.i()));
            }
        } finally {
            super.finalize();
        }
    }
}
