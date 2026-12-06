package com.fingerprintjs.android.fingerprint.info_providers;

import android.hardware.Camera;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: CameraInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements d {

    /* JADX INFO: compiled from: CameraInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends c>> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<c> c() {
            return e.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<c> c() {
        int numberOfCameras = Camera.getNumberOfCameras();
        LinkedList linkedList = new LinkedList();
        if (numberOfCameras > 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                Camera.getCameraInfo(i, cameraInfo);
                linkedList.add(new c(String.valueOf(i), d(cameraInfo.facing), String.valueOf(cameraInfo.orientation)));
                if (i2 >= numberOfCameras) {
                    break;
                }
                i = i2;
            }
        }
        return linkedList;
    }

    private final String d(int i) {
        if (i != 0) {
            return i != 1 ? "" : "front";
        }
        return "back";
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.d
    public List<c> a() {
        return (List) com.fingerprintjs.android.fingerprint.j.a.a(new a(), kotlin.collections.o.i());
    }
}
