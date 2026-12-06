package com.google.android.gms.common.api.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public interface y0 {
    void a(Bundle bundle);

    void b();

    void c(com.google.android.gms.common.b bVar, com.google.android.gms.common.api.a<?> aVar, boolean z);

    void d(int i);

    void e();

    <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T f(T t2);

    boolean g();

    <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T h(T t2);
}
