package com.google.firebase.perf.network;

import androidx.annotation.Keep;
import com.google.firebase.perf.h.k;
import java.io.IOException;
import okhttp3.a0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.g0;
import okhttp3.x;

/* JADX INFO: loaded from: classes2.dex */
public class FirebasePerfOkHttpClient {
    private FirebasePerfOkHttpClient() {
    }

    static void a(f0 f0Var, com.google.firebase.perf.metrics.d dVar, long j, long j2) throws IOException {
        d0 d0VarJ = f0Var.J();
        if (d0VarJ == null) {
            return;
        }
        dVar.t(d0VarJ.l().s().toString());
        dVar.j(d0VarJ.h());
        if (d0VarJ.a() != null) {
            long jA = d0VarJ.a().a();
            if (jA != -1) {
                dVar.m(jA);
            }
        }
        g0 g0VarA = f0Var.a();
        if (g0VarA != null) {
            long jF = g0VarA.f();
            if (jF != -1) {
                dVar.p(jF);
            }
            a0 a0VarG = g0VarA.g();
            if (a0VarG != null) {
                dVar.o(a0VarG.toString());
            }
        }
        dVar.k(f0Var.g());
        dVar.n(j);
        dVar.r(j2);
        dVar.b();
    }

    @Keep
    public static void enqueue(okhttp3.f fVar, okhttp3.g gVar) {
        com.google.firebase.perf.util.f fVar2 = new com.google.firebase.perf.util.f();
        fVar.L(new g(gVar, k.e(), fVar2, fVar2.d()));
    }

    @Keep
    public static f0 execute(okhttp3.f fVar) throws IOException {
        com.google.firebase.perf.metrics.d dVarC = com.google.firebase.perf.metrics.d.c(k.e());
        com.google.firebase.perf.util.f fVar2 = new com.google.firebase.perf.util.f();
        long jD = fVar2.d();
        try {
            f0 f0VarG = fVar.G();
            a(f0VarG, dVarC, jD, fVar2.b());
            return f0VarG;
        } catch (IOException e2) {
            d0 d0VarH = fVar.H();
            if (d0VarH != null) {
                x xVarL = d0VarH.l();
                if (xVarL != null) {
                    dVarC.t(xVarL.s().toString());
                }
                if (d0VarH.h() != null) {
                    dVarC.j(d0VarH.h());
                }
            }
            dVarC.n(jD);
            dVarC.r(fVar2.b());
            h.d(dVarC);
            throw e2;
        }
    }
}
