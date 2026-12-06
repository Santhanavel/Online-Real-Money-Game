package com.xiaomi.push.service;

import android.annotation.TargetApi;
import android.app.Notification;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class bs extends com.xiaomi.push.ab.a {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Notification f761a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Context f762a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5522b;

    bs(int i, String str, Context context, String str2, Notification notification) {
        this.a = i;
        this.f763a = str;
        this.f762a = context;
        this.f5522b = str2;
        this.f761a = notification;
    }

    @Override // com.xiaomi.push.ab.a
    public String a() {
        return br.b(this.a, this.f763a);
    }

    @Override // java.lang.Runnable
    @TargetApi(19)
    public void run() {
        br.c(this.f762a, this.f5522b, this.a, this.f763a, this.f761a);
    }
}
