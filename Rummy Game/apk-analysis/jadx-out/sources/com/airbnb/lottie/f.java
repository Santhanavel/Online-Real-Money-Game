package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.t.t;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: LottieCompositionFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private static final Map<String, n<com.airbnb.lottie.e>> a = new HashMap();

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class a implements i<com.airbnb.lottie.e> {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(com.airbnb.lottie.e eVar) {
            f.a.remove(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class b implements i<Throwable> {
        final /* synthetic */ String a;

        b(String str) {
            this.a = str;
        }

        @Override // com.airbnb.lottie.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th) {
            f.a.remove(this.a);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class c implements Callable<m<com.airbnb.lottie.e>> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2005b;
        final /* synthetic */ String c;

        c(Context context, String str, String str2) {
            this.a = context;
            this.f2005b = str;
            this.c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return com.airbnb.lottie.network.b.e(this.a, this.f2005b, this.c);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class d implements Callable<m<com.airbnb.lottie.e>> {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2006b;
        final /* synthetic */ String c;

        d(Context context, String str, String str2) {
            this.a = context;
            this.f2006b = str;
            this.c = str2;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return f.f(this.a, this.f2006b, this.c);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class e implements Callable<m<com.airbnb.lottie.e>> {
        final /* synthetic */ WeakReference a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2007b;
        final /* synthetic */ int c;

        e(WeakReference weakReference, Context context, int i) {
            this.a = weakReference;
            this.f2007b = context;
            this.c = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            Context context = (Context) this.a.get();
            if (context == null) {
                context = this.f2007b;
            }
            return f.n(context, this.c);
        }
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class CallableC0106f implements Callable<m<com.airbnb.lottie.e>> {
        final /* synthetic */ InputStream a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2008b;

        CallableC0106f(InputStream inputStream, String str) {
            this.a = inputStream;
            this.f2008b = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return f.h(this.a, this.f2008b);
        }
    }

    /* JADX INFO: compiled from: LottieCompositionFactory.java */
    class g implements Callable<m<com.airbnb.lottie.e>> {
        final /* synthetic */ com.airbnb.lottie.e a;

        g(com.airbnb.lottie.e eVar) {
            this.a = eVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public m<com.airbnb.lottie.e> call() {
            return new m<>(this.a);
        }
    }

    private static n<com.airbnb.lottie.e> b(String str, Callable<m<com.airbnb.lottie.e>> callable) {
        com.airbnb.lottie.e eVarA = str == null ? null : com.airbnb.lottie.model.f.b().a(str);
        if (eVarA != null) {
            return new n<>(new g(eVarA));
        }
        if (str != null && a.containsKey(str)) {
            return a.get(str);
        }
        n<com.airbnb.lottie.e> nVar = new n<>(callable);
        if (str != null) {
            nVar.f(new a(str));
            nVar.e(new b(str));
            a.put(str, nVar);
        }
        return nVar;
    }

    private static h c(com.airbnb.lottie.e eVar, String str) {
        for (h hVar : eVar.i().values()) {
            if (hVar.b().equals(str)) {
                return hVar;
            }
        }
        return null;
    }

    public static n<com.airbnb.lottie.e> d(Context context, String str) {
        return e(context, str, "asset_" + str);
    }

    public static n<com.airbnb.lottie.e> e(Context context, String str, String str2) {
        return b(str2, new d(context.getApplicationContext(), str, str2));
    }

    public static m<com.airbnb.lottie.e> f(Context context, String str, String str2) {
        try {
            return str.endsWith(".zip") ? r(new ZipInputStream(context.getAssets().open(str)), str2) : h(context.getAssets().open(str), str2);
        } catch (IOException e2) {
            return new m<>((Throwable) e2);
        }
    }

    public static n<com.airbnb.lottie.e> g(InputStream inputStream, String str) {
        return b(str, new CallableC0106f(inputStream, str));
    }

    public static m<com.airbnb.lottie.e> h(InputStream inputStream, String str) {
        return i(inputStream, str, true);
    }

    private static m<com.airbnb.lottie.e> i(InputStream inputStream, String str, boolean z) {
        try {
            return j(JsonReader.y(f2.q.d(f2.q.k(inputStream))), str);
        } finally {
            if (z) {
                com.airbnb.lottie.u.h.c(inputStream);
            }
        }
    }

    public static m<com.airbnb.lottie.e> j(JsonReader jsonReader, String str) {
        return k(jsonReader, str, true);
    }

    private static m<com.airbnb.lottie.e> k(JsonReader jsonReader, String str, boolean z) {
        try {
            com.airbnb.lottie.e eVarA = t.a(jsonReader);
            if (str != null) {
                com.airbnb.lottie.model.f.b().c(str, eVarA);
            }
            return new m<>(eVarA);
        } catch (Exception e2) {
            return new m<>((Throwable) e2);
        } finally {
            if (z) {
                com.airbnb.lottie.u.h.c(jsonReader);
            }
        }
    }

    public static n<com.airbnb.lottie.e> l(Context context, int i) {
        return m(context, i, u(context, i));
    }

    public static n<com.airbnb.lottie.e> m(Context context, int i, String str) {
        return b(str, new e(new WeakReference(context), context.getApplicationContext(), i));
    }

    public static m<com.airbnb.lottie.e> n(Context context, int i) {
        return o(context, i, u(context, i));
    }

    public static m<com.airbnb.lottie.e> o(Context context, int i, String str) {
        try {
            return h(context.getResources().openRawResource(i), str);
        } catch (Resources.NotFoundException e2) {
            return new m<>((Throwable) e2);
        }
    }

    public static n<com.airbnb.lottie.e> p(Context context, String str) {
        return q(context, str, "url_" + str);
    }

    public static n<com.airbnb.lottie.e> q(Context context, String str, String str2) {
        return b(str2, new c(context, str, str2));
    }

    public static m<com.airbnb.lottie.e> r(ZipInputStream zipInputStream, String str) {
        try {
            return s(zipInputStream, str);
        } finally {
            com.airbnb.lottie.u.h.c(zipInputStream);
        }
    }

    private static m<com.airbnb.lottie.e> s(ZipInputStream zipInputStream, String str) {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            com.airbnb.lottie.e eVarB = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    eVarB = k(JsonReader.y(f2.q.d(f2.q.k(zipInputStream))), null, false).b();
                } else if (name.contains(".png") || name.contains(".webp")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (eVarB == null) {
                return new m<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                h hVarC = c(eVarB, (String) entry.getKey());
                if (hVarC != null) {
                    hVarC.f(com.airbnb.lottie.u.h.l((Bitmap) entry.getValue(), hVarC.e(), hVarC.c()));
                }
            }
            for (Map.Entry<String, h> entry2 : eVarB.i().entrySet()) {
                if (entry2.getValue().a() == null) {
                    return new m<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().b()));
                }
            }
            if (str != null) {
                com.airbnb.lottie.model.f.b().c(str, eVarB);
            }
            return new m<>(eVarB);
        } catch (IOException e2) {
            return new m<>((Throwable) e2);
        }
    }

    private static boolean t(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static String u(Context context, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(t(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }
}
