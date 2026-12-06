package com.google.android.play.core.assetpacks;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes2.dex */
final class i2 {
    private static final com.google.android.play.core.internal.g c = new com.google.android.play.core.internal.g("PatchSliceTaskHandler");
    private final a0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.c1<j3> f4318b;

    i2(a0 a0Var, com.google.android.play.core.internal.c1<j3> c1Var) {
        this.a = a0Var;
        this.f4318b = c1Var;
    }

    public final void a(h2 h2Var) {
        File fileT = this.a.t(h2Var.f4331b, h2Var.c, h2Var.d);
        File file = new File(this.a.u(h2Var.f4331b, h2Var.c, h2Var.d), h2Var.h);
        try {
            InputStream gZIPInputStream = h2Var.j;
            if (h2Var.g == 2) {
                gZIPInputStream = new GZIPInputStream(gZIPInputStream, 8192);
            }
            try {
                d0 d0Var = new d0(fileT, file);
                File fileV = this.a.v(h2Var.f4331b, h2Var.f4313e, h2Var.f, h2Var.h);
                if (!fileV.exists()) {
                    fileV.mkdirs();
                }
                l2 l2Var = new l2(this.a, h2Var.f4331b, h2Var.f4313e, h2Var.f, h2Var.h);
                com.google.android.play.core.internal.q0.k(d0Var, gZIPInputStream, new v0(fileV, l2Var), h2Var.i);
                l2Var.d(0);
                gZIPInputStream.close();
                c.d("Patching and extraction finished for slice %s of pack %s.", h2Var.h, h2Var.f4331b);
                this.f4318b.a().c(h2Var.a, h2Var.f4331b, h2Var.h, 0);
                try {
                    h2Var.j.close();
                } catch (IOException unused) {
                    c.e("Could not close file for slice %s of pack %s.", h2Var.h, h2Var.f4331b);
                }
            } catch (Throwable th) {
                try {
                    gZIPInputStream.close();
                } catch (Throwable th2) {
                    com.google.android.play.core.internal.b1.a(th, th2);
                }
                throw th;
            }
        } catch (IOException e2) {
            c.b("IOException during patching %s.", e2.getMessage());
            throw new s0(String.format("Error patching slice %s of pack %s.", h2Var.h, h2Var.f4331b), e2, h2Var.a);
        }
    }
}
