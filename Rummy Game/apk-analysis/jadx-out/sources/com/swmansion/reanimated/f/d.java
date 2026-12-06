package com.swmansion.reanimated.f;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.transition.a0;
import androidx.transition.e;
import androidx.transition.f;
import androidx.transition.u0;
import androidx.transition.v;
import androidx.transition.w;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: TransitionUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class d {
    private static void a(w wVar, ReadableMap readableMap) {
        if (readableMap.hasKey("durationMs")) {
            wVar.b0(readableMap.getInt("durationMs"));
        }
        if (readableMap.hasKey("interpolation")) {
            String string = readableMap.getString("interpolation");
            if (string.equals("easeIn")) {
                wVar.d0(new AccelerateInterpolator());
            } else if (string.equals("easeOut")) {
                wVar.d0(new DecelerateInterpolator());
            } else if (string.equals("easeInOut")) {
                wVar.d0(new AccelerateDecelerateInterpolator());
            } else {
                if (!string.equals("linear")) {
                    throw new JSApplicationIllegalArgumentException("Invalid interpolation type " + string);
                }
                wVar.d0(new LinearInterpolator());
            }
        }
        if (readableMap.hasKey("propagation")) {
            String string2 = readableMap.getString("propagation");
            a aVar = new a();
            if ("top".equals(string2)) {
                aVar.j(80);
            } else if ("bottom".equals(string2)) {
                aVar.j(48);
            } else if ("left".equals(string2)) {
                aVar.j(5);
            } else if ("right".equals(string2)) {
                aVar.j(3);
            }
            wVar.f0(aVar);
        } else {
            wVar.f0(null);
        }
        if (readableMap.hasKey("delayMs")) {
            wVar.g0(readableMap.getInt("delayMs"));
        }
    }

    private static u0 b(String str) {
        if (str == null || "none".equals(str)) {
            return null;
        }
        if ("fade".equals(str)) {
            return new f(3);
        }
        if ("scale".equals(str)) {
            return new b();
        }
        if ("slide-top".equals(str)) {
            return new v(48);
        }
        if ("slide-bottom".equals(str)) {
            return new v(80);
        }
        if ("slide-right".equals(str)) {
            return new v(5);
        }
        if ("slide-left".equals(str)) {
            return new v(3);
        }
        throw new JSApplicationIllegalArgumentException("Invalid transition type " + str);
    }

    static w c(ReadableMap readableMap) {
        String string = readableMap.getString("type");
        if ("group".equals(string)) {
            return e(readableMap);
        }
        if ("in".equals(string)) {
            return f(readableMap);
        }
        if ("out".equals(string)) {
            return g(readableMap);
        }
        if ("change".equals(string)) {
            return d(readableMap);
        }
        throw new JSApplicationIllegalArgumentException("Unrecognized transition type " + string);
    }

    private static w d(ReadableMap readableMap) {
        androidx.transition.d dVar = new androidx.transition.d();
        e eVar = new e();
        a(dVar, readableMap);
        a(eVar, readableMap);
        a0 a0Var = new a0();
        a0Var.o0(dVar);
        a0Var.o0(eVar);
        return a0Var;
    }

    private static w e(ReadableMap readableMap) {
        a0 a0Var = new a0();
        if (readableMap.hasKey("sequence") && readableMap.getBoolean("sequence")) {
            a0Var.w0(1);
        } else {
            a0Var.w0(0);
        }
        ReadableArray array = readableMap.getArray("transitions");
        int size = array.size();
        for (int i = 0; i < size; i++) {
            w wVarC = c(array.getMap(i));
            if (wVarC != null) {
                a0Var.o0(wVarC);
            }
        }
        return a0Var;
    }

    private static w f(ReadableMap readableMap) {
        u0 u0VarB = b(readableMap.getString("animation"));
        if (u0VarB == null) {
            return null;
        }
        u0VarB.s0(1);
        a(u0VarB, readableMap);
        return u0VarB;
    }

    private static w g(ReadableMap readableMap) {
        u0 u0VarB = b(readableMap.getString("animation"));
        if (u0VarB == null) {
            return null;
        }
        u0VarB.s0(2);
        a(u0VarB, readableMap);
        return u0VarB;
    }
}
