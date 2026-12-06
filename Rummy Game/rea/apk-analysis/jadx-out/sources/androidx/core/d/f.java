package androidx.core.d;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Handler;

/* JADX INFO: compiled from: FontsContractCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class a {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b[] f1218b;

        @Deprecated
        public a(int i, b[] bVarArr) {
            this.a = i;
            this.f1218b = bVarArr;
        }

        static a a(int i, b[] bVarArr) {
            return new a(i, bVarArr);
        }

        public b[] b() {
            return this.f1218b;
        }

        public int c() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class b {
        private final Uri a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f1219b;
        private final int c;
        private final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f1220e;

        @Deprecated
        public b(Uri uri, int i, int i2, boolean z, int i3) {
            androidx.core.util.g.e(uri);
            this.a = uri;
            this.f1219b = i;
            this.c = i2;
            this.d = z;
            this.f1220e = i3;
        }

        static b a(Uri uri, int i, int i2, boolean z, int i3) {
            return new b(uri, i, i2, z, i3);
        }

        public int b() {
            return this.f1220e;
        }

        public int c() {
            return this.f1219b;
        }

        public Uri d() {
            return this.a;
        }

        public int e() {
            return this.c;
        }

        public boolean f() {
            return this.d;
        }
    }

    /* JADX INFO: compiled from: FontsContractCompat.java */
    public static class c {
        public abstract void a(int i);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, d dVar, int i, boolean z, int i2, Handler handler, c cVar) {
        androidx.core.d.a aVar = new androidx.core.d.a(cVar, handler);
        return z ? e.e(context, dVar, aVar, i, i2) : e.d(context, dVar, i, null, aVar);
    }
}
