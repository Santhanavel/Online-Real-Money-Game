package com.google.android.play.core.tasks;

import com.google.android.play.core.internal.v;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static <ResultT> d<ResultT> a(ResultT resultt) {
        s sVar = new s();
        sVar.h(resultt);
        return sVar;
    }

    public static <ResultT> ResultT b(d<ResultT> dVar) throws ExecutionException, InterruptedException {
        v.d(dVar, "Task must not be null");
        if (dVar.f()) {
            return (ResultT) d(dVar);
        }
        t tVar = new t(null);
        e(dVar, tVar);
        tVar.a();
        return (ResultT) d(dVar);
    }

    public static <ResultT> d<ResultT> c(Exception exc) {
        s sVar = new s();
        sVar.j(exc);
        return sVar;
    }

    private static <ResultT> ResultT d(d<ResultT> dVar) throws ExecutionException {
        if (dVar.g()) {
            return dVar.e();
        }
        throw new ExecutionException(dVar.d());
    }

    private static void e(d<?> dVar, t tVar) {
        dVar.c(e.f4419b, tVar);
        dVar.b(e.f4419b, tVar);
    }
}
