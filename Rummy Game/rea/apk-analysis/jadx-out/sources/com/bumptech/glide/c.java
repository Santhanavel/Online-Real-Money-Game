package com.bumptech.glide;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.l.p;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.data.k;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.j.t;
import com.bumptech.glide.load.j.v;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.q;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.w;
import com.bumptech.glide.load.resource.bitmap.x;
import com.bumptech.glide.load.resource.bitmap.z;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Glide.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {
    private static volatile c j;
    private static volatile boolean k;
    private final j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.y.e f2175b;
    private final com.bumptech.glide.load.engine.z.h c;
    private final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Registry f2176e;
    private final com.bumptech.glide.load.engine.y.b f;
    private final p g;
    private final com.bumptech.glide.l.d h;
    private final List<h> i = new ArrayList();

    /* JADX INFO: compiled from: Glide.java */
    public interface a {
        com.bumptech.glide.request.g F();
    }

    c(Context context, j jVar, com.bumptech.glide.load.engine.z.h hVar, com.bumptech.glide.load.engine.y.e eVar, com.bumptech.glide.load.engine.y.b bVar, p pVar, com.bumptech.glide.l.d dVar, int i, a aVar, Map<Class<?>, i<?, ?>> map, List<com.bumptech.glide.request.f<Object>> list, f fVar) {
        com.bumptech.glide.load.g gVar;
        com.bumptech.glide.load.g xVar;
        MemoryCategory memoryCategory = MemoryCategory.NORMAL;
        this.a = jVar;
        this.f2175b = eVar;
        this.f = bVar;
        this.c = hVar;
        this.g = pVar;
        this.h = dVar;
        Resources resources = context.getResources();
        Registry registry = new Registry();
        this.f2176e = registry;
        registry.o(new DefaultImageHeaderParser());
        if (Build.VERSION.SDK_INT >= 27) {
            this.f2176e.o(new o());
        }
        List<ImageHeaderParser> listG = this.f2176e.g();
        com.bumptech.glide.load.k.g.a aVar2 = new com.bumptech.glide.load.k.g.a(context, listG, eVar, bVar);
        com.bumptech.glide.load.g<ParcelFileDescriptor, Bitmap> gVarH = a0.h(eVar);
        l lVar = new l(this.f2176e.g(), resources.getDisplayMetrics(), eVar, bVar);
        if (!fVar.a(d.b.class) || Build.VERSION.SDK_INT < 28) {
            gVar = new com.bumptech.glide.load.resource.bitmap.g(lVar);
            xVar = new x(lVar, bVar);
        } else {
            xVar = new s();
            gVar = new com.bumptech.glide.load.resource.bitmap.h();
        }
        com.bumptech.glide.load.k.e.d dVar2 = new com.bumptech.glide.load.k.e.d(context);
        com.bumptech.glide.load.j.s.c cVar = new com.bumptech.glide.load.j.s.c(resources);
        com.bumptech.glide.load.j.s.d dVar3 = new com.bumptech.glide.load.j.s.d(resources);
        com.bumptech.glide.load.j.s.b bVar2 = new com.bumptech.glide.load.j.s.b(resources);
        com.bumptech.glide.load.j.s.a aVar3 = new com.bumptech.glide.load.j.s.a(resources);
        com.bumptech.glide.load.resource.bitmap.c cVar2 = new com.bumptech.glide.load.resource.bitmap.c(bVar);
        com.bumptech.glide.load.k.h.a aVar4 = new com.bumptech.glide.load.k.h.a();
        com.bumptech.glide.load.k.h.d dVar4 = new com.bumptech.glide.load.k.h.d();
        ContentResolver contentResolver = context.getContentResolver();
        Registry registry2 = this.f2176e;
        registry2.a(ByteBuffer.class, new com.bumptech.glide.load.j.c());
        registry2.a(InputStream.class, new t(bVar));
        registry2.e("Bitmap", ByteBuffer.class, Bitmap.class, gVar);
        registry2.e("Bitmap", InputStream.class, Bitmap.class, xVar);
        if (ParcelFileDescriptorRewinder.c()) {
            this.f2176e.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, new u(lVar));
        }
        Registry registry3 = this.f2176e;
        registry3.e("Bitmap", ParcelFileDescriptor.class, Bitmap.class, gVarH);
        registry3.e("Bitmap", AssetFileDescriptor.class, Bitmap.class, a0.c(eVar));
        registry3.d(Bitmap.class, Bitmap.class, v.a.b());
        registry3.e("Bitmap", Bitmap.class, Bitmap.class, new z());
        registry3.b(Bitmap.class, cVar2);
        registry3.e("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, gVar));
        registry3.e("BitmapDrawable", InputStream.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, xVar));
        registry3.e("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, gVarH));
        registry3.b(BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.b(eVar, cVar2));
        registry3.e("Gif", InputStream.class, com.bumptech.glide.load.k.g.c.class, new com.bumptech.glide.load.k.g.j(listG, aVar2, bVar));
        registry3.e("Gif", ByteBuffer.class, com.bumptech.glide.load.k.g.c.class, aVar2);
        registry3.b(com.bumptech.glide.load.k.g.c.class, new com.bumptech.glide.load.k.g.d());
        registry3.d(com.bumptech.glide.k.a.class, com.bumptech.glide.k.a.class, v.a.b());
        registry3.e("Bitmap", com.bumptech.glide.k.a.class, Bitmap.class, new com.bumptech.glide.load.k.g.h(eVar));
        registry3.c(Uri.class, Drawable.class, dVar2);
        registry3.c(Uri.class, Bitmap.class, new w(dVar2, eVar));
        registry3.p(new com.bumptech.glide.load.k.d.a.C0134a());
        registry3.d(File.class, ByteBuffer.class, new com.bumptech.glide.load.j.d.b());
        registry3.d(File.class, InputStream.class, new com.bumptech.glide.load.j.f.e());
        registry3.c(File.class, File.class, new com.bumptech.glide.load.k.f.a());
        registry3.d(File.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.j.f.b());
        registry3.d(File.class, File.class, v.a.b());
        registry3.p(new k.a(bVar));
        if (ParcelFileDescriptorRewinder.c()) {
            this.f2176e.p(new ParcelFileDescriptorRewinder.a());
        }
        Registry registry4 = this.f2176e;
        registry4.d(Integer.TYPE, InputStream.class, cVar);
        registry4.d(Integer.TYPE, ParcelFileDescriptor.class, bVar2);
        registry4.d(Integer.class, InputStream.class, cVar);
        registry4.d(Integer.class, ParcelFileDescriptor.class, bVar2);
        registry4.d(Integer.class, Uri.class, dVar3);
        registry4.d(Integer.TYPE, AssetFileDescriptor.class, aVar3);
        registry4.d(Integer.class, AssetFileDescriptor.class, aVar3);
        registry4.d(Integer.TYPE, Uri.class, dVar3);
        registry4.d(String.class, InputStream.class, new com.bumptech.glide.load.j.e.c());
        registry4.d(Uri.class, InputStream.class, new com.bumptech.glide.load.j.e.c());
        registry4.d(String.class, InputStream.class, new com.bumptech.glide.load.j.u.c());
        registry4.d(String.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.j.u.b());
        registry4.d(String.class, AssetFileDescriptor.class, new com.bumptech.glide.load.j.u.a());
        registry4.d(Uri.class, InputStream.class, new com.bumptech.glide.load.j.a.c(context.getAssets()));
        registry4.d(Uri.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.j.a.b(context.getAssets()));
        registry4.d(Uri.class, InputStream.class, new com.bumptech.glide.load.j.y.b.a(context));
        registry4.d(Uri.class, InputStream.class, new com.bumptech.glide.load.j.y.c.a(context));
        if (Build.VERSION.SDK_INT >= 29) {
            this.f2176e.d(Uri.class, InputStream.class, new com.bumptech.glide.load.j.y.d.c(context));
            this.f2176e.d(Uri.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.j.y.d.b(context));
        }
        Registry registry5 = this.f2176e;
        registry5.d(Uri.class, InputStream.class, new com.bumptech.glide.load.j.w.d(contentResolver));
        registry5.d(Uri.class, ParcelFileDescriptor.class, new com.bumptech.glide.load.j.w.b(contentResolver));
        registry5.d(Uri.class, AssetFileDescriptor.class, new com.bumptech.glide.load.j.w.a(contentResolver));
        registry5.d(Uri.class, InputStream.class, new com.bumptech.glide.load.j.x.a());
        registry5.d(URL.class, InputStream.class, new com.bumptech.glide.load.j.y.e.a());
        registry5.d(Uri.class, File.class, new com.bumptech.glide.load.j.k.a(context));
        registry5.d(com.bumptech.glide.load.j.g.class, InputStream.class, new com.bumptech.glide.load.j.y.a.C0130a());
        registry5.d(byte[].class, ByteBuffer.class, new com.bumptech.glide.load.j.b.a());
        registry5.d(byte[].class, InputStream.class, new com.bumptech.glide.load.j.b.d());
        registry5.d(Uri.class, Uri.class, v.a.b());
        registry5.d(Drawable.class, Drawable.class, v.a.b());
        registry5.c(Drawable.class, Drawable.class, new com.bumptech.glide.load.k.e.e());
        registry5.q(Bitmap.class, BitmapDrawable.class, new com.bumptech.glide.load.k.h.b(resources));
        registry5.q(Bitmap.class, byte[].class, aVar4);
        registry5.q(Drawable.class, byte[].class, new com.bumptech.glide.load.k.h.c(eVar, aVar4, dVar4));
        registry5.q(com.bumptech.glide.load.k.g.c.class, byte[].class, dVar4);
        if (Build.VERSION.SDK_INT >= 23) {
            com.bumptech.glide.load.g<ByteBuffer, Bitmap> gVarD = a0.d(eVar);
            this.f2176e.c(ByteBuffer.class, Bitmap.class, gVarD);
            this.f2176e.c(ByteBuffer.class, BitmapDrawable.class, new com.bumptech.glide.load.resource.bitmap.a(resources, gVarD));
        }
        this.d = new e(context, bVar, this.f2176e, new com.bumptech.glide.request.j.g(), aVar, map, list, jVar, fVar, i);
    }

    public static h A(Activity activity) {
        return p(activity).j(activity);
    }

    @Deprecated
    public static h B(Fragment fragment) {
        return p(fragment.getActivity()).k(fragment);
    }

    public static h C(Context context) {
        return p(context).l(context);
    }

    public static h D(View view) {
        return p(view.getContext()).m(view);
    }

    public static h E(androidx.fragment.app.Fragment fragment) {
        return p(fragment.getContext()).n(fragment);
    }

    public static h F(FragmentActivity fragmentActivity) {
        return p(fragmentActivity).o(fragmentActivity);
    }

    private static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (k) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        k = true;
        s(context, generatedAppGlideModule);
        k = false;
    }

    public static void d() {
        q.b().j();
    }

    public static c e(Context context) {
        if (j == null) {
            GeneratedAppGlideModule generatedAppGlideModuleF = f(context.getApplicationContext());
            synchronized (c.class) {
                if (j == null) {
                    a(context, generatedAppGlideModuleF);
                }
            }
        }
        return j;
    }

    private static GeneratedAppGlideModule f(Context context) {
        try {
            return (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext());
        } catch (ClassNotFoundException unused) {
            if (!Log.isLoggable("Glide", 5)) {
                return null;
            }
            Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            return null;
        } catch (IllegalAccessException e2) {
            x(e2);
            throw null;
        } catch (InstantiationException e3) {
            x(e3);
            throw null;
        } catch (NoSuchMethodException e4) {
            x(e4);
            throw null;
        } catch (InvocationTargetException e5) {
            x(e5);
            throw null;
        }
    }

    public static File l(Context context) {
        return m(context, "image_manager_disk_cache");
    }

    public static File m(Context context, String str) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            if (Log.isLoggable("Glide", 6)) {
                Log.e("Glide", "default disk cache dir is null");
            }
            return null;
        }
        File file = new File(cacheDir, str);
        if (file.isDirectory() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    private static p p(Context context) {
        com.bumptech.glide.p.j.e(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return e(context).o();
    }

    public static void q(Context context, d dVar) {
        GeneratedAppGlideModule generatedAppGlideModuleF = f(context);
        synchronized (c.class) {
            if (j != null) {
                w();
            }
            t(context, dVar, generatedAppGlideModuleF);
        }
    }

    @Deprecated
    public static synchronized void r(c cVar) {
        if (j != null) {
            w();
        }
        j = cVar;
    }

    private static void s(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        t(context, new d(), generatedAppGlideModule);
    }

    private static void t(Context context, d dVar, GeneratedAppGlideModule generatedAppGlideModule) {
        Context applicationContext = context.getApplicationContext();
        List<com.bumptech.glide.m.b> listEmptyList = Collections.emptyList();
        if (generatedAppGlideModule == null || generatedAppGlideModule.isManifestParsingEnabled()) {
            listEmptyList = new com.bumptech.glide.m.d(applicationContext).a();
        }
        if (generatedAppGlideModule != null && !generatedAppGlideModule.a().isEmpty()) {
            Set<Class<?>> setA = generatedAppGlideModule.a();
            Iterator<com.bumptech.glide.m.b> it = listEmptyList.iterator();
            while (it.hasNext()) {
                com.bumptech.glide.m.b next = it.next();
                if (setA.contains(next.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + next);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator<com.bumptech.glide.m.b> it2 = listEmptyList.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + it2.next().getClass());
            }
        }
        dVar.b(generatedAppGlideModule != null ? generatedAppGlideModule.b() : null);
        Iterator<com.bumptech.glide.m.b> it3 = listEmptyList.iterator();
        while (it3.hasNext()) {
            it3.next().a(applicationContext, dVar);
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.applyOptions(applicationContext, dVar);
        }
        c cVarA = dVar.a(applicationContext);
        for (com.bumptech.glide.m.b bVar : listEmptyList) {
            try {
                bVar.b(applicationContext, cVarA, cVarA.f2176e);
            } catch (AbstractMethodError e2) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + bVar.getClass().getName(), e2);
            }
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.registerComponents(applicationContext, cVarA, cVarA.f2176e);
        }
        applicationContext.registerComponentCallbacks(cVarA);
        j = cVarA;
    }

    public static void w() {
        synchronized (c.class) {
            if (j != null) {
                j.j().getApplicationContext().unregisterComponentCallbacks(j);
                j.a.m();
            }
            j = null;
        }
    }

    private static void x(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    public void b() {
        com.bumptech.glide.p.k.a();
        this.a.e();
    }

    public void c() {
        com.bumptech.glide.p.k.b();
        this.c.b();
        this.f2175b.b();
        this.f.b();
    }

    public com.bumptech.glide.load.engine.y.b g() {
        return this.f;
    }

    public com.bumptech.glide.load.engine.y.e h() {
        return this.f2175b;
    }

    com.bumptech.glide.l.d i() {
        return this.h;
    }

    public Context j() {
        return this.d.getBaseContext();
    }

    e k() {
        return this.d;
    }

    public Registry n() {
        return this.f2176e;
    }

    public p o() {
        return this.g;
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        c();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        y(i);
    }

    void u(h hVar) {
        synchronized (this.i) {
            if (this.i.contains(hVar)) {
                throw new IllegalStateException("Cannot register already registered manager");
            }
            this.i.add(hVar);
        }
    }

    boolean v(com.bumptech.glide.request.j.j<?> jVar) {
        synchronized (this.i) {
            Iterator<h> it = this.i.iterator();
            while (it.hasNext()) {
                if (it.next().untrack(jVar)) {
                    return true;
                }
            }
            return false;
        }
    }

    public void y(int i) {
        com.bumptech.glide.p.k.b();
        synchronized (this.i) {
            Iterator<h> it = this.i.iterator();
            while (it.hasNext()) {
                it.next().onTrimMemory(i);
            }
        }
        this.c.a(i);
        this.f2175b.a(i);
        this.f.a(i);
    }

    void z(h hVar) {
        synchronized (this.i) {
            if (!this.i.contains(hVar)) {
                throw new IllegalStateException("Cannot unregister not yet registered manager");
            }
            this.i.remove(hVar);
        }
    }
}
