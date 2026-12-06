package com.airbnb.lottie.u;

import android.util.Log;
import com.airbnb.lottie.j;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: LogcatLogger.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements j {
    private static final Set<String> a = new HashSet();

    @Override // com.airbnb.lottie.j
    public void a(String str, Throwable th) {
        if (com.airbnb.lottie.c.a) {
            Log.d("LOTTIE", str, th);
        }
    }

    @Override // com.airbnb.lottie.j
    public void b(String str) {
        e(str, null);
    }

    @Override // com.airbnb.lottie.j
    public void c(String str, Throwable th) {
        if (a.contains(str)) {
            return;
        }
        Log.w("LOTTIE", str, th);
        a.add(str);
    }

    @Override // com.airbnb.lottie.j
    public void d(String str) {
        c(str, null);
    }

    public void e(String str, Throwable th) {
        if (com.airbnb.lottie.c.a) {
            Log.d("LOTTIE", str, th);
        }
    }
}
