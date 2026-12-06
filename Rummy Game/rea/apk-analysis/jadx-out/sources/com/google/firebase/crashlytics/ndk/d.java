package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.model.b0;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: CrashpadController.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private static final Charset d = Charset.forName("UTF-8");
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f4660b;
    private final com.google.firebase.crashlytics.h.l.f c;

    d(Context context, f fVar, com.google.firebase.crashlytics.h.l.f fVar2) {
        this.a = context;
        this.f4660b = fVar;
        this.c = fVar2;
    }

    private static File b(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    private static void h(com.google.firebase.crashlytics.h.l.f fVar, String str, String str2, String str3) throws Throwable {
        j(new File(fVar.i(str), str3), str2);
    }

    private static void j(File file, String str) throws Throwable {
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), d));
            try {
                bufferedWriter2.write(str);
                CommonUtils.e(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                CommonUtils.e(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                CommonUtils.e(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public g a(String str) {
        File fileI = this.c.i(str);
        File file = new File(fileI, "pending");
        com.google.firebase.crashlytics.h.f.f().i("Minidump directory: " + file.getAbsolutePath());
        File fileB = b(file, ".dmp");
        com.google.firebase.crashlytics.h.f fVarF = com.google.firebase.crashlytics.h.f.f();
        StringBuilder sb = new StringBuilder();
        sb.append("Minidump file ");
        sb.append((fileB == null || !fileB.exists()) ? "does not exist" : "exists");
        fVarF.i(sb.toString());
        g.b bVar = new g.b();
        if (fileI != null && fileI.exists() && file.exists()) {
            bVar.l(b(file, ".dmp"));
            bVar.k(b(fileI, ".device_info"));
            bVar.n(new File(fileI, "session.json"));
            bVar.h(new File(fileI, "app.json"));
            bVar.j(new File(fileI, "device.json"));
            bVar.m(new File(fileI, "os.json"));
        }
        return bVar.i();
    }

    public boolean c(String str) {
        File file = a(str).a;
        return file != null && file.exists();
    }

    public boolean d(String str, String str2, long j, b0 b0Var) throws Throwable {
        File fileI = this.c.i(str);
        if (fileI == null) {
            return false;
        }
        try {
            if (!this.f4660b.a(fileI.getCanonicalPath(), this.a.getAssets())) {
                return false;
            }
            e(str, str2, j);
            f(str, b0Var.a());
            i(str, b0Var.d());
            g(str, b0Var.c());
            return true;
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().e("Error initializing Crashlytics NDK", e2);
            return false;
        }
    }

    public void e(String str, String str2, long j) throws Throwable {
        h(this.c, str, i.b(str, str2, j), "session.json");
    }

    public void f(String str, b0.a aVar) throws Throwable {
        h(this.c, str, i.c(aVar.a(), aVar.f(), aVar.g(), aVar.e(), aVar.c(), aVar.d().d(), aVar.d().e()), "app.json");
    }

    public void g(String str, b0.b bVar) throws Throwable {
        h(this.c, str, i.d(bVar.a(), bVar.g(), bVar.b(), bVar.j(), bVar.d(), bVar.e(), bVar.i(), bVar.f(), bVar.h()), "device.json");
    }

    public void i(String str, b0.c cVar) throws Throwable {
        h(this.c, str, i.e(cVar.d(), cVar.c(), cVar.b()), "os.json");
    }
}
