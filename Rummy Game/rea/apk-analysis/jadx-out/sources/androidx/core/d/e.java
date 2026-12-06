package androidx.core.d;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: FontRequestWorker.java */
/* JADX INFO: loaded from: classes.dex */
class e {
    static final u.b.e<String, Typeface> a = new u.b.e<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ExecutorService f1214b = g.a("fonts-androidx", 10, 10000);
    static final Object c = new Object();
    static final u.b.g<String, ArrayList<androidx.core.util.a<C0035e>>> d = new u.b.g<>();

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class a implements Callable<C0035e> {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f1215b;
        final /* synthetic */ androidx.core.d.d c;
        final /* synthetic */ int d;

        a(String str, Context context, androidx.core.d.d dVar, int i) {
            this.a = str;
            this.f1215b = context;
            this.c = dVar;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0035e call() {
            return e.c(this.a, this.f1215b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class b implements androidx.core.util.a<C0035e> {
        final /* synthetic */ androidx.core.d.a a;

        b(androidx.core.d.a aVar) {
            this.a = aVar;
        }

        @Override // androidx.core.util.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C0035e c0035e) {
            this.a.b(c0035e);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class c implements Callable<C0035e> {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f1216b;
        final /* synthetic */ androidx.core.d.d c;
        final /* synthetic */ int d;

        c(String str, Context context, androidx.core.d.d dVar, int i) {
            this.a = str;
            this.f1216b = context;
            this.c = dVar;
            this.d = i;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0035e call() {
            return e.c(this.a, this.f1216b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: FontRequestWorker.java */
    class d implements androidx.core.util.a<C0035e> {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // androidx.core.util.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(C0035e c0035e) {
            synchronized (e.c) {
                ArrayList<androidx.core.util.a<C0035e>> arrayList = e.d.get(this.a);
                if (arrayList == null) {
                    return;
                }
                e.d.remove(this.a);
                for (int i = 0; i < arrayList.size(); i++) {
                    arrayList.get(i).accept(c0035e);
                }
            }
        }
    }

    private static String a(androidx.core.d.d dVar, int i) {
        return dVar.d() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i;
    }

    @SuppressLint({"WrongConstant"})
    private static int b(f.a aVar) {
        int i = 1;
        if (aVar.c() != 0) {
            return aVar.c() != 1 ? -3 : -2;
        }
        f.b[] bVarArrB = aVar.b();
        if (bVarArrB != null && bVarArrB.length != 0) {
            i = 0;
            for (f.b bVar : bVarArrB) {
                int iB = bVar.b();
                if (iB != 0) {
                    if (iB < 0) {
                        return -3;
                    }
                    return iB;
                }
            }
        }
        return i;
    }

    static C0035e c(String str, Context context, androidx.core.d.d dVar, int i) {
        Typeface typefaceC = a.c(str);
        if (typefaceC != null) {
            return new C0035e(typefaceC);
        }
        try {
            f.a aVarD = androidx.core.d.c.d(context, dVar, null);
            int iB = b(aVarD);
            if (iB != 0) {
                return new C0035e(iB);
            }
            Typeface typefaceB = androidx.core.graphics.d.b(context, null, aVarD.b(), i);
            if (typefaceB == null) {
                return new C0035e(-3);
            }
            a.d(str, typefaceB);
            return new C0035e(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new C0035e(-1);
        }
    }

    static Typeface d(Context context, androidx.core.d.d dVar, int i, Executor executor, androidx.core.d.a aVar) {
        String strA = a(dVar, i);
        Typeface typefaceC = a.c(strA);
        if (typefaceC != null) {
            aVar.b(new C0035e(typefaceC));
            return typefaceC;
        }
        b bVar = new b(aVar);
        synchronized (c) {
            ArrayList<androidx.core.util.a<C0035e>> arrayList = d.get(strA);
            if (arrayList != null) {
                arrayList.add(bVar);
                return null;
            }
            ArrayList<androidx.core.util.a<C0035e>> arrayList2 = new ArrayList<>();
            arrayList2.add(bVar);
            d.put(strA, arrayList2);
            c cVar = new c(strA, context, dVar, i);
            if (executor == null) {
                executor = f1214b;
            }
            g.b(executor, cVar, new d(strA));
            return null;
        }
    }

    static Typeface e(Context context, androidx.core.d.d dVar, androidx.core.d.a aVar, int i, int i2) {
        String strA = a(dVar, i);
        Typeface typefaceC = a.c(strA);
        if (typefaceC != null) {
            aVar.b(new C0035e(typefaceC));
            return typefaceC;
        }
        if (i2 == -1) {
            C0035e c0035eC = c(strA, context, dVar, i);
            aVar.b(c0035eC);
            return c0035eC.a;
        }
        try {
            C0035e c0035e = (C0035e) g.c(f1214b, new a(strA, context, dVar, i), i2);
            aVar.b(c0035e);
            return c0035e.a;
        } catch (InterruptedException unused) {
            aVar.b(new C0035e(-3));
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.core.d.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FontRequestWorker.java */
    static final class C0035e {
        final Typeface a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f1217b;

        C0035e(int i) {
            this.a = null;
            this.f1217b = i;
        }

        @SuppressLint({"WrongConstant"})
        boolean a() {
            return this.f1217b == 0;
        }

        @SuppressLint({"WrongConstant"})
        C0035e(Typeface typeface) {
            this.a = typeface;
            this.f1217b = 0;
        }
    }
}
