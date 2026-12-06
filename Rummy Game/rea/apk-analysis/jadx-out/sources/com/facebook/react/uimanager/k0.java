package com.facebook.react.uimanager;

import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import com.facebook.systrace.Systrace;
import com.facebook.yoga.YogaDirection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: UIImplementation.java */
/* JADX INFO: loaded from: classes2.dex */
public class k0 {
    protected Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.facebook.react.uimanager.events.d f3147b;
    protected final ReactApplicationContext c;
    protected final d0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final w0 f3148e;
    private final r0 f;
    private final m g;
    private final int[] h;
    private long i;
    protected b j;
    private volatile boolean k;

    /* JADX INFO: compiled from: UIImplementation.java */
    class a implements Runnable {
        final /* synthetic */ w a;

        a(w wVar) {
            this.a = wVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            k0.this.d.b(this.a);
        }
    }

    /* JADX INFO: compiled from: UIImplementation.java */
    public interface b {
        void a(w wVar);
    }

    k0(ReactApplicationContext reactApplicationContext, w0 w0Var, com.facebook.react.uimanager.events.d dVar, int i) {
        this(reactApplicationContext, w0Var, new r0(reactApplicationContext, new l(w0Var), i), dVar);
    }

    private void A(int i, int[] iArr) {
        w wVarC = this.d.c(i);
        if (wVarC == null) {
            throw new IllegalViewOperationException("No native view for tag " + i + " exists!");
        }
        w parent = wVarC.getParent();
        if (parent != null) {
            B(wVarC, parent, iArr);
            return;
        }
        throw new IllegalViewOperationException("View with tag " + i + " doesn't have a parent!");
    }

    private void B(w wVar, w wVar2, int[] iArr) {
        int iRound;
        int iRound2;
        if (wVar == wVar2 || wVar.isVirtual()) {
            iRound = 0;
            iRound2 = 0;
        } else {
            iRound = Math.round(wVar.getLayoutX());
            iRound2 = Math.round(wVar.getLayoutY());
            for (w parent = wVar.getParent(); parent != wVar2; parent = parent.getParent()) {
                com.facebook.infer.annotation.a.c(parent);
                c(parent);
                iRound += Math.round(parent.getLayoutX());
                iRound2 += Math.round(parent.getLayoutY());
            }
            c(wVar2);
        }
        iArr[0] = iRound;
        iArr[1] = iRound2;
        iArr[2] = wVar.getScreenWidth();
        iArr[3] = wVar.getScreenHeight();
    }

    private void C(w wVar) {
        if (wVar.hasUpdates()) {
            for (int i = 0; i < wVar.getChildCount(); i++) {
                C(wVar.getChildAt(i));
            }
            wVar.onBeforeLayout(this.g);
        }
    }

    private void N(w wVar) {
        m.j(wVar);
        this.d.g(wVar.getReactTag());
        for (int childCount = wVar.getChildCount() - 1; childCount >= 0; childCount--) {
            N(wVar.getChildAt(childCount));
        }
        wVar.removeAndDisposeAllChildren();
    }

    private void c(w wVar) {
        NativeModule nativeModuleA = this.f3148e.a(wVar.getViewClass());
        com.facebook.infer.annotation.a.c(nativeModuleA);
        NativeModule nativeModule = (ViewManager) nativeModuleA;
        if (!(nativeModule instanceof g)) {
            throw new IllegalViewOperationException("Trying to use view " + wVar.getViewClass() + " as a parent, but its Manager doesn't extends ViewGroupManager");
        }
        g gVar = (g) nativeModule;
        if (gVar == null || !gVar.needsCustomLayoutForChildren()) {
            return;
        }
        throw new IllegalViewOperationException("Trying to measure a view using measureLayout/measureLayoutRelativeToParent relative to an ancestor that requires custom layout for it's children (" + wVar.getViewClass() + "). Use measure instead.");
    }

    private void d(int i, String str) {
        if (this.d.c(i) != null) {
            return;
        }
        throw new IllegalViewOperationException("Unable to execute operation " + str + " on view with tag: " + i + ", since the view does not exists");
    }

    private void o() {
        if (this.f.X()) {
            n(-1);
        }
    }

    private void y(int i, int i2, int[] iArr) {
        w wVarC = this.d.c(i);
        w wVarC2 = this.d.c(i2);
        if (wVarC == null || wVarC2 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("Tag ");
            if (wVarC != null) {
                i = i2;
            }
            sb.append(i);
            sb.append(" does not exist");
            throw new IllegalViewOperationException(sb.toString());
        }
        if (wVarC != wVarC2) {
            for (w parent = wVarC.getParent(); parent != wVarC2; parent = parent.getParent()) {
                if (parent == null) {
                    throw new IllegalViewOperationException("Tag " + i2 + " is not an ancestor of tag " + i);
                }
            }
        }
        B(wVarC, wVarC2, iArr);
    }

