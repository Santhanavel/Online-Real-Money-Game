package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.input.InputManager;
import android.view.InputDevice;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: InputDevicesInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class u implements t {
    private final InputManager a;

    /* JADX INFO: compiled from: InputDevicesInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends s>> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<s> c() {
            int[] inputDeviceIds = u.this.a.getInputDeviceIds();
            kotlin.u.d.l.d(inputDeviceIds, "inputDeviceManager.inputDeviceIds");
            u uVar = u.this;
            ArrayList arrayList = new ArrayList(inputDeviceIds.length);
            for (int i : inputDeviceIds) {
                InputDevice inputDevice = uVar.a.getInputDevice(i);
                String strValueOf = String.valueOf(inputDevice.getVendorId());
                String name = inputDevice.getName();
                kotlin.u.d.l.d(name, "inputDevice.name");
                arrayList.add(new s(name, strValueOf));
            }
            return arrayList;
        }
    }

    public u(InputManager inputManager) {
        kotlin.u.d.l.e(inputManager, "inputDeviceManager");
        this.a = inputManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.t
    public List<s> a() {
        return (List) com.fingerprintjs.android.fingerprint.j.a.a(new a(), kotlin.collections.o.i());
    }
}
