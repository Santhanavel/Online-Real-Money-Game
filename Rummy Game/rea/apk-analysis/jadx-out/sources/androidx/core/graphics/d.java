package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: TypefaceCompat.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class d {
    private static final j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u.b.e<String, Typeface> f1241b;

    /* JADX INFO: compiled from: TypefaceCompat.java */
    public static class a extends androidx.core.d.f.c {
        private androidx.core.content.f.f.c a;

        public a(androidx.core.content.f.f.c cVar) {
            this.a = cVar;
        }

        @Override // androidx.core.d.f.c
        public void a(int i) {
            androidx.core.content.f.f.c cVar = this.a;
            if (cVar != null) {
                cVar.d(i);
            }
        }

        @Override // androidx.core.d.f.c
        public void b(Typeface typeface) {
            androidx.core.content.f.f.c cVar = this.a;
            if (cVar != null) {
                cVar.e(typeface);
            }
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            a = new i();
        } else if (i >= 28) {
            a = new h();
        } else if (i >= 26) {
            a = new g();
        } else if (i >= 24 && f.m()) {
            a = new f();
        } else if (Build.VERSION.SDK_INT >= 21) {
            a = new e();
        } else {
            a = new j();
        }
        f1241b = new u.b.e<>(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i) {
        Typeface typefaceG;
        if (context != null) {
            return (Build.VERSION.SDK_INT >= 21 || (typefaceG = g(context, typeface, i)) == null) ? Typeface.create(typeface, i) : typefaceG;
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, androidx.core.d.f.b[] bVarArr, int i) {
        return a.c(context, cancellationSignal, bVarArr, i);
    }

    public static Typeface c(Context context, androidx.core.content.f.c.a aVar, Resources resources, int i, int i2, androidx.core.content.f.f.c cVar, Handler handler, boolean z) {
        Typeface typefaceB;
        if (aVar instanceof androidx.core.content.f.c.d) {
            androidx.core.content.f.c.d dVar = (androidx.core.content.f.c.d) aVar;
            Typeface typefaceH = h(dVar.c());
            if (typefaceH != null) {
                if (cVar != null) {
                    cVar.b(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceB = androidx.core.d.f.a(context, dVar.b(), i2, !z ? cVar != null : dVar.a() != 0, z ? dVar.d() : -1, androidx.core.content.f.f.c.c(handler), new a(cVar));
        } else {
            typefaceB = a.b(context, (androidx.core.content.f.c.b) aVar, resources, i2);
            if (cVar != null) {
                if (typefaceB != null) {
                    cVar.b(typefaceB, handler);
                } else {
                    cVar.a(-3, handler);
                }
            }
        }
        if (typefaceB != null) {
            f1241b.d(e(resources, i, i2), typefaceB);
        }
        return typefaceB;
    }

    public static Typeface d(Context context, Resources resources, int i, String str, int i2) {
        Typeface typefaceE = a.e(context, resources, i, str, i2);
        if (typefaceE != null) {
            f1241b.d(e(resources, i, i2), typefaceE);
        }
        return typefaceE;
    }

    private static String e(Resources resources, int i, int i2) {
        return resources.getResourcePackageName(i) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2;
    }

    public static Typeface f(Resources resources, int i, int i2) {
        return f1241b.c(e(resources, i, i2));
    }

    private static Typeface g(Context context, Typeface typeface, int i) {
        androidx.core.content.f.c.b bVarI = a.i(typeface);
        if (bVarI == null) {
            return null;
        }
        return a.b(context, bVarI, context.getResources(), i);
    }

    private static Typeface h(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        Typeface typefaceCreate = Typeface.create(str, 0);
        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
            return null;
        }
        return typefaceCreate;
    }
}