    public void D() {
        this.k = false;
    }

    public void E() {
    }

    public void F() {
        this.f.Y();
    }

    public void G() {
        this.f.b0();
    }

    public void H(j0 j0Var) {
        this.f.Z(j0Var);
    }

    public void I() {
        this.f.a0();
    }

    public <T extends View> void J(T t2, int i, g0 g0Var) {
        synchronized (this.a) {
            w wVarH = h();
            wVarH.setReactTag(i);
            wVarH.setThemedContext(g0Var);
            g0Var.runOnNativeModulesQueueThread(new a(wVarH));
            this.f.y(i, t2);
        }
    }

    public void K(int i) {
        synchronized (this.a) {
            this.d.h(i);
        }
    }

    public void L(int i) {
        K(i);
        this.f.L(i);
    }

    protected final void M(w wVar) {
        N(wVar);
        wVar.dispose();
    }

    public void O(int i) {
        w wVarC = this.d.c(i);
        if (wVarC == null) {
            throw new IllegalViewOperationException("Trying to remove subviews of an unknown view tag: " + i);
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (int i2 = 0; i2 < wVarC.getChildCount(); i2++) {
            writableArrayCreateArray.pushInt(i2);
        }
        u(i, null, null, null, null, writableArrayCreateArray);
    }

    public void P(int i, int i2) {
        if (this.d.f(i) || this.d.f(i2)) {
            throw new IllegalViewOperationException("Trying to add or replace a root tag!");
        }
        w wVarC = this.d.c(i);
        if (wVarC == null) {
            throw new IllegalViewOperationException("Trying to replace unknown view tag: " + i);
        }
        w parent = wVarC.getParent();
        if (parent == null) {
            throw new IllegalViewOperationException("Node is not attached to a parent: " + i);
        }
        int iIndexOf = parent.indexOf(wVarC);
        if (iIndexOf < 0) {
            throw new IllegalStateException("Didn't find child tag in parent");
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        writableArrayCreateArray.pushInt(i2);
        WritableArray writableArrayCreateArray2 = Arguments.createArray();
        writableArrayCreateArray2.pushInt(iIndexOf);
        WritableArray writableArrayCreateArray3 = Arguments.createArray();
        writableArrayCreateArray3.pushInt(iIndexOf);
        u(parent.getReactTag(), null, null, writableArrayCreateArray, writableArrayCreateArray2, writableArrayCreateArray3);
    }

    public int Q(int i) {
        if (this.d.f(i)) {
            return i;
        }
        w wVarR = R(i);
        if (wVarR != null) {
            return wVarR.getRootTag();
        }
        p1.b.d.d.a.F("ReactNative", "Warning : attempted to resolve a non-existent react shadow node. reactTag=" + i);
        return 0;
    }

    public final w R(int i) {
        return this.d.c(i);
    }

    protected final ViewManager S(String str) {
        return this.f3148e.c(str);
    }

    public void T(int i, int i2) {
        this.f.M(i, i2);
    }

    public void U(int i, ReadableArray readableArray) {
        if (this.k) {
            synchronized (this.a) {
                w wVarC = this.d.c(i);
                for (int i2 = 0; i2 < readableArray.size(); i2++) {
                    w wVarC2 = this.d.c(readableArray.getInt(i2));
                    if (wVarC2 == null) {
                        throw new IllegalViewOperationException("Trying to add unknown view tag: " + readableArray.getInt(i2));
                    }
                    wVarC.addChildAt(wVarC2, i2);
                }
                this.g.k(wVarC, readableArray);
            }
        }
    }

    public void V(int i, boolean z) {
        w wVarC = this.d.c(i);
        if (wVarC == null) {
            return;
        }
        while (wVarC.getNativeKind() == NativeKind.NONE) {
            wVarC = wVarC.getParent();
        }
        this.f.N(wVarC.getReactTag(), i, z);
    }

    public void W(boolean z) {
        this.f.O(z);
    }

    public void X(com.facebook.react.uimanager.d1.a aVar) {
        this.f.c0(aVar);
    }

    public void Y(int i, Object obj) {
        w wVarC = this.d.c(i);
        if (wVarC != null) {
            wVarC.setLocalData(obj);
            o();
        } else {
            p1.b.d.d.a.F("ReactNative", "Attempt to set local data for view with unknown tag: " + i);
        }
    }

    public void Z(int i, ReadableArray readableArray, Callback callback, Callback callback2) {
        d(i, "showPopupMenu");
        this.f.P(i, readableArray, callback, callback2);
    }

    public void a(j0 j0Var) {
        this.f.Q(j0Var);
    }

    public void a0(int i, y yVar) {
        UiThreadUtil.assertOnUiThread();
        this.f.V().E(i, yVar);
    }

    protected void b(w wVar, float f, float f3) {
        if (wVar.hasUpdates()) {
            Iterable<? extends w> iterableCalculateLayoutOnChildren = wVar.calculateLayoutOnChildren();
            if (iterableCalculateLayoutOnChildren != null) {
                Iterator<? extends w> it = iterableCalculateLayoutOnChildren.iterator();
                while (it.hasNext()) {
                    b(it.next(), wVar.getLayoutX() + f, wVar.getLayoutY() + f3);
                }
            }
            int reactTag = wVar.getReactTag();
            if (!this.d.f(reactTag) && wVar.dispatchUpdates(f, f3, this.f, this.g) && wVar.shouldNotifyOnLayout()) {
                this.f3147b.c(n.c(-1, reactTag, wVar.getScreenX(), wVar.getScreenY(), wVar.getScreenWidth(), wVar.getScreenHeight()));
            }
            wVar.markUpdateSeen();
            if (com.facebook.react.v.a.f3209e) {
                this.g.p(wVar);
            }
        }
    }

    public void b0(int i, int i2, int i3) {
        w wVarC = this.d.c(i);
        if (wVarC != null) {
            wVarC.setStyleWidth(i2);
            wVarC.setStyleHeight(i3);
            o();
        } else {
            p1.b.d.d.a.F("ReactNative", "Tried to update size of non-existent tag: " + i);
        }
    }

    public void c0(int i, int i2, int i3) {
        w wVarC = this.d.c(i);
        if (wVarC != null) {
            d0(wVarC, i2, i3);
            return;
        }
        p1.b.d.d.a.F("ReactNative", "Tried to update non-existent root tag: " + i);
    }

    public void d0(w wVar, int i, int i2) {
        wVar.setMeasureSpecs(i, i2);
    }

    protected void e(w wVar) {
        com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "cssRoot.calculateLayout");
        bVarA.a("rootTag", wVar.getReactTag());
        bVarA.c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            int iIntValue = wVar.getWidthMeasureSpec().intValue();
            int iIntValue2 = wVar.getHeightMeasureSpec().intValue();
            float size = Float.NaN;
            float size2 = View.MeasureSpec.getMode(iIntValue) == 0 ? Float.NaN : View.MeasureSpec.getSize(iIntValue);
            if (View.MeasureSpec.getMode(iIntValue2) != 0) {
                size = View.MeasureSpec.getSize(iIntValue2);
            }
            wVar.calculateLayout(size2, size);
        } finally {
            Systrace.g(0L);
            this.i = SystemClock.uptimeMillis() - jUptimeMillis;
        }
    }

