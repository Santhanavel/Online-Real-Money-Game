package com.facebook.react.modules.debug;

import com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener;

/* JADX INFO: compiled from: DidJSUpdateUiDuringFrameDetector.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements NotThreadSafeBridgeIdleDebugListener, com.facebook.react.uimanager.d1.a {
    private final com.facebook.react.common.b a = com.facebook.react.common.b.b(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.react.common.b f3063b = com.facebook.react.common.b.b(20);
    private final com.facebook.react.common.b c = com.facebook.react.common.b.b(20);
    private final com.facebook.react.common.b d = com.facebook.react.common.b.b(20);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f3064e = true;

    private static void c(com.facebook.react.common.b bVar, long j) {
        int iG = bVar.g();
        int i = 0;
        for (int i2 = 0; i2 < iG; i2++) {
            if (bVar.d(i2) < j) {
                i++;
            }
        }
        if (i > 0) {
            for (int i3 = 0; i3 < iG - i; i3++) {
                bVar.f(i3, bVar.d(i3 + i));
            }
            bVar.c(i);
        }
    }

    private boolean d(long j, long j2) {
        long jF = f(this.a, j, j2);
        long jF2 = f(this.f3063b, j, j2);
        if (jF == -1 && jF2 == -1) {
            return this.f3064e;
        }
        return jF > jF2;
    }

    private static long f(com.facebook.react.common.b bVar, long j, long j2) {
        long j3 = -1;
        for (int i = 0; i < bVar.g(); i++) {
            long jD = bVar.d(i);
            if (jD < j || jD >= j2) {
                if (jD >= j2) {
                    break;
                }
            } else {
                j3 = jD;
            }
        }
        return j3;
    }

    private static boolean g(com.facebook.react.common.b bVar, long j, long j2) {
        for (int i = 0; i < bVar.g(); i++) {
            long jD = bVar.d(i);
            if (jD >= j && jD < j2) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.uimanager.d1.a
    public synchronized void a() {
        this.c.a(System.nanoTime());
    }

    @Override // com.facebook.react.uimanager.d1.a
    public synchronized void b() {
        this.d.a(System.nanoTime());
    }

    public synchronized boolean e(long j, long j2) {
        boolean z;
        boolean zG = g(this.d, j, j2);
        boolean zD = d(j, j2);
        z = true;
        if (!zG && (!zD || g(this.c, j, j2))) {
            z = false;
        }
        c(this.a, j2);
        c(this.f3063b, j2);
        c(this.c, j2);
        c(this.d, j2);
        this.f3064e = zD;
        return z;
    }

    @Override // com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener
    public synchronized void onBridgeDestroyed() {
    }

    @Override // com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener
    public synchronized void onTransitionToBridgeBusy() {
        this.f3063b.a(System.nanoTime());
    }

    @Override // com.facebook.react.bridge.NotThreadSafeBridgeIdleDebugListener
    public synchronized void onTransitionToBridgeIdle() {
        this.a.a(System.nanoTime());
    }
}
