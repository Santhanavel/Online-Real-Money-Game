package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSchema.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class i1<T, B> {
    i1() {
    }

    abstract void a(B b2, int i, int i2);

    abstract void b(B b2, int i, long j);

    abstract void c(B b2, int i, T t2);

    abstract void d(B b2, int i, h hVar);

    abstract void e(B b2, int i, long j);

    abstract B f(Object obj);

    abstract T g(Object obj);

    abstract int h(T t2);

    abstract int i(T t2);

    abstract void j(Object obj);

    abstract T k(T t2, T t3);

    final void l(B b2, b1 b1Var) throws IOException {
        while (b1Var.B() != Integer.MAX_VALUE && m(b2, b1Var)) {
        }
    }

    final boolean m(B b2, b1 b1Var) throws IOException {
        int iA = b1Var.a();
        int iA2 = WireFormat.a(iA);
        int iB = WireFormat.b(iA);
        if (iB == 0) {
            e(b2, iA2, b1Var.N());
            return true;
        }
        if (iB == 1) {
            b(b2, iA2, b1Var.d());
            return true;
        }
        if (iB == 2) {
            d(b2, iA2, b1Var.G());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            a(b2, iA2, b1Var.j());
            return true;
        }
        B bN = n();
        int iC = WireFormat.c(iA2, 4);
        l(bN, b1Var);
        if (iC != b1Var.a()) {
            throw InvalidProtocolBufferException.b();
        }
        c(b2, iA2, r(bN));
        return true;
    }

    abstract B n();

    abstract void o(Object obj, B b2);

    abstract void p(Object obj, T t2);

    abstract boolean q(b1 b1Var);

    abstract T r(B b2);

    abstract void s(T t2, Writer writer) throws IOException;

    abstract void t(T t2, Writer writer) throws IOException;
}
