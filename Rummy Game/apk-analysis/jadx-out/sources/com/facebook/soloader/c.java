package com.facebook.soloader;

import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: DirectorySoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends k {
    protected final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f3223b;

    public c(File file, int i) {
        this.a = file;
        this.f3223b = i;
    }

    private static String[] d(File file) throws IOException {
        if (SoLoader.a) {
            Api18TraceUtils.a("SoLoader.getElfDependencies[", file.getName(), "]");
        }
        try {
            return MinElf.a(file);
        } finally {
            if (SoLoader.a) {
                Api18TraceUtils.b();
            }
        }
    }

    private static void e(File file, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        String[] strArrD = d(file);
        Log.d("SoLoader", "Loading lib dependencies: " + Arrays.toString(strArrD));
        for (String str : strArrD) {
            if (!str.startsWith("/")) {
                SoLoader.l(str, i | 1, threadPolicy);
            }
        }
    }

    @Override // com.facebook.soloader.k
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        return f(str, i, this.a, threadPolicy);
    }

    @Override // com.facebook.soloader.k
    public File c(String str) throws IOException {
        File file = new File(this.a, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    protected int f(String str, int i, File file, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        File file2 = new File(file, str);
        if (!file2.exists()) {
            Log.d("SoLoader", str + " not found on " + file.getCanonicalPath());
            return 0;
        }
        Log.d("SoLoader", str + " found on " + file.getCanonicalPath());
        if ((i & 1) != 0 && (this.f3223b & 2) != 0) {
            Log.d("SoLoader", str + " loaded implicitly");
            return 2;
        }
        if ((this.f3223b & 1) != 0) {
            e(file2, i, threadPolicy);
        } else {
            Log.d("SoLoader", "Not resolving dependencies for " + str);
        }
        try {
            SoLoader.f3217b.a(file2.getAbsolutePath(), i);
            return 1;
        } catch (UnsatisfiedLinkError e2) {
            if (!e2.getMessage().contains("bad ELF magic")) {
                throw e2;
            }
            Log.d("SoLoader", "Corrupted lib file detected");
            return 3;
        }
    }

    @Override // com.facebook.soloader.k
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.a.getCanonicalPath());
        } catch (IOException unused) {
            name = this.a.getName();
        }
        return getClass().getName() + "[root = " + name + " flags = " + this.f3223b + ']';
    }
}
