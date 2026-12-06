package kotlin.t;

import java.io.Serializable;
import kotlin.u.c.p;
import kotlin.u.d.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements g, Serializable {
    private final g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g.b f5840b;

    /* JADX INFO: compiled from: CoroutineContextImpl.kt */
    static final class a extends m implements p<String, g.b, String> {
        public static final a a = new a();

        a() {
            super(2);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String l(String str, g.b bVar) {
            l.e(str, "acc");
            l.e(bVar, "element");
            if (str.length() == 0) {
                return bVar.toString();
            }
            return str + ", " + bVar;
        }
    }

    public c(g gVar, g.b bVar) {
        l.e(gVar, "left");
        l.e(bVar, "element");
        this.a = gVar;
        this.f5840b = bVar;
    }

    private final boolean d(g.b bVar) {
        return l.a(get(bVar.getKey()), bVar);
    }

    private final boolean e(c cVar) {
        while (d(cVar.f5840b)) {
            g gVar = cVar.a;
            if (!(gVar instanceof c)) {
                return d((g.b) gVar);
            }
            cVar = (c) gVar;
        }
        return false;
    }

    private final int g() {
        int i = 2;
        c cVar = this;
        while (true) {
            g gVar = cVar.a;
            cVar = gVar instanceof c ? (c) gVar : null;
            if (cVar == null) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.g() != g() || !cVar.e(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // kotlin.t.g
    public <R> R fold(R r, p<? super R, ? super g.b, ? extends R> pVar) {
        l.e(pVar, "operation");
        return pVar.l((Object) this.a.fold(r, pVar), this.f5840b);
    }

    @Override // kotlin.t.g
    public <E extends g.b> E get(g.c<E> cVar) {
        l.e(cVar, "key");
        c cVar2 = this;
        while (true) {
            E e2 = (E) cVar2.f5840b.get(cVar);
            if (e2 != null) {
                return e2;
            }
            g gVar = cVar2.a;
            if (!(gVar instanceof c)) {
                return (E) gVar.get(cVar);
            }
            cVar2 = (c) gVar;
        }
    }

    public int hashCode() {
        return this.a.hashCode() + this.f5840b.hashCode();
    }

    @Override // kotlin.t.g
    public g minusKey(g.c<?> cVar) {
        l.e(cVar, "key");
        if (this.f5840b.get(cVar) != null) {
            return this.a;
        }
        g gVarMinusKey = this.a.minusKey(cVar);
        if (gVarMinusKey == this.a) {
            return this;
        }
        return gVarMinusKey == h.a ? this.f5840b : new c(gVarMinusKey, this.f5840b);
    }

    @Override // kotlin.t.g
    public g plus(g gVar) {
        return g.a.a(this, gVar);
    }

    public String toString() {
        return '[' + ((String) fold("", a.a)) + ']';
    }
}