    public void e0(int i, String str, ReadableMap readableMap) {
        if (this.k) {
            if (this.f3148e.a(str) == null) {
                throw new IllegalViewOperationException("Got unknown view type: " + str);
            }
            w wVarC = this.d.c(i);
            if (wVarC == null) {
                throw new IllegalViewOperationException("Trying to update non-existent view with tag " + i);
            }
            if (readableMap != null) {
                y yVar = new y(readableMap);
                wVarC.updateProperties(yVar);
                t(wVarC, str, yVar);
            }
        }
    }

    public void f() {
        this.f.A();
    }

    protected void f0() {
        Systrace.c(0L, "UIImplementation.updateViewHierarchy");
        for (int i = 0; i < this.d.d(); i++) {
            try {
                w wVarC = this.d.c(this.d.e(i));
                if (wVarC.getWidthMeasureSpec() != null && wVarC.getHeightMeasureSpec() != null) {
                    com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "UIImplementation.notifyOnBeforeLayoutRecursive");
                    bVarA.a("rootTag", wVarC.getReactTag());
                    bVarA.c();
                    try {
                        C(wVarC);
                        Systrace.g(0L);
                        e(wVarC);
                        com.facebook.systrace.a.b bVarA2 = com.facebook.systrace.a.a(0L, "UIImplementation.applyUpdatesRecursive");
                        bVarA2.a("rootTag", wVarC.getReactTag());
                        bVarA2.c();
                        try {
                            b(wVarC, 0.0f, 0.0f);
                            Systrace.g(0L);
                            if (this.j != null) {
                                this.f.H(wVarC, this.j);
                            }
                        } catch (Throwable th) {
                            Systrace.g(0L);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Systrace.g(0L);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Systrace.g(0L);
                throw th3;
            }
        }
        Systrace.g(0L);
    }

    public void g(ReadableMap readableMap, Callback callback) {
        this.f.B(readableMap, callback);
    }

    @Deprecated
    public void g0(int i, int i2, Callback callback) {
        w wVarC = this.d.c(i);
        w wVarC2 = this.d.c(i2);
        if (wVarC == null || wVarC2 == null) {
            callback.invoke(Boolean.FALSE);
        } else {
            callback.invoke(Boolean.valueOf(wVarC.isDescendantOf(wVarC2)));
        }
    }

    protected w h() {
        x xVar = new x();
        if (com.facebook.react.modules.i18nmanager.a.d().g(this.c)) {
            xVar.setLayoutDirection(YogaDirection.RTL);
        }
        xVar.setViewClassName("Root");
        return xVar;
    }

    protected w i(String str) {
        return this.f3148e.a(str).createShadowNodeInstance(this.c);
    }

    public void j(int i, String str, int i2, ReadableMap readableMap) {
        if (this.k) {
            synchronized (this.a) {
                w wVarI = i(str);
                w wVarC = this.d.c(i2);
                com.facebook.infer.annotation.a.d(wVarC, "Root node with tag " + i2 + " doesn't exist");
                wVarI.setReactTag(i);
                wVarI.setViewClassName(str);
                wVarI.setRootTag(wVarC.getReactTag());
                wVarI.setThemedContext(wVarC.getThemedContext());
                this.d.a(wVarI);
                y yVar = null;
                if (readableMap != null) {
                    yVar = new y(readableMap);
                    wVarI.updateProperties(yVar);
                }
                s(wVarI, i2, yVar);
            }
        }
    }

    public void k() {
        this.f.D();
    }

    @Deprecated
    public void l(int i, int i2, ReadableArray readableArray) {
        d(i, "dispatchViewManagerCommand: " + i2);
        this.f.E(i, i2, readableArray);
    }

    public void m(int i, String str, ReadableArray readableArray) {
        d(i, "dispatchViewManagerCommand: " + str);
        this.f.F(i, str, readableArray);
    }

    public void n(int i) {
        com.facebook.systrace.a.b bVarA = com.facebook.systrace.a.a(0L, "UIImplementation.dispatchViewUpdates");
        bVarA.a("batchId", i);
        bVarA.c();
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            f0();
            this.g.o();
            this.f.z(i, jUptimeMillis, this.i);
        } finally {
            Systrace.g(0L);
        }
    }

    public void p(int i, float f, float f3, Callback callback) {
        this.f.G(i, f, f3, callback);
    }

    public Map<String, Long> q() {
        return this.f.W();
    }

    r0 r() {
        return this.f;
    }

    protected void s(w wVar, int i, y yVar) {
        if (wVar.isVirtual()) {
            return;
        }
        this.g.g(wVar, wVar.getThemedContext(), yVar);
    }

    protected void t(w wVar, String str, y yVar) {
        if (wVar.isVirtual()) {
            return;
        }
        this.g.m(wVar, str, yVar);
    }

    public void u(int i, ReadableArray readableArray, ReadableArray readableArray2, ReadableArray readableArray3, ReadableArray readableArray4, ReadableArray readableArray5) {
        ReadableArray readableArray6 = readableArray;
        if (!this.k) {
            return;
        }
        synchronized (this.a) {
            try {
                w wVarC = this.d.c(i);
                int size = readableArray6 == null ? 0 : readableArray.size();
                int size2 = readableArray3 == null ? 0 : readableArray3.size();
                int size3 = readableArray5 == null ? 0 : readableArray5.size();
                if (size != 0 && (readableArray2 == null || size != readableArray2.size())) {
                    throw new IllegalViewOperationException("Size of moveFrom != size of moveTo!");
                }
                if (size2 != 0 && (readableArray4 == null || size2 != readableArray4.size())) {
                    throw new IllegalViewOperationException("Size of addChildTags != size of addAtIndices!");
                }
                int i2 = size + size2;
                s0[] s0VarArr = new s0[i2];
                int i3 = size + size3;
                int[] iArr = new int[i3];
                try {
                    int[] iArr2 = new int[i3];
                    int i4 = i2;
                    int[] iArr3 = new int[size3];
                    if (size > 0) {
                        com.facebook.infer.annotation.a.c(readableArray);
                        com.facebook.infer.annotation.a.c(readableArray2);
                        int i5 = 0;
                        while (i5 < size) {
                            int i6 = i3;
                            int i7 = readableArray6.getInt(i5);
                            int reactTag = wVarC.getChildAt(i7).getReactTag();
                            s0VarArr[i5] = new s0(reactTag, readableArray2.getInt(i5));
                            iArr[i5] = i7;
                            iArr2[i5] = reactTag;
                            i5++;
                            readableArray6 = readableArray;
                            i3 = i6;
                            iArr3 = iArr3;
                            wVarC = wVarC;
                        }
                    }
                    w wVar = wVarC;
                    int[] iArr4 = iArr3;
                    int i8 = i3;
                    if (size2 > 0) {
                        com.facebook.infer.annotation.a.c(readableArray3);
                        com.facebook.infer.annotation.a.c(readableArray4);
                        for (int i9 = 0; i9 < size2; i9++) {
                            s0VarArr[size + i9] = new s0(readableArray3.getInt(i9), readableArray4.getInt(i9));
                        }
                    }
                    if (size3 > 0) {
                        com.facebook.infer.annotation.a.c(readableArray5);
                        int i10 = 0;
                        while (i10 < size3) {
                            int i11 = readableArray5.getInt(i10);
                            w wVar2 = wVar;
                            int reactTag2 = wVar2.getChildAt(i11).getReactTag();
                            int i12 = size + i10;
                            iArr[i12] = i11;
                            iArr2[i12] = reactTag2;
                            iArr4[i10] = reactTag2;
                            i10++;
                            wVar = wVar2;
                        }
                    }
                    w wVar3 = wVar;
                    Arrays.sort(s0VarArr, s0.c);
                    Arrays.sort(iArr);
                    int i13 = -1;
                    for (int i14 = i8 - 1; i14 >= 0; i14--) {
                        if (iArr[i14] == i13) {
                            throw new IllegalViewOperationException("Repeated indices in Removal list for view tag: " + i);
                        }
                        wVar3.removeChildAt(iArr[i14]);
                        i13 = iArr[i14];
                    }
                    int i15 = 0;
                    while (true) {
                        int i16 = i4;
                        if (i15 >= i16) {
                            this.g.i(wVar3, iArr, iArr2, s0VarArr, iArr4);
                            for (int i17 = 0; i17 < size3; i17++) {
                                M(this.d.c(iArr4[i17]));
                            }
                            return;
                        }
                        s0 s0Var = s0VarArr[i15];
                        int[] iArr5 = iArr2;
                        w wVarC2 = this.d.c(s0Var.a);
                        if (wVarC2 == null) {
                            throw new IllegalViewOperationException("Trying to add unknown view tag: " + s0Var.a);
                        }
                        wVar3.addChildAt(wVarC2, s0Var.f3200b);
                        i15++;
                        iArr2 = iArr5;
                        i4 = i16;
                    }
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public void v(int i, Callback callback) {
        if (this.k) {
            this.f.J(i, callback);
        }
    }

    public void w(int i, Callback callback) {
        if (this.k) {
            this.f.K(i, callback);
        }
    }

    public void x(int i, int i2, Callback callback, Callback callback2) {
        if (this.k) {
            try {
                y(i, i2, this.h);
                callback2.invoke(Float.valueOf(o.a(this.h[0])), Float.valueOf(o.a(this.h[1])), Float.valueOf(o.a(this.h[2])), Float.valueOf(o.a(this.h[3])));
            } catch (IllegalViewOperationException e2) {
                callback.invoke(e2.getMessage());
            }
        }
    }

    public void z(int i, Callback callback, Callback callback2) {
        if (this.k) {
            try {
                A(i, this.h);
                callback2.invoke(Float.valueOf(o.a(this.h[0])), Float.valueOf(o.a(this.h[1])), Float.valueOf(o.a(this.h[2])), Float.valueOf(o.a(this.h[3])));
            } catch (IllegalViewOperationException e2) {
                callback.invoke(e2.getMessage());
            }
        }
    }

    protected k0(ReactApplicationContext reactApplicationContext, w0 w0Var, r0 r0Var, com.facebook.react.uimanager.events.d dVar) {
        this.a = new Object();
        this.d = new d0();
        this.h = new int[4];
        this.i = 0L;
        this.k = true;
        this.c = reactApplicationContext;
        this.f3148e = w0Var;
        this.f = r0Var;
        this.g = new m(r0Var, this.d);
        this.f3147b = dVar;
    }
}
