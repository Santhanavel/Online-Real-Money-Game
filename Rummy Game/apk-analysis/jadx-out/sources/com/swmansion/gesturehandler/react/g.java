package com.swmansion.gesturehandler.react;

import android.util.SparseArray;
import android.view.View;
import com.facebook.react.bridge.UiThreadUtil;
import com.swmansion.gesturehandler.GestureHandler;
import java.util.ArrayList;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerRegistry.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements com.swmansion.gesturehandler.k {
    private final SparseArray<GestureHandler<?>> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<Integer> f5248b = new SparseArray<>();
    private final SparseArray<ArrayList<GestureHandler<?>>> c = new SparseArray<>();

    private final synchronized void c(final GestureHandler<?> gestureHandler) {
        Integer num = this.f5248b.get(gestureHandler.O());
        if (num != null) {
            this.f5248b.remove(gestureHandler.O());
            ArrayList<GestureHandler<?>> arrayList = this.c.get(num.intValue());
            if (arrayList != null) {
                synchronized (arrayList) {
                    arrayList.remove(gestureHandler);
                }
                if (arrayList.size() == 0) {
                    this.c.remove(num.intValue());
                }
            }
        }
        if (gestureHandler.R() != null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.swmansion.gesturehandler.react.b
                @Override // java.lang.Runnable
                public final void run() {
                    g.d(gestureHandler);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(GestureHandler gestureHandler) {
        l.e(gestureHandler, "$handler");
        gestureHandler.o();
    }

    private final synchronized void k(int i, GestureHandler<?> gestureHandler) {
        if (!(this.f5248b.get(gestureHandler.O()) == null)) {
            throw new IllegalStateException(("Handler " + gestureHandler + " already attached").toString());
        }
        this.f5248b.put(gestureHandler.O(), Integer.valueOf(i));
        ArrayList<GestureHandler<?>> arrayList = this.c.get(i);
        if (arrayList == null) {
            ArrayList<GestureHandler<?>> arrayList2 = new ArrayList<>(1);
            arrayList2.add(gestureHandler);
            this.c.put(i, arrayList2);
        } else {
            synchronized (arrayList) {
                arrayList.add(gestureHandler);
            }
        }
    }

    @Override // com.swmansion.gesturehandler.k
    public synchronized ArrayList<GestureHandler<?>> a(View view) {
        l.e(view, "view");
        return h(view.getId());
    }

    public final synchronized boolean b(int i, int i2, int i3) {
        boolean z;
        GestureHandler<?> gestureHandler = this.a.get(i);
        if (gestureHandler == null) {
            z = false;
        } else {
            l.d(gestureHandler, "handler");
            c(gestureHandler);
            gestureHandler.n0(i3);
            k(i2, gestureHandler);
            z = true;
        }
        return z;
    }

    public final synchronized void e() {
        this.a.clear();
        this.f5248b.clear();
        this.c.clear();
    }

    public final synchronized void f(int i) {
        GestureHandler<?> gestureHandler = this.a.get(i);
        if (gestureHandler != null) {
            c(gestureHandler);
            this.a.remove(i);
        }
    }

    public final synchronized GestureHandler<?> g(int i) {
        return this.a.get(i);
    }

    public final synchronized ArrayList<GestureHandler<?>> h(int i) {
        return this.c.get(i);
    }

    public final synchronized void j(GestureHandler<?> gestureHandler) {
        l.e(gestureHandler, "handler");
        this.a.put(gestureHandler.O(), gestureHandler);
    }
}
