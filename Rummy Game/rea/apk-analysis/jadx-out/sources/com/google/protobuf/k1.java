package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: UnknownFieldSetLiteSchema.java */
/* JADX INFO: loaded from: classes2.dex */
class k1 extends i1<j1, j1> {
    k1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public j1 g(Object obj) {
        return ((GeneratedMessageLite) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(j1 j1Var) {
        return j1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(j1 j1Var) {
        return j1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public j1 k(j1 j1Var, j1 j1Var2) {
        return j1Var2.equals(j1.c()) ? j1Var : j1.i(j1Var, j1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public j1 n() {
        return j1.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, j1 j1Var) {
        p(obj, j1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, j1 j1Var) {
        ((GeneratedMessageLite) obj).unknownFields = j1Var;
    }

    j1 H(j1 j1Var) {
        j1Var.h();
        return j1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(j1 j1Var, Writer writer) throws IOException {
        j1Var.o(writer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(j1 j1Var, Writer writer) throws IOException {
        j1Var.q(writer);
    }

    @Override // com.google.protobuf.i1
    void j(Object obj) {
        g(obj).h();
    }

    @Override // com.google.protobuf.i1
    boolean q(b1 b1Var) {
        return false;
    }

    @Override // com.google.protobuf.i1
    /* bridge */ /* synthetic */ j1 r(j1 j1Var) {
        j1 j1Var2 = j1Var;
        H(j1Var2);
        return j1Var2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(j1 j1Var, int i, int i2) {
        j1Var.m(WireFormat.c(i, 5), Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(j1 j1Var, int i, long j) {
        j1Var.m(WireFormat.c(i, 1), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(j1 j1Var, int i, j1 j1Var2) {
        j1Var.m(WireFormat.c(i, 3), j1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(j1 j1Var, int i, h hVar) {
        j1Var.m(WireFormat.c(i, 2), hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(j1 j1Var, int i, long j) {
        j1Var.m(WireFormat.c(i, 0), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.i1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public j1 f(Object obj) {
        j1 j1VarG = g(obj);
        if (j1VarG != j1.c()) {
            return j1VarG;
        }
        j1 j1VarJ = j1.j();
        p(obj, j1VarJ);
        return j1VarJ;
    }
}
