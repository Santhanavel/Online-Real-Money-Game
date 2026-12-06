package live.hms.video.utils;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.util.AndroidException;
import org.webrtc.c0;

/* JADX INFO: compiled from: HmsCameraEnumerator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m extends c0 {
    private CameraManager d;

    public m(Context context) {
        super(context);
        kotlin.u.d.l.c(context);
        Object systemService = context.getSystemService("camera");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        }
        this.d = (CameraManager) systemService;
    }

    @Override // org.webrtc.c0, org.webrtc.e0
    public String[] a() throws AndroidException {
        try {
            CameraManager cameraManager = this.d;
            String[] cameraIdList = cameraManager == null ? null : cameraManager.getCameraIdList();
            return cameraIdList == null ? new String[]{""} : cameraIdList;
        } catch (AndroidException e2) {
            throw e2;
        }
    }
}
