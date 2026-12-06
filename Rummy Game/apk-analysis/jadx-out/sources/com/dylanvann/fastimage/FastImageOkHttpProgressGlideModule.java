package com.dylanvann.fastimage;

import android.content.Context;
import com.bumptech.glide.Registry;
import com.facebook.react.modules.network.g;
import f2.c0;
import f2.f;
import f2.h;
import f2.l;
import f2.q;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import okhttp3.a0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.y;

/* JADX INFO: loaded from: classes.dex */
public class FastImageOkHttpProgressGlideModule extends com.bumptech.glide.m.c {
    private static b progressListener = new b(null);

    static class a implements y {
        final /* synthetic */ d a;

        a(d dVar) {
            this.a = dVar;
        }

        @Override // okhttp3.y
        public f0 a(y.a aVar) throws IOException {
            d0 d0VarH = aVar.H();
            f0 f0VarA = aVar.a(d0VarH);
            String string = d0VarH.l().toString();
            f0.a aVarE = f0VarA.E();
            aVarE.b(new c(string, f0VarA.a(), this.a));
            return aVarE.c();
        }
    }

    private static class c extends g0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2671b;
        private final g0 c;
        private final d d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private h f2672e;

        class a extends l {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            long f2673b;

            a(c0 c0Var) {
                super(c0Var);
                this.f2673b = 0L;
            }

            @Override // f2.l, f2.c0
            public long u0(f fVar, long j) throws IOException {
                long jU0 = super.u0(fVar, j);
                long jF = c.this.c.f();
                if (jU0 == -1) {
                    this.f2673b = jF;
                } else {
                    this.f2673b += jU0;
                }
                c.this.d.a(c.this.f2671b, this.f2673b, jF);
                return jU0;
            }
        }

        c(String str, g0 g0Var, d dVar) {
            this.f2671b = str;
            this.c = g0Var;
            this.d = dVar;
        }

        private c0 y(c0 c0Var) {
            return new a(c0Var);
        }

        @Override // okhttp3.g0
        public long f() {
            return this.c.f();
        }

        @Override // okhttp3.g0
        public a0 g() {
            return this.c.g();
        }

        @Override // okhttp3.g0
        public h m() {
            if (this.f2672e == null) {
                this.f2672e = q.d(y(this.c.m()));
            }
            return this.f2672e;
        }
    }

    private interface d {
        void a(String str, long j, long j2);
    }

    private static y createInterceptor(d dVar) {
        return new a(dVar);
    }

    static void expect(String str, FastImageProgressListener fastImageProgressListener) {
        progressListener.b(str, fastImageProgressListener);
    }

    static void forget(String str) {
        progressListener.c(str);
    }

    @Override // com.bumptech.glide.m.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, Registry registry) {
        okhttp3.c0.a aVarY = g.f().y();
        aVarY.a(createInterceptor(progressListener));
        registry.r(com.bumptech.glide.load.j.g.class, InputStream.class, new com.bumptech.glide.integration.okhttp3.c.a(aVarY.c()));
    }

    private static class b implements d {
        private final Map<String, FastImageProgressListener> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, Long> f2670b;

        private b() {
            this.a = new WeakHashMap();
            this.f2670b = new HashMap();
        }

        private boolean d(String str, long j, long j2, float f) {
            if (f != 0.0f && j != 0 && j2 != j) {
                long j3 = (long) (((j * 100.0f) / j2) / f);
                Long l = this.f2670b.get(str);
                if (l != null && j3 == l.longValue()) {
                    return false;
                }
                this.f2670b.put(str, Long.valueOf(j3));
            }
            return true;
        }

        @Override // com.dylanvann.fastimage.FastImageOkHttpProgressGlideModule.d
        public void a(String str, long j, long j2) {
            FastImageProgressListener fastImageProgressListener = this.a.get(str);
            if (fastImageProgressListener == null) {
                return;
            }
            if (j2 <= j) {
                c(str);
            }
            if (d(str, j, j2, fastImageProgressListener.getGranularityPercentage())) {
                fastImageProgressListener.onProgress(str, j, j2);
            }
        }

        void b(String str, FastImageProgressListener fastImageProgressListener) {
            this.a.put(str, fastImageProgressListener);
        }

        void c(String str) {
            this.a.remove(str);
            this.f2670b.remove(str);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }
}
