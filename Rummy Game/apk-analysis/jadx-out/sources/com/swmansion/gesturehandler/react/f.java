package com.swmansion.gesturehandler.react;

import android.util.SparseArray;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.swmansion.gesturehandler.GestureHandler;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RNGestureHandlerInteractionManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.swmansion.gesturehandler.i {
    private final SparseArray<int[]> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<int[]> f5247b = new SparseArray<>();

    private final int[] f(ReadableMap readableMap, String str) {
        ReadableArray array = readableMap.getArray(str);
        l.c(array);
        l.d(array, "config.getArray(key)!!");
        int size = array.size();
        int[] iArr = new int[size];
        int i = size - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                iArr[i2] = array.getInt(i2);
                if (i3 > i) {
                    break;
                }
                i2 = i3;
            }
        }
        return iArr;
    }

    @Override // com.swmansion.gesturehandler.i
    public boolean a(GestureHandler<?> gestureHandler, GestureHandler<?> gestureHandler2) {
        l.e(gestureHandler, "handler");
        l.e(gestureHandler2, "otherHandler");
        return false;
    }

    @Override // com.swmansion.gesturehandler.i
    public boolean b(GestureHandler<?> gestureHandler, GestureHandler<?> gestureHandler2) {
        l.e(gestureHandler, "handler");
        l.e(gestureHandler2, "otherHandler");
        int[] iArr = this.f5247b.get(gestureHandler.O());
        if (iArr == null) {
            return false;
        }
        for (int i : iArr) {
            if (i == gestureHandler2.O()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.swmansion.gesturehandler.i
    public boolean c(GestureHandler<?> gestureHandler, GestureHandler<?> gestureHandler2) {
        l.e(gestureHandler, "handler");
        l.e(gestureHandler2, "otherHandler");
        int[] iArr = this.a.get(gestureHandler.O());
        if (iArr == null) {
            return false;
        }
        for (int i : iArr) {
            if (i == gestureHandler2.O()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.swmansion.gesturehandler.i
    public boolean d(GestureHandler<?> gestureHandler, GestureHandler<?> gestureHandler2) {
        l.e(gestureHandler, "handler");
        l.e(gestureHandler2, "otherHandler");
        return false;
    }

    public final void e(GestureHandler<?> gestureHandler, ReadableMap readableMap) {
        l.e(gestureHandler, "handler");
        l.e(readableMap, PaymentConstants.Category.CONFIG);
        gestureHandler.u0(this);
        if (readableMap.hasKey("waitFor")) {
            this.a.put(gestureHandler.O(), f(readableMap, "waitFor"));
        }
        if (readableMap.hasKey("simultaneousHandlers")) {
            this.f5247b.put(gestureHandler.O(), f(readableMap, "simultaneousHandlers"));
        }
    }

    public final void g(int i) {
        this.a.remove(i);
        this.f5247b.remove(i);
    }

    public final void h() {
        this.a.clear();
        this.f5247b.clear();
    }
}
