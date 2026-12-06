package com.google.firebase.crashlytics.h.l;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FileStore.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    private final File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f4500b;
    private final File c;
    private final File d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f4501e;
    private final File f;

    public f(Context context) {
        String str;
        this.a = context.getFilesDir();
        if (v()) {
            str = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator + u(Application.getProcessName());
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File file = new File(this.a, str);
        q(file);
        this.f4500b = file;
        File file2 = new File(this.f4500b, "open-sessions");
        q(file2);
        this.c = file2;
        File file3 = new File(this.f4500b, "reports");
        q(file3);
        this.d = file3;
        File file4 = new File(this.f4500b, "priority-reports");
        q(file4);
        this.f4501e = file4;
        File file5 = new File(this.f4500b, "native-reports");
        q(file5);
        this.f = file5;
    }

    private void a(File file) {
        if (file.exists() && s(file)) {
            com.google.firebase.crashlytics.h.f.f().b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    private File n(String str) {
        File file = new File(this.c, str);
        r(file);
        return file;
    }

    private static synchronized File q(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return file;
            }
            com.google.firebase.crashlytics.h.f.f().b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
            file.delete();
        }
        if (!file.mkdirs()) {
            com.google.firebase.crashlytics.h.f.f().d("Could not create Crashlytics-specific directory: " + file);
        }
        return file;
    }

    private static File r(File file) {
        file.mkdirs();
        return file;
    }

    static boolean s(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                s(file2);
            }
        }
        return file.delete();
    }

    private static <T> List<T> t(T[] tArr) {
        return tArr == null ? Collections.emptyList() : Arrays.asList(tArr);
    }

    static String u(String str) {
        return str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    @SuppressLint({"AnnotateVersionCheck"})
    private static boolean v() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public void b() {
        a(new File(this.a, ".com.google.firebase.crashlytics"));
        a(new File(this.a, ".com.google.firebase.crashlytics-ndk"));
        if (v()) {
            a(new File(this.a, ".com.google.firebase.crashlytics.files.v1"));
        }
    }

    public boolean c(String str) {
        return s(new File(this.c, str));
    }

    public List<String> d() {
        return t(this.c.list());
    }

    public File e(String str) {
        return new File(this.f4500b, str);
    }

    public List<File> f(FilenameFilter filenameFilter) {
        return t(this.f4500b.listFiles(filenameFilter));
    }

    public File g(String str) {
        return new File(this.f, str);
    }

    public List<File> h() {
        return t(this.f.listFiles());
    }

    public File i(String str) {
        File file = new File(n(str), "native");
        r(file);
        return file;
    }

    public File j(String str) {
        return new File(this.f4501e, str);
    }

    public List<File> k() {
        return t(this.f4501e.listFiles());
    }

    public File l(String str) {
        return new File(this.d, str);
    }

    public List<File> m() {
        return t(this.d.listFiles());
    }

    public File o(String str, String str2) {
        return new File(n(str), str2);
    }

    public List<File> p(String str, FilenameFilter filenameFilter) {
        return t(n(str).listFiles(filenameFilter));
    }
}
