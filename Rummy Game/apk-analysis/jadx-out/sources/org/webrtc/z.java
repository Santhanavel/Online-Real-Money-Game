package org.webrtc;

import android.content.Context;

/* JADX INFO: compiled from: Camera1Capturer.java */
/* JADX INFO: loaded from: classes4.dex */
public class z extends CameraCapturer {
    private final boolean x;

    public z(String str, g0.a aVar, boolean z) {
        super(str, aVar, new a0(z));
        this.x = z;
    }

    @Override // org.webrtc.CameraCapturer
    protected void M(CameraSession.a aVar, CameraSession.b bVar, Context context, u1 u1Var, String str, int i, int i2, int i3) {
        Camera1Session.n(aVar, bVar, this.x, context, u1Var, str, i, i2, i3);
    }
}
