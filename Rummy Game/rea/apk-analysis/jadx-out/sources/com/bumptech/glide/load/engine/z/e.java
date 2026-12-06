package com.bumptech.glide.load.engine.z;

import android.util.Log;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: DiskLruCacheWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f2305b;
    private final long c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.j.a f2306e;
    private final c d = new c();
    private final j a = new j();

    @Deprecated
    protected e(File file, long j) {
        this.f2305b = file;
        this.c = j;
    }

    public static a c(File file, long j) {
        return new e(file, j);
    }

    private synchronized com.bumptech.glide.j.a d() throws IOException {
        if (this.f2306e == null) {
            this.f2306e = com.bumptech.glide.j.a.J(this.f2305b, 1, 1, this.c);
        }
        return this.f2306e;
    }

    private synchronized void e() {
        this.f2306e = null;
    }

    @Override // com.bumptech.glide.load.engine.z.a
    public void a(com.bumptech.glide.load.c cVar, a.b bVar) {
        String strB = this.a.b(cVar);
        this.d.a(strB);
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strB + " for for Key: " + cVar);
            }
            try {
                com.bumptech.glide.j.a aVarD = d();
                if (aVarD.G(strB) != null) {
                    this.d.b(strB);
                    return;
                }
                com.bumptech.glide.j.a.c cVarD = aVarD.D(strB);
                if (cVarD == null) {
                    throw new IllegalStateException("Had two simultaneous puts for: " + strB);
                }
                try {
                    if (bVar.a(cVarD.f(0))) {
                        cVarD.e();
                    }
                    cVarD.b();
                    this.d.b(strB);
                } catch (Throwable th) {
                    cVarD.b();
                    throw th;
                }
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
                }
            }
        } catch (Throwable th2) {
            this.d.b(strB);
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.z.a
    public File b(com.bumptech.glide.load.c cVar) {
        String strB = this.a.b(cVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strB + " for for Key: " + cVar);
        }
        try {
            com.bumptech.glide.j.a.e eVarG = d().G(strB);
            if (eVarG != null) {
                return eVarG.a(0);
            }
            return null;
        } catch (IOException e2) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    @Override // com.bumptech.glide.load.engine.z.a
    public synchronized void clear() {
        try {
            try {
                d().y();
            } catch (IOException e2) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", e2);
                }
            }
            e();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }
}
