package org.webrtc;

import android.content.Context;
import android.graphics.Matrix;
import android.view.WindowManager;

/* JADX INFO: compiled from: CameraSession.java */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 {
    public static VideoFrame.TextureBuffer a(v1 v1Var, boolean z, int i) {
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        if (z) {
            matrix.preScale(-1.0f, 1.0f);
        }
        matrix.preRotate(i);
        matrix.preTranslate(-0.5f, -0.5f);
        return v1Var.o(matrix, v1Var.b(), v1Var.a());
    }

    public static int b(Context context) {
        int rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation != 2) {
            return rotation != 3 ? 0 : 270;
        }
        return 180;
    }
}
