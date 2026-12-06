package com.google.android.play.core.tasks;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d<ResultT> {
    public abstract d<ResultT> a(a<ResultT> aVar);

    public abstract d<ResultT> b(Executor executor, b bVar);

    public abstract d<ResultT> c(Executor executor, c<? super ResultT> cVar);

    public abstract Exception d();

    public abstract ResultT e();

    public abstract boolean f();

    public abstract boolean g();
}
