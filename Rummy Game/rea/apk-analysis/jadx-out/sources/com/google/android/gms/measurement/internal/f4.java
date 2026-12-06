package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends l6 {
    private char c;
    private long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3884e;
    private final c4 f;
    private final c4 g;
    private final c4 h;
    private final c4 i;
    private final c4 j;
    private final c4 k;
    private final c4 l;
    private final c4 m;
    private final c4 n;

    f4(q5 q5Var) {
        super(q5Var);
        this.c = (char) 0;
        this.d = -1L;
        this.f = new c4(this, 6, false, false);
        this.g = new c4(this, 6, true, false);
        this.h = new c4(this, 6, false, true);
        this.i = new c4(this, 5, false, false);
        this.j = new c4(this, 5, true, false);
        this.k = new c4(this, 5, false, true);
        this.l = new c4(this, 4, false, false);
        this.m = new c4(this, 3, false, false);
        this.n = new c4(this, 2, false, false);
    }

    static String A(boolean z, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strB = B(z, obj);
        String strB2 = B(z, obj2);
        String strB3 = B(z, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb.append(str2);
            sb.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb.append(str3);
            sb.append(strB3);
        }
        return sb.toString();
    }

    static String B(boolean z, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z) {
                return obj.toString();
            }
            Long l = (Long) obj;
            if (Math.abs(l.longValue()) < 100) {
                return obj.toString();
            }
            String str = obj.toString().charAt(0) == '-' ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : "";
            String strValueOf = String.valueOf(Math.abs(l.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof d4) {
                return ((d4) obj).a;
            }
            return z ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z ? th.getClass().getName() : th.toString());
        String strG = G(q5.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && G(className).equals(strG)) {
                sb.append(": ");
                sb.append(stackTraceElement);
                break;
            }
        }
        return sb.toString();
    }

    private static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    protected static Object z(String str) {
        if (str == null) {
            return null;
        }
        return new d4(str);
    }

    @EnsuresNonNull({"logTagDoNotUseDirectly"})
    protected final String C() {
        String str;
        synchronized (this) {
            if (this.f3884e == null) {
                if (this.a.Q() != null) {
                    this.f3884e = this.a.Q();
                } else {
                    this.f3884e = this.a.z().w();
                }
            }
            com.google.android.gms.common.internal.r.k(this.f3884e);
            str = this.f3884e;
        }
        return str;
    }

    protected final void F(int i, boolean z, boolean z2, String str, Object obj, Object obj2, Object obj3) {
        if (!z && Log.isLoggable(C(), i)) {
            Log.println(i, C(), A(false, str, obj, obj2, obj3));
        }
        if (z2 || i < 5) {
            return;
        }
        com.google.android.gms.common.internal.r.k(str);
        n5 n5VarG = this.a.G();
        if (n5VarG == null) {
            Log.println(6, C(), "Scheduler not set. Not logging error/warn");
        } else if (n5VarG.n()) {
            n5VarG.z(new b4(this, i >= 9 ? 8 : i, str, obj, obj2, obj3));
        } else {
            Log.println(6, C(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    @Override // com.google.android.gms.measurement.internal.l6
    protected final boolean j() {
        return false;
    }

    public final c4 q() {
        return this.m;
    }

    public final c4 r() {
        return this.f;
    }

    public final c4 s() {
        return this.h;
    }

    public final c4 t() {
        return this.g;
    }

    public final c4 u() {
        return this.l;
    }

    public final c4 v() {
        return this.n;
    }

    public final c4 w() {
        return this.i;
    }

    public final c4 x() {
        return this.k;
    }

    public final c4 y() {
        return this.j;
    }
}
