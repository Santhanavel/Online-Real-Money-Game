package com.facebook.imagepipeline.producers;

/* JADX INFO: compiled from: ThumbnailBranchProducer.java */
/* JADX INFO: loaded from: classes.dex */
public class b1 implements n0<com.facebook.imagepipeline.image.d> {
    private final c1<com.facebook.imagepipeline.image.d>[] a;

    /* JADX INFO: compiled from: ThumbnailBranchProducer.java */
    private class a extends p<com.facebook.imagepipeline.image.d, com.facebook.imagepipeline.image.d> {
        private final o0 c;
        private final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.facebook.imagepipeline.common.d f2893e;

        public a(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var, int i) {
            super(lVar);
            this.c = o0Var;
            this.d = i;
            this.f2893e = o0Var.e().n();
        }

        @Override // com.facebook.imagepipeline.producers.p, com.facebook.imagepipeline.producers.b
        protected void g(Throwable th) {
            if (b1.this.e(this.d + 1, o(), this.c)) {
                return;
            }
            o().onFailure(th);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.b
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public void h(com.facebook.imagepipeline.image.d dVar, int i) {
            if (dVar != null && (b.e(i) || d1.c(dVar, this.f2893e))) {
                o().c(dVar, i);
            } else if (b.d(i)) {
                com.facebook.imagepipeline.image.d.c(dVar);
                if (b1.this.e(this.d + 1, o(), this.c)) {
                    return;
                }
                o().c(null, 1);
            }
        }
    }

    public b1(c1<com.facebook.imagepipeline.image.d>... c1VarArr) {
        p1.b.d.c.k.g(c1VarArr);
        c1<com.facebook.imagepipeline.image.d>[] c1VarArr2 = c1VarArr;
        this.a = c1VarArr2;
        p1.b.d.c.k.e(0, c1VarArr2.length);
    }

    private int d(int i, com.facebook.imagepipeline.common.d dVar) {
        while (true) {
            c1<com.facebook.imagepipeline.image.d>[] c1VarArr = this.a;
            if (i >= c1VarArr.length) {
                return -1;
            }
            if (c1VarArr[i].a(dVar)) {
                return i;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(int i, l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        int iD = d(i, o0Var.e().n());
        if (iD == -1) {
            return false;
        }
        this.a[iD].b(new a(lVar, o0Var, iD), o0Var);
        return true;
    }

    @Override // com.facebook.imagepipeline.producers.n0
    public void b(l<com.facebook.imagepipeline.image.d> lVar, o0 o0Var) {
        if (o0Var.e().n() == null) {
            lVar.c(null, 1);
        } else {
            if (e(0, lVar, o0Var)) {
                return;
            }
            lVar.c(null, 1);
        }
    }
}
