package com.google.firebase.perf.g;

import android.util.Log;

/* JADX INFO: compiled from: LogWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
class c {
    private static c a;

    private c() {
    }

    public static synchronized c c() {
        if (a == null) {
            a = new c();
        }
        return a;
    }

    void a(String str) {
        Log.d("FirebasePerformance", str);
    }

    void b(String str) {
        Log.e("FirebasePerformance", str);
    }

    void d(String str) {
        Log.i("FirebasePerformance", str);
    }

    void e(String str) {
        Log.w("FirebasePerformance", str);
    }
}
