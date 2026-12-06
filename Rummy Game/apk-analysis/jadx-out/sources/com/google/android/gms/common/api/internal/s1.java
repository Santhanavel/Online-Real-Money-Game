package com.google.android.gms.common.api.internal;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public interface s1 {
    void a();

    <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T b(T t2);

    boolean c();

    <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T d(T t2);

    void e();

    void f();

    void g();

    boolean h(q qVar);

    void i(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);
}
