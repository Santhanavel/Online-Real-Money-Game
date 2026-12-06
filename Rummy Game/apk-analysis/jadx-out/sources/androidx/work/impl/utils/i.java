package androidx.work.impl.utils;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: StartWorkRunnable.java */
/* JADX INFO: loaded from: classes.dex */
public class i implements Runnable {
    private androidx.work.impl.j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f1856b;
    private WorkerParameters.a c;

    public i(androidx.work.impl.j jVar, String str, WorkerParameters.a aVar) {
        this.a = jVar;
        this.f1856b = str;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.u().k(this.f1856b, this.c);
    }
}
