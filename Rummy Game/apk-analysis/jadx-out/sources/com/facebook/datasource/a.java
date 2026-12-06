package com.facebook.datasource;

/* JADX INFO: compiled from: BaseDataSubscriber.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T> implements d<T> {
    @Override // com.facebook.datasource.d
    public void a(b<T> bVar) {
    }

    @Override // com.facebook.datasource.d
    public void b(b<T> bVar) {
        try {
            e(bVar);
        } finally {
            bVar.close();
        }
    }

    @Override // com.facebook.datasource.d
    public void c(b<T> bVar) {
        boolean zIsFinished = bVar.isFinished();
        try {
            f(bVar);
        } finally {
            if (zIsFinished) {
                bVar.close();
            }
        }
    }

    @Override // com.facebook.datasource.d
    public void d(b<T> bVar) {
    }

    protected abstract void e(b<T> bVar);

    protected abstract void f(b<T> bVar);
}
