package com.facebook.react.modules.debug;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.UIManagerModule;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: FpsDebugFrameCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends com.facebook.react.modules.core.a.AbstractC0189a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.facebook.react.modules.core.a f3065b;
    private final ReactContext c;
    private final UIManagerModule d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.facebook.react.modules.debug.a f3066e;
    private boolean f = false;
    private long g = -1;
    private long h = -1;
    private int i = 0;
    private int j = 0;
    private int k = 0;
    private int l = 0;
    private boolean m = false;
    private TreeMap<Long, C0193b> n;

    /* JADX INFO: compiled from: FpsDebugFrameCallback.java */
    class a implements Runnable {
        final /* synthetic */ b a;

        a(b bVar) {
            this.a = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.f3065b = com.facebook.react.modules.core.a.d();
            b.this.f3065b.e(this.a);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.debug.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FpsDebugFrameCallback.java */
    public static class C0193b {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3068b;
        public final int c;
        public final double d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final double f3069e;
        public final int f;

        public C0193b(int i, int i2, int i3, int i4, double d, double d3, int i5) {
            this.a = i;
            this.f3068b = i2;
            this.c = i3;
            this.d = d;
            this.f3069e = d3;
            this.f = i5;
        }
    }

    public b(ReactContext reactContext) {
        this.c = reactContext;
        NativeModule nativeModule = reactContext.getNativeModule(UIManagerModule.class);
        com.facebook.infer.annotation.a.c(nativeModule);
        this.d = (UIManagerModule) nativeModule;
        this.f3066e = new com.facebook.react.modules.debug.a();
    }

    @Override // com.facebook.react.modules.core.a.AbstractC0189a
    public void a(long j) {
        if (this.f) {
            return;
        }
        if (this.g == -1) {
            this.g = j;
        }
        long j2 = this.h;
        this.h = j;
        if (this.f3066e.e(j2, j)) {
            this.l++;
        }
        this.i++;
        int iE = e();
        if ((iE - this.j) - 1 >= 4) {
            this.k++;
        }
        if (this.m) {
            com.facebook.infer.annotation.a.c(this.n);
            this.n.put(Long.valueOf(System.currentTimeMillis()), new C0193b(i(), j(), iE, this.k, f(), h(), k()));
        }
        this.j = iE;
        com.facebook.react.modules.core.a aVar = this.f3065b;
        if (aVar != null) {
            aVar.e(this);
        }
    }

    public int e() {
        return (int) ((((double) k()) / 16.9d) + 1.0d);
    }

    public double f() {
        if (this.h == this.g) {
            return 0.0d;
        }
        return (((double) i()) * 1.0E9d) / (this.h - this.g);
    }

    public C0193b g(long j) {
        com.facebook.infer.annotation.a.d(this.n, "FPS was not recorded at each frame!");
        Map.Entry<Long, C0193b> entryFloorEntry = this.n.floorEntry(Long.valueOf(j));
        if (entryFloorEntry == null) {
            return null;
        }
        return entryFloorEntry.getValue();
    }

    public double h() {
        if (this.h == this.g) {
            return 0.0d;
        }
        return (((double) j()) * 1.0E9d) / (this.h - this.g);
    }

    public int i() {
        return this.i - 1;
    }

    public int j() {
        return this.l - 1;
    }

    public int k() {
        return ((int) (this.h - this.g)) / 1000000;
    }

    public void l() {
        this.f = false;
        this.c.getCatalystInstance().addBridgeIdleDebugListener(this.f3066e);
        this.d.setViewHierarchyUpdateDebugListener(this.f3066e);
        UiThreadUtil.runOnUiThread(new a(this));
    }

    public void m() {
        this.n = new TreeMap<>();
        this.m = true;
        l();
    }

    public void n() {
        this.f = true;
        this.c.getCatalystInstance().removeBridgeIdleDebugListener(this.f3066e);
        this.d.setViewHierarchyUpdateDebugListener(null);
    }
}
