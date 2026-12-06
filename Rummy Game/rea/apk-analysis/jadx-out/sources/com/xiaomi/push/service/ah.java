package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
final class ah extends com.xiaomi.push.ab.a {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ aq f701a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f702a;

    ah(String str, aq aqVar, int i) {
        this.f702a = str;
        this.f701a = aqVar;
        this.a = i;
    }

    @Override // com.xiaomi.push.ab.a
    public String a() {
        return this.f702a;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f701a.a(this.a);
    }
}
