package com.xiaomi.push;

import android.util.Log;
import android.util.Pair;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
class bf implements Runnable {
    final /* synthetic */ be a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f133a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Throwable f134a;

    bf(be beVar, String str, Throwable th) {
        this.a = beVar;
        this.f133a = str;
        this.f134a = th;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        be.f130a.add(new Pair(String.format("%1$s %2$s %3$s ", be.f129a.format(new Date()), this.a.f5363b, this.f133a), this.f134a));
        if (be.f130a.size() > 20000) {
            int size = (be.f130a.size() - 20000) + 50;
            for (int i = 0; i < size; i++) {
                try {
                    if (be.f130a.size() > 0) {
                        be.f130a.remove(0);
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            be.f130a.add(new Pair(String.format("%1$s %2$s %3$s ", be.f129a.format(new Date()), this.a.f5363b, "flush " + size + " lines logs."), null));
        }
        try {
            if (v.d()) {
                this.a.m133a();
            } else {
                Log.w(this.a.f5363b, "SDCard is unavailable.");
            }
        } catch (Exception e2) {
            Log.e(this.a.f5363b, "", e2);
        }
    }
}
