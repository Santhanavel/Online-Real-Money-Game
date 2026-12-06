package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SensorsInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements e0 {
    private final SensorManager a;

    /* JADX INFO: compiled from: SensorsInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends d0>> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<d0> c() {
            List<Sensor> sensorList = f0.this.a.getSensorList(-1);
            kotlin.u.d.l.d(sensorList, "sensorManager.getSensorList(Sensor.TYPE_ALL)");
            ArrayList arrayList = new ArrayList(kotlin.collections.p.r(sensorList, 10));
            for (Sensor sensor : sensorList) {
                String name = sensor.getName();
                kotlin.u.d.l.d(name, "it.name");
                String vendor = sensor.getVendor();
                kotlin.u.d.l.d(vendor, "it.vendor");
                arrayList.add(new d0(name, vendor));
            }
            return arrayList;
        }
    }

    public f0(SensorManager sensorManager) {
        kotlin.u.d.l.e(sensorManager, "sensorManager");
        this.a = sensorManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.e0
    public List<d0> a() {
        return (List) com.fingerprintjs.android.fingerprint.j.a.a(new a(), kotlin.collections.o.i());
    }
}
