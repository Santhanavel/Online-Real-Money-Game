package kotlinx.coroutines;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h0 {

    /* JADX INFO: compiled from: CoroutineContext.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.p<kotlin.t.g, kotlin.t.g.b, kotlin.t.g> {
        public static final a a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final kotlin.t.g l(kotlin.t.g gVar, kotlin.t.g.b bVar) {
            if (bVar instanceof f0) {
                bVar = ((f0) bVar).F();
            }
            return gVar.plus(bVar);
        }
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.p<Boolean, kotlin.t.g.b, Boolean> {
        public static final b a = new b();

        b() {
            super(2);
        }

        public final Boolean a(boolean z, kotlin.t.g.b bVar) {
            return Boolean.valueOf(z || (bVar instanceof f0));
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ Boolean l(Boolean bool, kotlin.t.g.b bVar) {
            return a(bool.booleanValue(), bVar);
        }
    }

    private static final kotlin.t.g a(kotlin.t.g gVar) {
        return !((Boolean) gVar.fold(Boolean.FALSE, b.a)).booleanValue() ? gVar : (kotlin.t.g) gVar.fold(kotlin.t.h.a, a.a);
    }

    public static final String b(kotlin.t.g gVar) {
        m0 m0Var;
        String strN;
        if (!r0.c() || (m0Var = (m0) gVar.get(m0.f6028b)) == null) {
            return null;
        }
        n0 n0Var = (n0) gVar.get(n0.f6029b);
        String str = "coroutine";
        if (n0Var != null && (strN = n0Var.N()) != null) {
            str = strN;
        }
        return str + '#' + m0Var.N();
    }

    public static final kotlin.t.g c(o0 o0Var, kotlin.t.g gVar) {
        kotlin.t.g gVarPlus = a(o0Var.j()).plus(gVar);
        kotlin.t.g gVarPlus2 = r0.c() ? gVarPlus.plus(new m0(r0.b().incrementAndGet())) : gVarPlus;
        return (gVarPlus == d1.a() || gVarPlus.get(kotlin.t.e.O) != null) ? gVarPlus2 : gVarPlus2.plus(d1.a());
    }

    public static final b3<?> d(kotlin.t.j.a.e eVar) {
        while (!(eVar instanceof z0) && (eVar = eVar.getCallerFrame()) != null) {
            if (eVar instanceof b3) {
                return (b3) eVar;
            }
        }
        return null;
    }

    public static final b3<?> e(kotlin.t.d<?> dVar, kotlin.t.g gVar, Object obj) {
        if (!(dVar instanceof kotlin.t.j.a.e)) {
            return null;
        }
        if (!(gVar.get(c3.a) != null)) {
            return null;
        }
        b3<?> b3VarD = d((kotlin.t.j.a.e) dVar);
        if (b3VarD != null) {
            b3VarD.S0(gVar, obj);
        }
        return b3VarD;
    }
}
