package com.mixpanel.android.mpmetrics;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: SharedPreferencesLoader.java */
/* JADX INFO: loaded from: classes2.dex */
class k {
    private final Executor a = Executors.newSingleThreadExecutor();

    /* JADX INFO: compiled from: SharedPreferencesLoader.java */
    private static class a implements Callable<SharedPreferences> {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f5067b;
        private final b c;

        public a(Context context, String str, b bVar) {
            this.a = context;
            this.f5067b = str;
            this.c = bVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SharedPreferences call() {
            SharedPreferences sharedPreferences = this.a.getSharedPreferences(this.f5067b, 0);
            b bVar = this.c;
            if (bVar != null) {
                bVar.a(sharedPreferences);
            }
            return sharedPreferences;
        }
    }

    /* JADX INFO: compiled from: SharedPreferencesLoader.java */
    interface b {
        void a(SharedPreferences sharedPreferences);
    }

    public Future<SharedPreferences> a(Context context, String str, b bVar) {
        FutureTask futureTask = new FutureTask(new a(context, str, bVar));
        this.a.execute(futureTask);
        return futureTask;
    }
}
