package com.google.android.play.core.splitcompat;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.google.android.play.core.internal.b1;
import com.google.android.play.core.internal.bp;
import com.google.android.play.core.internal.s;
import com.google.android.play.core.internal.t;
import com.google.android.play.core.internal.u;
import com.google.android.play.core.internal.v;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final AtomicReference<a> d = new AtomicReference<>(null);
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f4405b = new HashSet();
    private final b c;

    private a(Context context) {
        try {
            d dVar = new d(context);
            this.a = dVar;
            this.c = new b(dVar);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new bp(e2);
        }
    }

    public static boolean a(Context context) {
        return e(context, true);
    }

    public static boolean b() {
        return d.get() != null;
    }

    private static boolean d() {
        return Build.VERSION.SDK_INT < 21;
    }

    private static boolean e(Context context, boolean z) {
        if (d()) {
            return false;
        }
        boolean zCompareAndSet = d.compareAndSet(null, new a(context));
        a aVar = d.get();
        if (zCompareAndSet) {
            com.google.android.play.core.splitinstall.l.a.b(new s(context, q.a(), new t(context, aVar.a, new v(), null), aVar.a, new q()));
            com.google.android.play.core.splitinstall.i.a(new m(aVar));
            q.a().execute(new n(context));
        }
        try {
            aVar.f(context, z);
            return true;
        } catch (Exception e2) {
            Log.e("SplitCompat", "Error installing additional splits", e2);
            return false;
        }
    }

    private final synchronized void f(Context context, boolean z) throws IOException {
        ZipFile zipFile;
        if (z) {
            this.a.a();
        } else {
            q.a().execute(new o(this));
        }
        String packageName = context.getPackageName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            List<String> arrayList = packageInfo.splitNames == null ? new ArrayList() : Arrays.asList(packageInfo.splitNames);
            Set<r> setI = this.a.i();
            HashSet hashSet = new HashSet();
            Iterator<r> it = setI.iterator();
            while (it.hasNext()) {
                String strB = it.next().b();
                if (arrayList.contains(strB)) {
                    if (z) {
                        this.a.n(strB);
                    } else {
                        hashSet.add(strB);
                    }
                    it.remove();
                }
            }
            if (!hashSet.isEmpty()) {
                q.a().execute(new p(this, hashSet));
            }
            HashSet hashSet2 = new HashSet();
            Iterator<r> it2 = setI.iterator();
            while (it2.hasNext()) {
                String strB2 = it2.next().b();
                if (!com.google.android.play.core.splitinstall.j.b(strB2)) {
                    hashSet2.add(strB2);
                }
            }
            for (String str : arrayList) {
                if (!com.google.android.play.core.splitinstall.j.b(str)) {
                    hashSet2.add(str);
                }
            }
            HashSet<r> hashSet3 = new HashSet(setI.size());
            for (r rVar : setI) {
                if (!com.google.android.play.core.splitinstall.j.a(rVar.b())) {
                    String strB3 = rVar.b();
                    if (hashSet2.contains(com.google.android.play.core.splitinstall.j.a(strB3) ? "" : strB3.split("\\.config\\.", 2)[0])) {
                    }
                }
                hashSet3.add(rVar);
            }
            l lVar = new l(this.a);
            u uVarA = v.a();
            ClassLoader classLoader = context.getClassLoader();
            if (z) {
                uVarA.b(classLoader, lVar.a());
            } else {
                Iterator it3 = hashSet3.iterator();
                while (it3.hasNext()) {
                    Set<File> setB = lVar.b((r) it3.next());
                    if (setB == null) {
                        it3.remove();
                    } else {
                        uVarA.b(classLoader, setB);
                    }
                }
            }
            HashSet hashSet4 = new HashSet();
            for (r rVar2 : hashSet3) {
                try {
                    zipFile = new ZipFile(rVar2.a());
                    try {
                        ZipEntry entry = zipFile.getEntry("classes.dex");
                        zipFile.close();
                        if (entry == null || uVarA.a(classLoader, this.a.h(rVar2.b()), rVar2.a(), z)) {
                            hashSet4.add(rVar2.a());
                        } else {
                            String strValueOf = String.valueOf(rVar2.a());
                            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 24);
                            sb.append("split was not installed ");
                            sb.append(strValueOf);
                            Log.w("SplitCompat", sb.toString());
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException e3) {
                                b1.a(e, e3);
                            }
                        }
                        throw e;
                    }
                } catch (IOException e4) {
                    e = e4;
                    zipFile = null;
                }
            }
            this.c.a(context, hashSet4);
            HashSet hashSet5 = new HashSet();
            for (r rVar3 : hashSet3) {
                if (hashSet4.contains(rVar3.a())) {
                    String strB4 = rVar3.b();
                    StringBuilder sb2 = new StringBuilder(strB4.length() + 30);
                    sb2.append("Split '");
                    sb2.append(strB4);
                    sb2.append("' installation emulated");
                    Log.d("SplitCompat", sb2.toString());
                    hashSet5.add(rVar3.b());
                } else {
                    String strB5 = rVar3.b();
                    StringBuilder sb3 = new StringBuilder(strB5.length() + 35);
                    sb3.append("Split '");
                    sb3.append(strB5);
                    sb3.append("' installation not emulated.");
                    Log.d("SplitCompat", sb3.toString());
                }
            }
            synchronized (this.f4405b) {
                this.f4405b.addAll(hashSet5);
            }
        } catch (PackageManager.NameNotFoundException e5) {
            throw new IOException(String.format("Cannot load data for application '%s'", packageName), e5);
        }
    }

    public static boolean g(Context context) {
        return e(context, false);
    }
}
