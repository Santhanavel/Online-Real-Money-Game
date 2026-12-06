package com.facebook.react.uimanager;

import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.systrace.Systrace;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: UIViewOperationQueue.java */
/* JADX INFO: loaded from: classes2.dex */
public class r0 {
    private static final String A = "r0";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.react.uimanager.l f3168b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final j f3169e;
    private final ReactApplicationContext f;
    private com.facebook.react.uimanager.d1.a k;
    private long o;
    private long p;
    private long q;
    private long r;
    private long s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f3170t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f3171u;
    private long v;
    private long w;
    private long x;
    private long y;
    private long z;
    private final int[] a = new int[4];
    private final Object c = new Object();
    private final Object d = new Object();
    private ArrayList<h> g = new ArrayList<>();
    private ArrayList<u> h = new ArrayList<>();
    private ArrayList<Runnable> i = new ArrayList<>();
    private ArrayDeque<u> j = new ArrayDeque<>();
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    class a implements Runnable {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f3172b;
        final /* synthetic */ ArrayDeque c;
        final /* synthetic */ ArrayList d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f3173e;
        final /* synthetic */ long f;
        final /* synthetic */ long g;
        final /* synthetic */ long h;

        a(int i, ArrayList arrayList, ArrayDeque arrayDeque, ArrayList arrayList2, long j, long j2, long j3, long j4) {
            this.a = i;
            this.f3172b = arrayList;
            this.c = arrayDeque;
            this.d = arrayList2;
            this.f3173e = j;
            this.f = j2;
            this.g = j3;
            this.h = j4;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "DispatchUI");
            bVarA.a("BatchId", this.a);
            bVarA.c();
            try {
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (this.f3172b != null) {
                        for (h hVar : this.f3172b) {
                            try {
                                hVar.c();
                            } catch (RetryableMountingLayerException e2) {
                                if (hVar.a() == 0) {
                                    hVar.b();
                                    r0.this.g.add(hVar);
                                } else {
                                    ReactSoftException.logSoftException(r0.A, new ReactNoCrashSoftException(e2));
                                }
                            } catch (Throwable th) {
                                ReactSoftException.logSoftException(r0.A, th);
                            }
                        }
                    }
                    if (this.c != null) {
                        Iterator it = this.c.iterator();
                        while (it.hasNext()) {
                            ((u) it.next()).G();
                        }
                    }
                    if (this.d != null) {
                        Iterator it2 = this.d.iterator();
                        while (it2.hasNext()) {
                            ((u) it2.next()).G();
                        }
                    }
                    if (r0.this.n && r0.this.p == 0) {
                        r0.this.p = this.f3173e;
                        r0.this.q = SystemClock.uptimeMillis();
                        r0.this.r = this.f;
                        r0.this.s = this.g;
                        r0.this.f3170t = jUptimeMillis;
                        r0.this.f3171u = r0.this.q;
                        r0.this.x = this.h;
                        Systrace.b(0L, "delayBeforeDispatchViewUpdates", 0, r0.this.p * 1000000);
                        Systrace.f(0L, "delayBeforeDispatchViewUpdates", 0, r0.this.s * 1000000);
                        Systrace.b(0L, "delayBeforeBatchRunStart", 0, r0.this.s * 1000000);
                        Systrace.f(0L, "delayBeforeBatchRunStart", 0, r0.this.f3170t * 1000000);
                    }
                    r0.this.f3168b.f();
                    if (r0.this.k != null) {
                        r0.this.k.b();
                    }
                    Systrace.g(0L);
                } catch (Exception e3) {
                    r0.this.m = true;
                    throw e3;
                }
            } catch (Throwable th2) {
                Systrace.g(0L);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    class b extends GuardedRunnable {
        b(ReactContext reactContext) {
            super(reactContext);
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            r0.this.U();
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class c extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3174b;
        private final boolean c;
        private final boolean d;

        public c(int i, int i2, boolean z, boolean z2) {
            super(r0.this, i);
            this.f3174b = i2;
            this.d = z;
            this.c = z2;
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            if (this.d) {
                r0.this.f3168b.e();
            } else {
                r0.this.f3168b.z(this.a, this.f3174b, this.c);
            }
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class d implements u {
        private final ReadableMap a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f3176b;

        /* synthetic */ d(r0 r0Var, ReadableMap readableMap, Callback callback, a aVar) {
            this(readableMap, callback);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.h(this.a, this.f3176b);
        }

        private d(ReadableMap readableMap, Callback callback) {
            this.a = readableMap;
            this.f3176b = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class e extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g0 f3177b;
        private final String c;
        private final com.facebook.react.uimanager.y d;

        public e(g0 g0Var, int i, String str, com.facebook.react.uimanager.y yVar) {
            super(r0.this, i);
            this.f3177b = g0Var;
            this.c = str;
            this.d = yVar;
            Systrace.j(0L, "createView", this.a);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            Systrace.d(0L, "createView", this.a);
            r0.this.f3168b.j(this.f3177b, this.a, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class f implements u {
        private f() {
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.k();
        }

        /* synthetic */ f(r0 r0Var, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    @Deprecated
    private final class g extends y implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3179b;
        private final ReadableArray c;
        private int d;

        public g(int i, int i2, ReadableArray readableArray) {
            super(r0.this, i);
            this.d = 0;
            this.f3179b = i2;
            this.c = readableArray;
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            try {
                r0.this.f3168b.l(this.a, this.f3179b, this.c);
            } catch (Throwable th) {
                ReactSoftException.logSoftException(r0.A, new RuntimeException("Error dispatching View Command", th));
            }
        }

        @Override // com.facebook.react.uimanager.r0.h
        public int a() {
            return this.d;
        }

        @Override // com.facebook.react.uimanager.r0.h
        public void b() {
            this.d++;
        }

        @Override // com.facebook.react.uimanager.r0.h
        public void c() {
            r0.this.f3168b.l(this.a, this.f3179b, this.c);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private interface h {
        int a();

        void b();

        void c();
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class i extends y implements h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3181b;
        private final ReadableArray c;
        private int d;

        public i(int i, String str, ReadableArray readableArray) {
            super(r0.this, i);
            this.d = 0;
            this.f3181b = str;
            this.c = readableArray;
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            try {
                r0.this.f3168b.m(this.a, this.f3181b, this.c);
            } catch (Throwable th) {
                ReactSoftException.logSoftException(r0.A, new RuntimeException("Error dispatching View Command", th));
            }
        }

        @Override // com.facebook.react.uimanager.r0.h
        public int a() {
            return this.d;
        }

        @Override // com.facebook.react.uimanager.r0.h
        public void b() {
            this.d++;
        }

        @Override // com.facebook.react.uimanager.r0.h
        public void c() {
            r0.this.f3168b.m(this.a, this.f3181b, this.c);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class j extends com.facebook.react.uimanager.f {
        private final int c;

        /* synthetic */ j(r0 r0Var, ReactContext reactContext, int i, a aVar) {
            this(reactContext, i);
        }

        private void d(long j) throws Exception {
            u uVar;
            while (16 - ((System.nanoTime() - j) / 1000000) >= this.c) {
                synchronized (r0.this.d) {
                    if (r0.this.j.isEmpty()) {
                        return;
                    } else {
                        uVar = (u) r0.this.j.pollFirst();
                    }
                }
                try {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    uVar.G();
                    r0.this.o += SystemClock.uptimeMillis() - jUptimeMillis;
                } catch (Exception e2) {
                    r0.this.m = true;
                    throw e2;
                }
            }
        }

        @Override // com.facebook.react.uimanager.f
        public void c(long j) {
            if (r0.this.m) {
                p1.b.d.d.a.F("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
                return;
            }
            Systrace.c(0L, "dispatchNonBatchedUIOperations");
            try {
                d(j);
                Systrace.g(0L);
                r0.this.U();
                ReactChoreographer.i().m(ReactChoreographer.CallbackType.DISPATCH_UI, this);
            } catch (Throwable th) {
                Systrace.g(0L);
                throw th;
            }
        }

        private j(ReactContext reactContext, int i) {
            super(reactContext);
            this.c = i;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class k implements u {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f3183b;
        private final float c;
        private final Callback d;

        /* synthetic */ k(r0 r0Var, int i, float f, float f3, Callback callback, a aVar) {
            this(i, f, f3, callback);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            try {
                r0.this.f3168b.t(this.a, r0.this.a);
                float f = r0.this.a[0];
                float f3 = r0.this.a[1];
                int iO = r0.this.f3168b.o(this.a, this.f3183b, this.c);
                try {
                    r0.this.f3168b.t(iO, r0.this.a);
                    this.d.invoke(Integer.valueOf(iO), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[0] - f)), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[1] - f3)), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[2])), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[3])));
                } catch (IllegalViewOperationException unused) {
                    this.d.invoke(new Object[0]);
                }
            } catch (IllegalViewOperationException unused2) {
                this.d.invoke(new Object[0]);
            }
        }

        private k(int i, float f, float f3, Callback callback) {
            this.a = i;
            this.f3183b = f;
            this.c = f3;
            this.d = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class l implements u {
        private final com.facebook.react.uimanager.w a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k0.b f3185b;

        /* synthetic */ l(r0 r0Var, com.facebook.react.uimanager.w wVar, k0.b bVar, a aVar) {
            this(r0Var, wVar, bVar);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            this.f3185b.a(this.a);
        }

        private l(r0 r0Var, com.facebook.react.uimanager.w wVar, k0.b bVar) {
            this.a = wVar;
            this.f3185b = bVar;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class m extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int[] f3186b;
        private final s0[] c;
        private final int[] d;

        public m(int i, int[] iArr, s0[] s0VarArr, int[] iArr2) {
            super(r0.this, i);
            this.f3186b = iArr;
            this.c = s0VarArr;
            this.d = iArr2;
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.r(this.a, this.f3186b, this.c, this.d);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class n implements u {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f3188b;

        /* synthetic */ n(r0 r0Var, int i, Callback callback, a aVar) {
            this(i, callback);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            try {
                r0.this.f3168b.u(this.a, r0.this.a);
                this.f3188b.invoke(Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[0])), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[1])), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[2])), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[3])));
            } catch (NoSuchNativeViewException unused) {
                this.f3188b.invoke(new Object[0]);
            }
        }

        private n(int i, Callback callback) {
            this.a = i;
            this.f3188b = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class o implements u {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callback f3189b;

        /* synthetic */ o(r0 r0Var, int i, Callback callback, a aVar) {
            this(i, callback);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            try {
                r0.this.f3168b.t(this.a, r0.this.a);
                this.f3189b.invoke(0, 0, Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[2])), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[3])), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[0])), Float.valueOf(com.facebook.react.uimanager.o.a(r0.this.a[1])));
            } catch (NoSuchNativeViewException unused) {
                this.f3189b.invoke(new Object[0]);
            }
        }

        private o(int i, Callback callback) {
            this.a = i;
            this.f3189b = callback;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class p extends y {
        public p(int i) {
            super(r0.this, i);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.v(this.a);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class q extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3191b;

        /* synthetic */ q(r0 r0Var, int i, int i2, a aVar) {
            this(i, i2);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.y(this.a, this.f3191b);
        }

        private q(int i, int i2) {
            super(r0.this, i);
            this.f3191b = i2;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class r implements u {
        private final boolean a;

        /* synthetic */ r(r0 r0Var, boolean z, a aVar) {
            this(z);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.A(this.a);
        }

        private r(boolean z) {
            this.a = z;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class s extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReadableArray f3193b;
        private final Callback c;
        private final Callback d;

        public s(int i, ReadableArray readableArray, Callback callback, Callback callback2) {
            super(r0.this, i);
            this.f3193b = readableArray;
            this.c = callback;
            this.d = callback2;
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.B(this.a, this.f3193b, this.d, this.c);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private class t implements u {
        private final j0 a;

        public t(j0 j0Var) {
            this.a = j0Var;
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            this.a.a(r0.this.f3168b);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    public interface u {
        void G();
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class v extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f3196b;
        private final int c;
        private final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f3197e;
        private final int f;

        public v(int i, int i2, int i3, int i4, int i5, int i6) {
            super(r0.this, i2);
            this.f3196b = i;
            this.c = i3;
            this.d = i4;
            this.f3197e = i5;
            this.f = i6;
            Systrace.j(0L, "updateLayout", this.a);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            Systrace.d(0L, "updateLayout", this.a);
            r0.this.f3168b.C(this.f3196b, this.a, this.c, this.d, this.f3197e, this.f);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class w extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.facebook.react.uimanager.y f3198b;

        /* synthetic */ w(r0 r0Var, int i, com.facebook.react.uimanager.y yVar, a aVar) {
            this(i, yVar);
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.E(this.a, this.f3198b);
        }

        private w(int i, com.facebook.react.uimanager.y yVar) {
            super(r0.this, i);
            this.f3198b = yVar;
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private final class x extends y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f3199b;

        public x(int i, Object obj) {
            super(r0.this, i);
            this.f3199b = obj;
        }

        @Override // com.facebook.react.uimanager.r0.u
        public void G() {
            r0.this.f3168b.F(this.a, this.f3199b);
        }
    }

    /* JADX INFO: compiled from: UIViewOperationQueue.java */
    private abstract class y implements u {
        public int a;

        public y(r0 r0Var, int i) {
            this.a = i;
        }
    }

    public r0(ReactApplicationContext reactApplicationContext, com.facebook.react.uimanager.l lVar, int i2) {
        this.f3168b = lVar;
        this.f3169e = new j(this, reactApplicationContext, i2 == -1 ? 8 : i2, null);
        this.f = reactApplicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        if (this.m) {
            p1.b.d.d.a.F("ReactNative", "Not flushing pending UI operations because of previously thrown Exception");
            return;
        }
        synchronized (this.c) {
            if (this.i.isEmpty()) {
                return;
            }
            ArrayList<Runnable> arrayList = this.i;
            this.i = new ArrayList<>();
            long jUptimeMillis = SystemClock.uptimeMillis();
            Iterator<Runnable> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            if (this.n) {
                this.v = SystemClock.uptimeMillis() - jUptimeMillis;
                this.w = this.o;
                this.n = false;
                Systrace.b(0L, "batchedExecutionTime", 0, 1000000 * jUptimeMillis);
                Systrace.e(0L, "batchedExecutionTime", 0);
            }
            this.o = 0L;
        }
    }

    public void A() {
        this.h.add(new c(0, 0, true, false));
    }

    public void B(ReadableMap readableMap, Callback callback) {
        this.h.add(new d(this, readableMap, callback, null));
    }

    public void C(g0 g0Var, int i2, String str, com.facebook.react.uimanager.y yVar) {
        synchronized (this.d) {
            this.y++;
            this.j.addLast(new e(g0Var, i2, str, yVar));
        }
    }

    public void D() {
        this.h.add(new f(this, null));
    }

    @Deprecated
    public void E(int i2, int i3, ReadableArray readableArray) {
        this.g.add(new g(i2, i3, readableArray));
    }

    public void F(int i2, String str, ReadableArray readableArray) {
        this.g.add(new i(i2, str, readableArray));
    }

    public void G(int i2, float f3, float f4, Callback callback) {
        this.h.add(new k(this, i2, f3, f4, callback, null));
    }

    public void H(com.facebook.react.uimanager.w wVar, k0.b bVar) {
        this.h.add(new l(this, wVar, bVar, null));
    }

    public void I(int i2, int[] iArr, s0[] s0VarArr, int[] iArr2) {
        this.h.add(new m(i2, iArr, s0VarArr, iArr2));
    }

    public void J(int i2, Callback callback) {
        this.h.add(new o(this, i2, callback, null));
    }

    public void K(int i2, Callback callback) {
        this.h.add(new n(this, i2, callback, null));
    }

    public void L(int i2) {
        this.h.add(new p(i2));
    }

    public void M(int i2, int i3) {
        this.h.add(new q(this, i2, i3, null));
    }

    public void N(int i2, int i3, boolean z) {
        this.h.add(new c(i2, i3, false, z));
    }

    public void O(boolean z) {
        this.h.add(new r(this, z, null));
    }

    public void P(int i2, ReadableArray readableArray, Callback callback, Callback callback2) {
        this.h.add(new s(i2, readableArray, callback, callback2));
    }

    public void Q(j0 j0Var) {
        this.h.add(new t(j0Var));
    }

    public void R(int i2, Object obj) {
        this.h.add(new x(i2, obj));
    }

    public void S(int i2, int i3, int i4, int i5, int i6, int i7) {
        this.h.add(new v(i2, i3, i4, i5, i6, i7));
    }

    public void T(int i2, String str, com.facebook.react.uimanager.y yVar) {
        this.z++;
        this.h.add(new w(this, i2, yVar, null));
    }

    com.facebook.react.uimanager.l V() {
        return this.f3168b;
    }

    public Map<String, Long> W() {
        HashMap map = new HashMap();
        map.put("CommitStartTime", Long.valueOf(this.p));
        map.put("CommitEndTime", Long.valueOf(this.q));
        map.put("LayoutTime", Long.valueOf(this.r));
        map.put("DispatchViewUpdatesTime", Long.valueOf(this.s));
        map.put("RunStartTime", Long.valueOf(this.f3170t));
        map.put("RunEndTime", Long.valueOf(this.f3171u));
        map.put("BatchedExecutionTime", Long.valueOf(this.v));
        map.put("NonBatchedExecutionTime", Long.valueOf(this.w));
        map.put("NativeModulesThreadCpuTime", Long.valueOf(this.x));
        map.put("CreateViewCount", Long.valueOf(this.y));
        map.put("UpdatePropsCount", Long.valueOf(this.z));
        return map;
    }

    public boolean X() {
        return this.h.isEmpty() && this.g.isEmpty();
    }

    void Y() {
        this.l = false;
        ReactChoreographer.i().o(ReactChoreographer.CallbackType.DISPATCH_UI, this.f3169e);
        U();
    }

    public void Z(j0 j0Var) {
        this.h.add(0, new t(j0Var));
    }

    public void a0() {
        this.n = true;
        this.p = 0L;
        this.y = 0L;
        this.z = 0L;
    }

    void b0() {
        this.l = true;
        ReactChoreographer.i().m(ReactChoreographer.CallbackType.DISPATCH_UI, this.f3169e);
    }

    public void c0(com.facebook.react.uimanager.d1.a aVar) {
        this.k = aVar;
    }

    public void y(int i2, View view) {
        this.f3168b.b(i2, view);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00b3 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void z(int r20, long r21, long r23) throws java.lang.Throwable {
        /*
            r19 = this;
            r15 = r19
            r0 = r20
            java.lang.String r1 = "UIViewOperationQueue.dispatchViewUpdates"
            r13 = 0
            com.facebook.systrace.a$b r1 = com.facebook.systrace.a.a(r13, r1)
            java.lang.String r2 = "batchId"
            r1.a(r2, r0)
            r1.c()
            long r11 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> Lb5
            long r16 = android.os.SystemClock.currentThreadTimeMillis()     // Catch: java.lang.Throwable -> Lb5
            java.util.ArrayList<com.facebook.react.uimanager.r0$h> r1 = r15.g     // Catch: java.lang.Throwable -> Lb5
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lb5
            r2 = 0
            if (r1 != 0) goto L30
            java.util.ArrayList<com.facebook.react.uimanager.r0$h> r1 = r15.g     // Catch: java.lang.Throwable -> Lb5
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb5
            r3.<init>()     // Catch: java.lang.Throwable -> Lb5
            r15.g = r3     // Catch: java.lang.Throwable -> Lb5
            r4 = r1
            goto L31
        L30:
            r4 = r2
        L31:
            java.util.ArrayList<com.facebook.react.uimanager.r0$u> r1 = r15.h     // Catch: java.lang.Throwable -> Lb5
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lb5
            if (r1 != 0) goto L44
            java.util.ArrayList<com.facebook.react.uimanager.r0$u> r1 = r15.h     // Catch: java.lang.Throwable -> Lb5
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lb5
            r3.<init>()     // Catch: java.lang.Throwable -> Lb5
            r15.h = r3     // Catch: java.lang.Throwable -> Lb5
            r6 = r1
            goto L45
        L44:
            r6 = r2
        L45:
            java.lang.Object r1 = r15.d     // Catch: java.lang.Throwable -> Lb5
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lb5
            java.util.ArrayDeque<com.facebook.react.uimanager.r0$u> r3 = r15.j     // Catch: java.lang.Throwable -> Lad
            boolean r3 = r3.isEmpty()     // Catch: java.lang.Throwable -> Lad
            if (r3 != 0) goto L59
            java.util.ArrayDeque<com.facebook.react.uimanager.r0$u> r2 = r15.j     // Catch: java.lang.Throwable -> Lad
            java.util.ArrayDeque r3 = new java.util.ArrayDeque     // Catch: java.lang.Throwable -> Lad
            r3.<init>()     // Catch: java.lang.Throwable -> Lad
            r15.j = r3     // Catch: java.lang.Throwable -> Lad
        L59:
            r5 = r2
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lad
            com.facebook.react.uimanager.d1.a r1 = r15.k     // Catch: java.lang.Throwable -> Lb5
            if (r1 == 0) goto L64
            com.facebook.react.uimanager.d1.a r1 = r15.k     // Catch: java.lang.Throwable -> Lb5
            r1.a()     // Catch: java.lang.Throwable -> Lb5
        L64:
            com.facebook.react.uimanager.r0$a r9 = new com.facebook.react.uimanager.r0$a     // Catch: java.lang.Throwable -> Lb5
            r1 = r9
            r2 = r19
            r3 = r20
            r7 = r21
            r18 = r9
            r9 = r23
            r13 = r16
            r1.<init>(r3, r4, r5, r6, r7, r9, r11, r13)     // Catch: java.lang.Throwable -> La9
            java.lang.String r1 = "acquiring mDispatchRunnablesLock"
            r2 = 0
            com.facebook.systrace.a$b r1 = com.facebook.systrace.a.a(r2, r1)     // Catch: java.lang.Throwable -> Lb1
            java.lang.String r4 = "batchId"
            r1.a(r4, r0)     // Catch: java.lang.Throwable -> Lb1
            r1.c()     // Catch: java.lang.Throwable -> Lb1
            java.lang.Object r1 = r15.c     // Catch: java.lang.Throwable -> Lb1
            monitor-enter(r1)     // Catch: java.lang.Throwable -> Lb1
            com.facebook.systrace.Systrace.g(r2)     // Catch: java.lang.Throwable -> La6
            java.util.ArrayList<java.lang.Runnable> r0 = r15.i     // Catch: java.lang.Throwable -> La6
            r4 = r18
            r0.add(r4)     // Catch: java.lang.Throwable -> La6
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La6
            boolean r0 = r15.l     // Catch: java.lang.Throwable -> Lb1
            if (r0 != 0) goto La2
            com.facebook.react.uimanager.r0$b r0 = new com.facebook.react.uimanager.r0$b     // Catch: java.lang.Throwable -> Lb1
            com.facebook.react.bridge.ReactApplicationContext r1 = r15.f     // Catch: java.lang.Throwable -> Lb1
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lb1
            com.facebook.react.bridge.UiThreadUtil.runOnUiThread(r0)     // Catch: java.lang.Throwable -> Lb1
        La2:
            com.facebook.systrace.Systrace.g(r2)
            return
        La6:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> La6
            throw r0     // Catch: java.lang.Throwable -> Lb1
        La9:
            r0 = move-exception
            r2 = 0
            goto Lb7
        Lad:
            r0 = move-exception
            r2 = r13
        Laf:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> Lb3
            throw r0     // Catch: java.lang.Throwable -> Lb1
        Lb1:
            r0 = move-exception
            goto Lb7
        Lb3:
            r0 = move-exception
            goto Laf
        Lb5:
            r0 = move-exception
            r2 = r13
        Lb7:
            com.facebook.systrace.Systrace.g(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.r0.z(int, long, long):void");
    }
}
