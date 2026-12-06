package androidx.core.d;

import android.graphics.Typeface;
import android.os.Handler;

/* JADX INFO: compiled from: CallbackWithHandler.java */
/* JADX INFO: loaded from: classes.dex */
class a {
    private final f.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f1209b;

    /* JADX INFO: renamed from: androidx.core.d.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackWithHandler.java */
    class RunnableC0034a implements Runnable {
        final /* synthetic */ f.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Typeface f1210b;

        RunnableC0034a(a aVar, f.c cVar, Typeface typeface) {
            this.a = cVar;
            this.f1210b = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.b(this.f1210b);
        }
    }

    /* JADX INFO: compiled from: CallbackWithHandler.java */
    class b implements Runnable {
        final /* synthetic */ f.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f1211b;

        b(a aVar, f.c cVar, int i) {
            this.a = cVar;
            this.f1211b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.f1211b);
        }
    }

    a(f.c cVar, Handler handler) {
        this.a = cVar;
        this.f1209b = handler;
    }

    private void a(int i) {
        this.f1209b.post(new b(this, this.a, i));
    }

    private void c(Typeface typeface) {
        this.f1209b.post(new RunnableC0034a(this, this.a, typeface));
    }

    void b(e.C0035e c0035e) {
        if (c0035e.a()) {
            c(c0035e.a);
        } else {
            a(c0035e.f1217b);
        }
    }
}
