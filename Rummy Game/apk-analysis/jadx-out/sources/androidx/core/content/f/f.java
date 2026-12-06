package androidx.core.content.f;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ResourcesCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static final ThreadLocal<TypedValue> a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final WeakHashMap<b, SparseArray<a>> f1203b = new WeakHashMap<>(0);
    private static final Object c = new Object();

    /* JADX INFO: compiled from: ResourcesCompat.java */
    private static class a {
        final ColorStateList a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Configuration f1204b;

        a(ColorStateList colorStateList, Configuration configuration) {
            this.a = colorStateList;
            this.f1204b = configuration;
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    private static final class b {
        final Resources a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Resources.Theme f1205b;

        b(Resources resources, Resources.Theme theme) {
            this.a = resources;
            this.f1205b = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.a.equals(bVar.a) && androidx.core.util.c.a(this.f1205b, bVar.f1205b);
        }

        public int hashCode() {
            return androidx.core.util.c.b(this.a, this.f1205b);
        }
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static abstract class c {

        /* JADX INFO: compiled from: ResourcesCompat.java */
        class a implements Runnable {
            final /* synthetic */ Typeface a;

            a(Typeface typeface) {
                this.a = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.e(this.a);
            }
        }

        /* JADX INFO: compiled from: ResourcesCompat.java */
        class b implements Runnable {
            final /* synthetic */ int a;

            b(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.d(this.a);
            }
        }

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i, Handler handler) {
            c(handler).post(new b(i));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new a(typeface));
        }

        public abstract void d(int i);

        public abstract void e(Typeface typeface);
    }

    /* JADX INFO: compiled from: ResourcesCompat.java */
    public static final class d {

        /* JADX INFO: compiled from: ResourcesCompat.java */
        static class a {
            private static final Object a = new Object();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static Method f1208b;
            private static boolean c;

            /* JADX WARN: Code duplicated, block: B:30:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            static void a(Resources.Theme theme) {
                synchronized (a) {
                    if (!c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            f1208b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e2) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e2);
                        }
                        c = true;
                        if (f1208b != null) {
                            try {
                                f1208b.invoke(theme, new Object[0]);
                            } catch (IllegalAccessException | InvocationTargetException e3) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e3);
                                f1208b = null;
                            }
                        }
                    } else if (f1208b != null) {
                        f1208b.invoke(theme, new Object[0]);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: compiled from: ResourcesCompat.java */
        static class b {
            static void a(Resources.Theme theme) {
                theme.rebase();
            }
        }

        public static void a(Resources.Theme theme) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                b.a(theme);
            } else if (i >= 23) {
                a.a(theme);
            }
        }
    }

    private static void a(b bVar, int i, ColorStateList colorStateList) {
        synchronized (c) {
            SparseArray<a> sparseArray = f1203b.get(bVar);
            if (sparseArray == null) {
                sparseArray = new SparseArray<>();
                f1203b.put(bVar, sparseArray);
            }
            sparseArray.append(i, new a(colorStateList, bVar.a.getConfiguration()));
        }
    }

    private static ColorStateList b(b bVar, int i) {
        a aVar;
        synchronized (c) {
            SparseArray<a> sparseArray = f1203b.get(bVar);
            if (sparseArray != null && sparseArray.size() > 0 && (aVar = sparseArray.get(i)) != null) {
                if (aVar.f1204b.equals(bVar.a.getConfiguration())) {
                    return aVar.a;
                }
                sparseArray.remove(i);
            }
            return null;
        }
    }

    public static int c(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 23 ? resources.getColor(i, theme) : resources.getColor(i);
    }

    public static ColorStateList d(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 23) {
            return resources.getColorStateList(i, theme);
        }
        b bVar = new b(resources, theme);
        ColorStateList colorStateListB = b(bVar, i);
        if (colorStateListB != null) {
            return colorStateListB;
        }
        ColorStateList colorStateListJ = j(resources, i, theme);
        if (colorStateListJ == null) {
            return resources.getColorStateList(i);
        }
        a(bVar, i, colorStateListJ);
        return colorStateListJ;
    }

    public static Drawable e(Resources resources, int i, Resources.Theme theme) throws Resources.NotFoundException {
        return Build.VERSION.SDK_INT >= 21 ? resources.getDrawable(i, theme) : resources.getDrawable(i);
    }

    public static Typeface f(Context context, int i) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return l(context, i, new TypedValue(), 0, null, null, false, false);
    }

    public static Typeface g(Context context, int i, TypedValue typedValue, int i2, c cVar) throws Resources.NotFoundException {
        if (context.isRestricted()) {
            return null;
        }
        return l(context, i, typedValue, i2, cVar, null, true, false);
    }

    public static void h(Context context, int i, c cVar, Handler handler) throws Resources.NotFoundException {
        androidx.core.util.g.e(cVar);
        if (context.isRestricted()) {
            cVar.a(-4, handler);
        } else {
            l(context, i, new TypedValue(), 0, cVar, handler, false, false);
        }
    }

    private static TypedValue i() {
        TypedValue typedValue = a.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        a.set(typedValue2);
        return typedValue2;
    }

    private static ColorStateList j(Resources resources, int i, Resources.Theme theme) {
        if (k(resources, i)) {
            return null;
        }
        try {
            return androidx.core.content.f.a.a(resources, resources.getXml(i), theme);
        } catch (Exception e2) {
            Log.e("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            return null;
        }
    }

    private static boolean k(Resources resources, int i) {
        TypedValue typedValueI = i();
        resources.getValue(i, typedValueI, true);
        int i2 = typedValueI.type;
        return i2 >= 28 && i2 <= 31;
    }

    private static Typeface l(Context context, int i, TypedValue typedValue, int i2, c cVar, Handler handler, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceM = m(context, resources, typedValue, i, i2, cVar, handler, z, z2);
        if (typefaceM != null || cVar != null || z2) {
            return typefaceM;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    private static Typeface m(Context context, Resources resources, TypedValue typedValue, int i, int i2, c cVar, Handler handler, boolean z, boolean z2) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (cVar != null) {
                cVar.a(-3, handler);
            }
            return null;
        }
        Typeface typefaceF = androidx.core.graphics.d.f(resources, i, i2);
        if (typefaceF != null) {
            if (cVar != null) {
                cVar.b(typefaceF, handler);
            }
            return typefaceF;
        }
        if (z2) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceD = androidx.core.graphics.d.d(context, resources, i, string, i2);
                if (cVar != null) {
                    if (typefaceD != null) {
                        cVar.b(typefaceD, handler);
                    } else {
                        cVar.a(-3, handler);
                    }
                }
                return typefaceD;
            }
            androidx.core.content.f.c.a aVarB = androidx.core.content.f.c.b(resources.getXml(i), resources);
            if (aVarB != null) {
                return androidx.core.graphics.d.c(context, aVarB, resources, i, i2, cVar, handler, z);
            }
            Log.e("ResourcesCompat", "Failed to find font-family tag");
            if (cVar != null) {
                cVar.a(-3, handler);
            }
            return null;
        } catch (IOException e2) {
            Log.e("ResourcesCompat", "Failed to read xml resource " + string, e2);
            if (cVar != null) {
                cVar.a(-3, handler);
            }
            return null;
        } catch (XmlPullParserException e3) {
            Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e3);
            if (cVar != null) {
                cVar.a(-3, handler);
            }
            return null;
        }
    }
}
