package com.airbnb.lottie;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: PerformanceTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class o {
    private boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<a> f2083b = new u.b.b();
    private final Map<String, com.airbnb.lottie.u.f> c = new HashMap();

    /* JADX INFO: compiled from: PerformanceTracker.java */
    public interface a {
        void a(float f);
    }

    public void a(String str, float f) {
        if (this.a) {
            com.airbnb.lottie.u.f fVar = this.c.get(str);
            if (fVar == null) {
                fVar = new com.airbnb.lottie.u.f();
                this.c.put(str, fVar);
            }
            fVar.a(f);
            if (str.equals("__container")) {
                Iterator<a> it = this.f2083b.iterator();
                while (it.hasNext()) {
                    it.next().a(f);
                }
            }
        }
    }

    void b(boolean z) {
        this.a = z;
    }
}
