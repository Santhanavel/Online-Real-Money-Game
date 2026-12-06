package com.fingerprintjs.android.fingerprint.info_providers;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: BatteryInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.fingerprintjs.android.fingerprint.info_providers.a {
    private final Context a;

    /* JADX INFO: compiled from: BatteryInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() throws IllegalAccessException, InvocationTargetException {
            Object objInvoke = Class.forName("com.android.internal.os.PowerProfile").getMethod("getBatteryCapacity", new Class[0]).invoke(Class.forName("com.android.internal.os.PowerProfile").getConstructor(Context.class).newInstance(b.this.a), new Object[0]);
            if (objInvoke != null) {
                return String.valueOf(((Double) objInvoke).doubleValue());
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Double");
        }
    }

    public b(Context context) {
        kotlin.u.d.l.e(context, "applicationContext");
        this.a = context;
    }

    private final String d(int i) {
        switch (i) {
            case 2:
                return "good";
            case 3:
                return "overheat";
            case 4:
                return "dead";
            case 5:
                return "over voltage";
            case 6:
                return "unspecified failure";
            case 7:
                return "cold";
            default:
                return "unknown";
        }
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.a
    @SuppressLint({"PrivateApi"})
    public String a() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new a(), "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.a
    public String b() {
        int intExtra;
        Intent intentRegisterReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return (intentRegisterReceiver == null || (intExtra = intentRegisterReceiver.getIntExtra("health", -1)) == -1) ? "" : d(intExtra);
    }
}
