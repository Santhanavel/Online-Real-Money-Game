package com.gameskraft.fraudsdk.features;

import android.content.Context;
import com.fingerprintjs.android.fingerprint.c;
import com.fingerprintjs.android.fingerprint.f;
import com.fingerprintjs.android.fingerprint.g;
import com.gameskraft.fraudsdk.DEVICE_FINGERPRINT_TYPE;
import kotlin.coroutines.intrinsics.b;
import kotlin.t.d;
import kotlin.t.i;
import kotlin.t.j.a.h;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DeviceFingerprint.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceFingerprint {
    private Context context;
    private String deviceId;
    private String fingerprint;

    public DeviceFingerprint(Context context) {
        l.e(context, "appContext");
        this.context = context;
    }

    public final Object getFingerprint(d<? super DEVICE_FINGERPRINT_TYPE> dVar) throws Throwable {
        i iVar = new i(b.c(dVar));
        f fVarW = g.w(this.context, new c(3, null, 2, null));
        fVarW.a(new DeviceFingerprint$getFingerprint$2$1(this, fVarW, iVar));
        Object objA = iVar.a();
        if (objA == kotlin.coroutines.intrinsics.c.d()) {
            h.c(dVar);
        }
        return objA;
    }
}
