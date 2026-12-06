package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: MessageSetSchema.java */
/* JADX INFO: loaded from: classes2.dex */
final class r0<T> implements c1<T> {
    private final n0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i1<?, ?> f4962b;
    private final boolean c;
    private final p<?> d;

    private r0(i1<?, ?> i1Var, p<?> pVar, n0 n0Var) {
        this.f4962b = i1Var;
        this.c = pVar.e(n0Var);
        this.d = pVar;
        this.a = n0Var;
    }

    private <UT, UB> int j(i1<UT, UB> i1Var, T t2) {
        return i1Var.i(i1Var.g(t2));
    }

    private <UT, UB, ET extends t.b<ET>> void k(i1<UT, UB> i1Var, p<ET> pVar, T t2, b1 b1Var, o oVar) throws IOException {
        UB ubF = i1Var.f(t2);
        t<ET> tVarD = pVar.d(t2);
        while (b1Var.B() != Integer.MAX_VALUE) {
            try {
                if (!m(b1Var, oVar, pVar, tVarD, i1Var, ubF)) {
                    return;
                }
            } finally {
                i1Var.o(t2, ubF);
            }
        }
    }

    static <T> r0<T> l(i1<?, ?> i1Var, p<?> pVar, n0 n0Var) {
        return new r0<>(i1Var, pVar, n0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <UT, UB, ET extends t.b<ET>> boolean m(b1 b1Var, o oVar, p<ET> pVar, t<ET> tVar, i1<UT, UB> i1Var, UB ub) throws IOException {
        int iA = b1Var.a();
        if (iA != WireFormat.a) {
            if (WireFormat.b(iA) != 2) {
                return b1Var.J();
            }
            Object objB = pVar.b(oVar, this.a, WireFormat.a(iA));
            if (objB == null) {
                return i1Var.m(ub, b1Var);
            }
            pVar.h(b1Var, objB, oVar, tVar);
            return true;
        }
        int iP = 0;
        Object objB2 = null;
        h hVarG = null;
        while (b1Var.B() != Integer.MAX_VALUE) {
            int iA2 = b1Var.a();
            if (iA2 == WireFormat.c) {
                iP = b1Var.p();
                objB2 = pVar.b(oVar, this.a, iP);
            } else if (iA2 == WireFormat.d) {
                if (objB2 != null) {
                    pVar.h(b1Var, objB2, oVar, tVar);
                } else {
                    hVarG = b1Var.G();
                }
            } else if (!b1Var.J()) {
                break;
            }
        }
        if (b1Var.a() != WireFormat.f4918b) {
            throw InvalidProtocolBufferException.b();
        }
        if (hVarG != null) {
            if (objB2 != null) {
                pVar.i(hVarG, objB2, oVar, tVar);
            } else {
                i1Var.d(ub, iP, hVarG);
            }
        }
        return true;
    }

    private <UT, UB> void n(i1<UT, UB> i1Var, T t2, Writer writer) throws IOException {
        i1Var.s(i1Var.g(t2), writer);
    }

    @Override // com.google.protobuf.c1
    public void a(T t2, T t3) {
        e1.G(this.f4962b, t2, t3);
        if (this.c) {
            e1.E(this.d, t2, t3);
        }
    }

    @Override // com.google.protobuf.c1
    public void b(T t2, Writer writer) throws IOException {
        Iterator itS = this.d.c(t2).s();
        while (itS.hasNext()) {
            Map.Entry entry = (Map.Entry) itS.next();
            t.b bVar = (t.b) entry.getKey();
            if (bVar.O() != WireFormat.JavaType.MESSAGE || bVar.I() || bVar.isPacked()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof z.b) {
                writer.e(bVar.getNumber(), ((z.b) entry).a().e());
            } else {
                writer.e(bVar.getNumber(), entry.getValue());
            }
        }
        n(this.f4962b, t2, writer);
    }

    @Override // com.google.protobuf.c1
    public void c(T t2) {
        this.f4962b.j(t2);
        this.d.f(t2);
    }

    @Override // com.google.protobuf.c1
    public final boolean d(T t2) {
        return this.d.c(t2).p();
    }

    @Override // com.google.protobuf.c1
    public void e(T t2, b1 b1Var, o oVar) throws IOException {
        k(this.f4962b, this.d, t2, b1Var, oVar);
    }

    @Override // com.google.protobuf.c1
    public boolean f(T t2, T t3) {
        if (!this.f4962b.g(t2).equals(this.f4962b.g(t3))) {
            return false;
        }
        if (this.c) {
            return this.d.c(t2).equals(this.d.c(t3));
        }
        return true;
    }

    @Override // com.google.protobuf.c1
    public int g(T t2) {
        int iJ = j(this.f4962b, t2) + 0;
        return this.c ? iJ + this.d.c(t2).j() : iJ;
    }

    @Override // com.google.protobuf.c1
    public T h() {
        return (T) this.a.l().m0();
    }

    @Override // com.google.protobuf.c1
    public int i(T t2) {
        int iHashCode = this.f4962b.g(t2).hashCode();
        return this.c ? (iHashCode * 53) + this.d.c(t2).hashCode() : iHashCode;
    }
}
