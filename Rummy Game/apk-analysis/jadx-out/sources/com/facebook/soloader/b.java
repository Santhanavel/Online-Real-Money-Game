package com.facebook.soloader;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: ApplicationSoSource.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends k {
    private Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3222b;
    private c c;

    public b(Context context, int i) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        if (applicationContext == null) {
            Log.w("SoLoader", "context.getApplicationContext returned null, holding reference to original context.");
            this.a = context;
        }
        this.f3222b = i;
        this.c = new c(new File(this.a.getApplicationInfo().nativeLibraryDir), i);
    }

    public static File e(Context context) {
        return new File(context.getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.k
    public int a(String str, int i, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        return this.c.a(str, i, threadPolicy);
    }

    @Override // com.facebook.soloader.k
    protected void b(int i) throws IOException {
        this.c.b(i);
    }

    @Override // com.facebook.soloader.k
    public File c(String str) throws IOException {
        return this.c.c(str);
    }

    public boolean d() throws IOException {
        File file = this.c.a;
        Context contextF = f();
        File fileE = e(contextF);
        if (file.equals(fileE)) {
            return false;
        }
        Log.d("SoLoader", "Native library directory updated from " + file + " to " + fileE);
        int i = this.f3222b | 1;
        this.f3222b = i;
        c cVar = new c(fileE, i);
        this.c = cVar;
        cVar.b(this.f3222b);
        this.a = contextF;
        return true;
    }

    public Context f() {
        try {
            return this.a.createPackageContext(this.a.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // com.facebook.soloader.k
    public String toString() {
        return this.c.toString();
    }
}
