package com.bumptech.glide.integration.okhttp3;

import com.bumptech.glide.load.j.g;
import com.bumptech.glide.load.j.n;
import com.bumptech.glide.load.j.o;
import com.bumptech.glide.load.j.r;
import java.io.InputStream;
import okhttp3.c0;
import okhttp3.f;

/* JADX INFO: compiled from: OkHttpUrlLoader.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements n<g, InputStream> {
    private final f.a a;

    /* JADX INFO: compiled from: OkHttpUrlLoader.java */
    public static class a implements o<g, InputStream> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static volatile f.a f2185b;
        private final f.a a;

        public a() {
            this(b());
        }

        private static f.a b() {
            if (f2185b == null) {
                synchronized (a.class) {
                    if (f2185b == null) {
                        f2185b = new c0();
                    }
                }
            }
            return f2185b;
        }

        @Override // com.bumptech.glide.load.j.o
        public void a() {
        }

        @Override // com.bumptech.glide.load.j.o
        public n<g, InputStream> c(r rVar) {
            return new c(this.a);
        }

        public a(f.a aVar) {
            this.a = aVar;
        }
    }

    public c(f.a aVar) {
        this.a = aVar;
    }

    @Override // com.bumptech.glide.load.j.n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(g gVar, int i, int i2, com.bumptech.glide.load.f fVar) {
        return new n.a<>(gVar, new b(this.a, gVar));
    }

    @Override // com.bumptech.glide.load.j.n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(g gVar) {
        return true;
    }
}
