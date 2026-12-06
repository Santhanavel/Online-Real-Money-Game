package com.google.android.play.core.assetpacks;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class a0 {
    private static final com.google.android.play.core.internal.g c = new com.google.android.play.core.internal.g("AssetPackStorage");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2 f4282b;

    static {
        TimeUnit.DAYS.toMillis(14L);
        TimeUnit.DAYS.toMillis(28L);
    }

    a0(Context context, f2 f2Var) {
        this.a = context;
        this.f4282b = f2Var;
    }

    private final File d(String str, int i) {
        return new File(e(str), String.valueOf(i));
    }

    private final File e(String str) {
        return new File(n(), str);
    }

    private final File f(String str, int i, long j) {
        return new File(x(str, i, j), "merge.tmp");
    }

    private static void g(File file) {
        if (file.listFiles() == null || file.listFiles().length <= 1) {
            return;
        }
        long j = j(file);
        for (File file2 : file.listFiles()) {
            if (!file2.getName().equals(String.valueOf(j)) && !file2.getName().equals("stale.tmp")) {
                o(file2);
            }
        }
    }

    private static long h(File file) {
        return i(file, true);
    }

    private static long i(File file, boolean z) {
        if (!file.exists()) {
            return -1L;
        }
        ArrayList arrayList = new ArrayList();
        if (z && file.listFiles().length > 1) {
            c.e("Multiple pack versions found, using highest version code.", new Object[0]);
        }
        try {
            for (File file2 : file.listFiles()) {
                if (!file2.getName().equals("stale.tmp")) {
                    arrayList.add(Long.valueOf(file2.getName()));
                }
            }
        } catch (NumberFormatException e2) {
            c.c(e2, "Corrupt asset pack directories.", new Object[0]);
        }
        if (arrayList.isEmpty()) {
            return -1L;
        }
        Collections.sort(arrayList);
        return ((Long) arrayList.get(arrayList.size() - 1)).longValue();
    }

    private static long j(File file) {
        return i(file, false);
    }

    private final List<File> k() {
        ArrayList arrayList = new ArrayList();
        try {
            if (n().exists() && n().listFiles() != null) {
                for (File file : n().listFiles()) {
                    if (!file.getCanonicalPath().equals(m().getCanonicalPath())) {
                        arrayList.add(file);
                    }
                }
                return arrayList;
            }
            return arrayList;
        } catch (IOException e2) {
            c.b("Could not process directory while scanning installed packs. %s", e2);
        }
    }

    private final File l(String str, int i, long j) {
        return new File(new File(new File(m(), str), String.valueOf(i)), String.valueOf(j));
    }

    private final File m() {
        return new File(n(), "_tmp");
    }

    private final File n() {
        return new File(this.a.getFilesDir(), "assetpacks");
    }

    private static boolean o(File file) {
        boolean zO;
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            zO = true;
            for (File file2 : fileArrListFiles) {
                zO &= o(file2);
            }
        } else {
            zO = true;
        }
        return file.delete() && true == zO;
    }

    final File A(String str, int i, long j, String str2) {
        return new File(C(str, i, j, str2), "checkpoint.dat");
    }

    final File B(String str, int i, long j, String str2) {
        return new File(C(str, i, j, str2), "checkpoint_ext.dat");
    }

    final File C(String str, int i, long j, String str2) {
        return new File(D(str, i, j), str2);
    }

    final File D(String str, int i, long j) {
        return new File(new File(l(str, i, j), "_slices"), "_metadata");
    }

    final void E(String str, int i, long j) {
        File fileE = e(str);
        if (fileE.exists()) {
            for (File file : fileE.listFiles()) {
                if (!file.getName().equals(String.valueOf(i)) && !file.getName().equals("stale.tmp")) {
                    o(file);
                } else if (file.getName().equals(String.valueOf(i))) {
                    for (File file2 : file.listFiles()) {
                        if (!file2.getName().equals(String.valueOf(j))) {
                            o(file2);
                        }
                    }
                }
            }
        }
    }

    final void F() {
        for (File file : k()) {
            if (file.listFiles() != null) {
                g(file);
                long j = j(file);
                if (this.f4282b.a() != j) {
                    try {
                        new File(new File(file, String.valueOf(j)), "stale.tmp").createNewFile();
                    } catch (IOException unused) {
                        c.b("Could not write staleness marker.", new Object[0]);
                    }
                }
                for (File file2 : file.listFiles()) {
                    g(file2);
                }
            }
        }
    }

    final int G(String str) {
        return (int) h(e(str));
    }

    final long H(String str) {
        return h(d(str, G(str)));
    }

    final void I() {
        o(n());
    }

    final void a(List<String> list) {
        int iA = this.f4282b.a();
        for (File file : k()) {
            if (!list.contains(file.getName()) && h(file) != iA) {
                o(file);
            }
        }
    }

    final void b(String str, int i, long j) {
        if (l(str, i, j).exists()) {
            o(l(str, i, j));
        }
    }

    final void c(String str, int i, long j) {
        if (t(str, i, j).exists()) {
            o(t(str, i, j));
        }
    }

    final Map<String, a> p() {
        HashMap map = new HashMap();
        try {
            for (File file : k()) {
                a aVarR = r(file.getName());
                if (aVarR != null) {
                    map.put(file.getName(), aVarR);
                }
            }
        } catch (IOException e2) {
            c.b("Could not process directory while scanning installed packs: %s", e2);
        }
        return map;
    }

    final Map<String, Long> q() {
        HashMap map = new HashMap();
        for (String str : p().keySet()) {
            map.put(str, Long.valueOf(H(str)));
        }
        return map;
    }

    final a r(String str) throws IOException {
        String strS = s(str);
        if (strS == null) {
            return null;
        }
        File file = new File(strS, "assets");
        if (file.isDirectory()) {
            return a.b(strS, file.getCanonicalPath());
        }
        c.b("Failed to find assets directory: %s", file);
        return null;
    }

    final String s(String str) throws IOException {
        int length;
        File file = new File(n(), str);
        if (!file.exists()) {
            c.a("Pack not found with pack name: %s", str);
            return null;
        }
        File file2 = new File(file, String.valueOf(this.f4282b.a()));
        if (!file2.exists()) {
            c.a("Pack not found with pack name: %s app version: %s", str, Integer.valueOf(this.f4282b.a()));
            return null;
        }
        File[] fileArrListFiles = file2.listFiles();
        if (fileArrListFiles == null || (length = fileArrListFiles.length) == 0) {
            c.a("No pack version found for pack name: %s app version: %s", str, Integer.valueOf(this.f4282b.a()));
            return null;
        }
        if (length <= 1) {
            return fileArrListFiles[0].getCanonicalPath();
        }
        c.b("Multiple pack versions found for pack name: %s app version: %s", str, Integer.valueOf(this.f4282b.a()));
        return null;
    }

    final File t(String str, int i, long j) {
        return new File(d(str, i), String.valueOf(j));
    }

    final File u(String str, int i, long j) {
        return new File(t(str, i, j), "_metadata");
    }

    final File v(String str, int i, long j, String str2) {
        return new File(new File(new File(l(str, i, j), "_slices"), "_unverified"), str2);
    }

    final File w(String str, int i, long j, String str2) {
        return new File(new File(new File(l(str, i, j), "_slices"), "_verified"), str2);
    }

    final File x(String str, int i, long j) {
        return new File(l(str, i, j), "_packs");
    }

    final int y(String str, int i, long j) throws IOException {
        File fileF = f(str, i, j);
        if (!fileF.exists()) {
            return 0;
        }
        Properties properties = new Properties();
        FileInputStream fileInputStream = new FileInputStream(fileF);
        try {
            properties.load(fileInputStream);
            fileInputStream.close();
            if (properties.getProperty("numberOfMerges") == null) {
                throw new s0("Merge checkpoint file corrupt.");
            }
            try {
                return Integer.parseInt(properties.getProperty("numberOfMerges"));
            } catch (NumberFormatException e2) {
                throw new s0("Merge checkpoint file corrupt.", e2);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                com.google.android.play.core.internal.b1.a(th, th2);
            }
            throw th;
        }
    }

    final void z(String str, int i, long j, int i2) throws IOException {
        File fileF = f(str, i, j);
        Properties properties = new Properties();
        properties.put("numberOfMerges", String.valueOf(i2));
        fileF.getParentFile().mkdirs();
        fileF.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(fileF);
        properties.store(fileOutputStream, (String) null);
        fileOutputStream.close();
    }
}
