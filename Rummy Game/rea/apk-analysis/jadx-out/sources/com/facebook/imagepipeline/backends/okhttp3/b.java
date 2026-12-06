package com.facebook.imagepipeline.backends.okhttp3;

import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.imagepipeline.image.d;
import com.facebook.imagepipeline.producers.j0;
import com.facebook.imagepipeline.producers.l;
import com.facebook.imagepipeline.producers.o0;
import com.facebook.imagepipeline.producers.w;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e;
import okhttp3.f;
import okhttp3.f0;
import okhttp3.g;
import okhttp3.g0;

/* JADX INFO: compiled from: OkHttpNetworkFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends com.facebook.imagepipeline.producers.c<c> {
    private final f.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f2774b;
    private Executor c;

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.java */
    class a extends com.facebook.imagepipeline.producers.e {
        final /* synthetic */ f a;

        /* JADX INFO: renamed from: com.facebook.imagepipeline.backends.okhttp3.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OkHttpNetworkFetcher.java */
        class RunnableC0169a implements Runnable {
            RunnableC0169a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a.cancel();
            }
        }

        a(f fVar) {
            this.a = fVar;
        }

        @Override // com.facebook.imagepipeline.producers.p0
        public void a() {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                this.a.cancel();
            } else {
                b.this.c.execute(new RunnableC0169a());
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.backends.okhttp3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: OkHttpNetworkFetcher.java */
    class C0170b implements g {
        final /* synthetic */ c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j0.a f2776b;

        C0170b(c cVar, j0.a aVar) {
            this.a = cVar;
            this.f2776b = aVar;
        }

        @Override // okhttp3.g
        public void c(f fVar, f0 f0Var) throws IOException {
            this.a.g = SystemClock.elapsedRealtime();
            g0 g0VarA = f0Var.a();
            try {
                if (g0VarA == null) {
                    b.this.l(fVar, new IOException("Response body null: " + f0Var), this.f2776b);
                    return;
                }
                try {
                    if (!f0Var.y()) {
                        b.this.l(fVar, new IOException("Unexpected HTTP code " + f0Var), this.f2776b);
                        return;
                    }
                    com.facebook.imagepipeline.common.a aVarC = com.facebook.imagepipeline.common.a.c(f0Var.p("Content-Range"));
                    if (aVarC != null && (aVarC.a != 0 || aVarC.f2832b != Integer.MAX_VALUE)) {
                        this.a.j(aVarC);
                        this.a.i(8);
                    }
                    long jF = g0VarA.f();
                    if (jF < 0) {
                        jF = 0;
                    }
                    this.f2776b.b(g0VarA.a(), (int) jF);
                } catch (Exception e2) {
                    b.this.l(fVar, e2, this.f2776b);
                }
            } finally {
                g0VarA.close();
            }
        }

        @Override // okhttp3.g
        public void d(f fVar, IOException iOException) {
            b.this.l(fVar, iOException, this.f2776b);
        }
    }

    /* JADX INFO: compiled from: OkHttpNetworkFetcher.java */
    public static class c extends w {
        public long f;
        public long g;
        public long h;

        public c(l<d> lVar, o0 o0Var) {
            super(lVar, o0Var);
        }
    }

    public b(c0 c0Var) {
        this(c0Var, c0Var.n().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(f fVar, Exception exc, j0.a aVar) {
        if (fVar.a0()) {
            aVar.a();
        } else {
            aVar.onFailure(exc);
        }
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public c e(l<d> lVar, o0 o0Var) {
        return new c(lVar, o0Var);
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void d(c cVar, j0.a aVar) {
        cVar.f = SystemClock.elapsedRealtime();
        Uri uriG = cVar.g();
        try {
            d0.a aVar2 = new d0.a();
            aVar2.l(uriG.toString());
            aVar2.d();
            if (this.f2774b != null) {
                aVar2.c(this.f2774b);
            }
            com.facebook.imagepipeline.common.a aVarB = cVar.b().e().b();
            if (aVarB != null) {
                aVar2.a("Range", aVarB.d());
            }
            j(cVar, aVar, aVar2.b());
        } catch (Exception e2) {
            aVar.onFailure(e2);
        }
    }

    protected void j(c cVar, j0.a aVar, d0 d0Var) {
        f fVarA = this.a.a(d0Var);
        cVar.b().f(new a(fVarA));
        FirebasePerfOkHttpClient.enqueue(fVarA, new C0170b(cVar, aVar));
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Map<String, String> c(c cVar, int i) {
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(cVar.g - cVar.f));
        map.put("fetch_time", Long.toString(cVar.h - cVar.g));
        map.put("total_time", Long.toString(cVar.h - cVar.f));
        map.put("image_size", Integer.toString(i));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.j0
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void a(c cVar, int i) {
        cVar.h = SystemClock.elapsedRealtime();
    }

    public b(f.a aVar, Executor executor) {
        this(aVar, executor, true);
    }

    public b(f.a aVar, Executor executor, boolean z) {
        e eVarA;
        this.a = aVar;
        this.c = executor;
        if (z) {
            e.a aVar2 = new e.a();
            aVar2.e();
            eVarA = aVar2.a();
        } else {
            eVarA = null;
        }
        this.f2774b = eVarA;
    }
}
