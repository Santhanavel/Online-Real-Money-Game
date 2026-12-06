package com.google.android.play.core.internal;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class g0 implements u {
    g0() {
    }

    public static void c(ClassLoader classLoader, Set<File> set, f0 f0Var) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<File> it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getParentFile());
        }
        Object objE = b0.e(classLoader);
        p0 p0VarC = q0.c(objE, "nativeLibraryDirectories", List.class);
        synchronized (com.google.android.play.core.splitinstall.g.class) {
            ArrayList arrayList = new ArrayList((Collection) p0VarC.a());
            hashSet.removeAll(arrayList);
            arrayList.addAll(hashSet);
            p0VarC.b(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Object[] objArrA = f0Var.a(objE, new ArrayList(hashSet), arrayList2);
        if (arrayList2.isEmpty()) {
            synchronized (com.google.android.play.core.splitinstall.g.class) {
                q0.d(objE, "nativeLibraryPathElements", Object.class).e(Arrays.asList(objArrA));
            }
            return;
        }
        bp bpVar = new bp("Error in makePathElements");
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            b1.a(bpVar, arrayList2.get(i));
        }
        throw bpVar;
    }

    static a0 d() {
        return new d0();
    }

    static f0 e() {
        return new e0();
    }

    public static boolean f(ClassLoader classLoader, File file, File file2, boolean z) {
        return b0.d(classLoader, file, file2, z, d(), "zip", b0.g());
    }

    @Override // com.google.android.play.core.internal.u
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return f(classLoader, file, file2, z);
    }

    @Override // com.google.android.play.core.internal.u
    public final void b(ClassLoader classLoader, Set<File> set) {
        c(classLoader, set, e());
    }
}
