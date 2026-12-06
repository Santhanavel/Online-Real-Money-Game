package com.google.android.play.core.internal;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class b0 implements u {
    b0() {
    }

    static void c(ClassLoader classLoader, Set<File> set) {
        if (set.isEmpty()) {
            return;
        }
        HashSet hashSet = new HashSet();
        for (File file : set) {
            String strValueOf = String.valueOf(file.getParentFile().getAbsolutePath());
            Log.d("Splitcompat", strValueOf.length() != 0 ? "Adding native library parent directory: ".concat(strValueOf) : new String("Adding native library parent directory: "));
            hashSet.add(file.getParentFile());
        }
        p0 p0VarD = q0.d(e(classLoader), "nativeLibraryDirectories", File.class);
        hashSet.removeAll(Arrays.asList((File[]) p0VarD.a()));
        synchronized (com.google.android.play.core.splitinstall.g.class) {
            int size = hashSet.size();
            StringBuilder sb = new StringBuilder(30);
            sb.append("Adding directories ");
            sb.append(size);
            Log.d("Splitcompat", sb.toString());
            p0VarD.e(hashSet);
        }
    }

    static boolean d(ClassLoader classLoader, File file, File file2, boolean z, a0 a0Var, String str, y yVar) {
        ArrayList<IOException> arrayList = new ArrayList<>();
        Object objE = e(classLoader);
        p0 p0VarD = q0.d(objE, "dexElements", Object.class);
        List listAsList = Arrays.asList((Object[]) p0VarD.a());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList2.add((File) q0.c(it.next(), str, File.class).a());
        }
        if (arrayList2.contains(file2)) {
            return true;
        }
        if (!z && !yVar.a(objE, file2, file)) {
            String strValueOf = String.valueOf(file2.getPath());
            Log.w("SplitCompat", strValueOf.length() != 0 ? "Should be optimized ".concat(strValueOf) : new String("Should be optimized "));
            return false;
        }
        p0VarD.d(Arrays.asList(a0Var.a(objE, new ArrayList<>(Collections.singleton(file2)), file, arrayList)));
        if (arrayList.isEmpty()) {
            return true;
        }
        bp bpVar = new bp("DexPathList.makeDexElement failed");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            IOException iOException = arrayList.get(i);
            Log.e("SplitCompat", "DexPathList.makeDexElement failed", iOException);
            b1.a(bpVar, iOException);
        }
        q0.d(objE, "dexElementsSuppressedExceptions", IOException.class).d(arrayList);
        throw bpVar;
    }

    static Object e(ClassLoader classLoader) {
        return q0.c(classLoader, "pathList", Object.class).a();
    }

    static a0 f() {
        return new w();
    }

    static y g() {
        return new x();
    }

    @Override // com.google.android.play.core.internal.u
    public final boolean a(ClassLoader classLoader, File file, File file2, boolean z) {
        return d(classLoader, file, file2, z, f(), "zip", g());
    }

    @Override // com.google.android.play.core.internal.u
    public final void b(ClassLoader classLoader, Set<File> set) {
        c(classLoader, set);
    }
}
