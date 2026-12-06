package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;

/* JADX INFO: compiled from: ViewInfoStore.java */
/* JADX INFO: loaded from: classes.dex */
class q {
    final u.b.g<RecyclerView.d0, a> a = new u.b.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final u.b.d<RecyclerView.d0> f1557b = new u.b.d<>();

    /* JADX INFO: compiled from: ViewInfoStore.java */
    static class a {
        static androidx.core.util.e<a> d = new Pools$SimplePool(20);
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        RecyclerView.l.c f1558b;
        RecyclerView.l.c c;

        private a() {
        }

        static void a() {
            while (d.b() != null) {
            }
        }

        static a b() {
            a aVarB = d.b();
            return aVarB == null ? new a() : aVarB;
        }

        static void c(a aVar) {
            aVar.a = 0;
            aVar.f1558b = null;
            aVar.c = null;
            d.a(aVar);
        }
    }

    /* JADX INFO: compiled from: ViewInfoStore.java */
    interface b {
        void a(RecyclerView.d0 d0Var);

        void b(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void c(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);

        void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar, RecyclerView.l.c cVar2);
    }

    q() {
    }

    private RecyclerView.l.c l(RecyclerView.d0 d0Var, int i) {
        a aVarM;
        RecyclerView.l.c cVar;
        int iF = this.a.f(d0Var);
        if (iF >= 0 && (aVarM = this.a.m(iF)) != null) {
            int i2 = aVarM.a;
            if ((i2 & i) != 0) {
                aVarM.a = (~i) & i2;
                if (i == 4) {
                    cVar = aVarM.f1558b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarM.c;
                }
                if ((aVarM.a & 12) == 0) {
                    this.a.k(iF);
                    a.c(aVarM);
                }
                return cVar;
            }
        }
        return null;
    }

    void a(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.a |= 2;
        aVarB.f1558b = cVar;
    }

    void b(RecyclerView.d0 d0Var) {
        a aVarB = this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.a |= 1;
    }

    void c(long j, RecyclerView.d0 d0Var) {
        this.f1557b.j(j, d0Var);
    }

    void d(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.c = cVar;
        aVarB.a |= 8;
    }

    void e(RecyclerView.d0 d0Var, RecyclerView.l.c cVar) {
        a aVarB = this.a.get(d0Var);
        if (aVarB == null) {
            aVarB = a.b();
            this.a.put(d0Var, aVarB);
        }
        aVarB.f1558b = cVar;
        aVarB.a |= 4;
    }

    void f() {
        this.a.clear();
        this.f1557b.b();
    }

    RecyclerView.d0 g(long j) {
        return this.f1557b.f(j);
    }

    boolean h(RecyclerView.d0 d0Var) {
        a aVar = this.a.get(d0Var);
        return (aVar == null || (aVar.a & 1) == 0) ? false : true;
    }

    boolean i(RecyclerView.d0 d0Var) {
        a aVar = this.a.get(d0Var);
        return (aVar == null || (aVar.a & 4) == 0) ? false : true;
    }

    void j() {
        a.a();
    }

    public void k(RecyclerView.d0 d0Var) {
        p(d0Var);
    }

    RecyclerView.l.c m(RecyclerView.d0 d0Var) {
        return l(d0Var, 8);
    }

    RecyclerView.l.c n(RecyclerView.d0 d0Var) {
        return l(d0Var, 4);
    }

    void o(b bVar) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView.d0 d0VarI = this.a.i(size);
            a aVarK = this.a.k(size);
            int i = aVarK.a;
            if ((i & 3) == 3) {
                bVar.a(d0VarI);
            } else if ((i & 1) != 0) {
                RecyclerView.l.c cVar = aVarK.f1558b;
                if (cVar == null) {
                    bVar.a(d0VarI);
                } else {
                    bVar.c(d0VarI, cVar, aVarK.c);
                }
            } else if ((i & 14) == 14) {
                bVar.b(d0VarI, aVarK.f1558b, aVarK.c);
            } else if ((i & 12) == 12) {
                bVar.d(d0VarI, aVarK.f1558b, aVarK.c);
            } else if ((i & 4) != 0) {
                bVar.c(d0VarI, aVarK.f1558b, null);
            } else if ((i & 8) != 0) {
                bVar.b(d0VarI, aVarK.f1558b, aVarK.c);
            }
            a.c(aVarK);
        }
    }

    void p(RecyclerView.d0 d0Var) {
        a aVar = this.a.get(d0Var);
        if (aVar == null) {
            return;
        }
        aVar.a &= -2;
    }

    void q(RecyclerView.d0 d0Var) {
        for (int iM = this.f1557b.m() - 1; iM >= 0; iM--) {
            if (d0Var == this.f1557b.n(iM)) {
                this.f1557b.l(iM);
                break;
            }
        }
        a aVarRemove = this.a.remove(d0Var);
        if (aVarRemove != null) {
            a.c(aVarRemove);
        }
    }
}
