package org.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.hardware.camera2.CameraManager;

/* JADX INFO: compiled from: Camera2Capturer.java */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
public class b0 extends CameraCapturer {
    private final CameraManager x;

    public b0(Context context, String str, g0.a aVar) {
        super(str, aVar, new c0(context));
        this.x = (CameraManager) context.getSystemService("camera");
    }

    @Override // org.webrtc.CameraCapturer
    protected void M(CameraSession.a aVar, CameraSession.b bVar, Context context, u1 u1Var, String str, int i, int i2, int i3) {
        Camera2Session.A(aVar, bVar, context, this.x, u1Var, str, i, i2, i3);
    }
}
