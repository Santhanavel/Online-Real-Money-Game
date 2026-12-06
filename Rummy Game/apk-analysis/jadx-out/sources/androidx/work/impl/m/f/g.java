package androidx.work.impl.m.f;

import android.content.Context;

/* JADX INFO: compiled from: Trackers.java */
/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static g f1818e;
    private a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f1819b;
    private e c;
    private f d;

    private g(Context context, androidx.work.impl.utils.p.a aVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = new a(applicationContext, aVar);
        this.f1819b = new b(applicationContext, aVar);
        this.c = new e(applicationContext, aVar);
        this.d = new f(applicationContext, aVar);
    }

    public static synchronized g c(Context context, androidx.work.impl.utils.p.a aVar) {
        if (f1818e == null) {
            f1818e = new g(context, aVar);
        }
        return f1818e;
    }

    public a a() {
        return this.a;
    }

    public b b() {
        return this.f1819b;
    }

    public e d() {
        return this.c;
    }

    public f e() {
        return this.d;
    }
}
