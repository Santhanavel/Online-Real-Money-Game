package com.facebook.datasource;

import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DataSource.java */
/* JADX INFO: loaded from: classes.dex */
public interface b<T> {
    boolean a();

    Throwable b();

    float c();

    boolean close();

    boolean d();

    T e();

    void f(d<T> dVar, Executor executor);

    Map<String, Object> getExtras();

    boolean isFinished();
}
