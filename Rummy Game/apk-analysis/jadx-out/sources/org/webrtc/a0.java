package org.webrtc;

import android.hardware.Camera;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Camera1Enumerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class a0 implements e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static List<List<d0.c>> f6841b;
    private final boolean a;

    public a0(boolean z) {
        this.a = z;
    }

    static List<d0.c.a> f(List<int[]> list) {
        ArrayList arrayList = new ArrayList();
        for (int[] iArr : list) {
            arrayList.add(new d0.c.a(iArr[0], iArr[1]));
        }
        return arrayList;
    }

    static List<q1> g(List<Camera.Size> list) {
        ArrayList arrayList = new ArrayList();
        for (Camera.Size size : list) {
            arrayList.add(new q1(size.width, size.height));
        }
        return arrayList;
    }

    private static List<d0.c> h(int i) {
        int i2;
        Logging.b("Camera1Enumerator", "Get supported formats for camera index " + i + ".");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Camera cameraOpen = null;
        try {
            try {
                Logging.b("Camera1Enumerator", "Opening camera with index " + i);
                cameraOpen = Camera.open(i);
                Camera.Parameters parameters = cameraOpen.getParameters();
                if (cameraOpen != null) {
                    cameraOpen.release();
                }
                ArrayList arrayList = new ArrayList();
                try {
                    List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
                    int i3 = 0;
                    if (supportedPreviewFpsRange != null) {
                        int[] iArr = supportedPreviewFpsRange.get(supportedPreviewFpsRange.size() - 1);
                        i3 = iArr[0];
                        i2 = iArr[1];
                    } else {
                        i2 = 0;
                    }
                    for (Camera.Size size : parameters.getSupportedPreviewSizes()) {
                        arrayList.add(new d0.c(size.width, size.height, i3, i2));
                    }
                } catch (Exception e2) {
                    Logging.e("Camera1Enumerator", "getSupportedFormats() failed on camera index " + i, e2);
                }
                Logging.b("Camera1Enumerator", "Get supported formats for camera index " + i + " done. Time spent: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms.");
                return arrayList;
            } catch (RuntimeException e3) {
                Logging.e("Camera1Enumerator", "Open camera failed on camera index " + i, e3);
                ArrayList arrayList2 = new ArrayList();
                if (cameraOpen != null) {
                    cameraOpen.release();
                }
                return arrayList2;
            }
        } catch (Throwable th) {
            if (cameraOpen != null) {
                cameraOpen.release();
            }
            throw th;
        }
    }

    static int i(String str) {
        Logging.b("Camera1Enumerator", "getCameraIndex: " + str);
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            if (str.equals(k(i))) {
                return i;
            }
        }
        throw new IllegalArgumentException("No such camera: " + str);
    }

    private static Camera.CameraInfo j(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        try {
            Camera.getCameraInfo(i, cameraInfo);
            return cameraInfo;
        } catch (Exception e2) {
            Logging.e("Camera1Enumerator", "getCameraInfo failed on index " + i, e2);
            return null;
        }
    }

    static String k(int i) {
        Camera.CameraInfo cameraInfoJ = j(i);
        if (cameraInfoJ == null) {
            return null;
        }
        return "Camera " + i + ", Facing " + (cameraInfoJ.facing == 1 ? "front" : "back") + ", Orientation " + cameraInfoJ.orientation;
    }

    static synchronized List<d0.c> l(int i) {
        if (f6841b == null) {
            f6841b = new ArrayList();
            for (int i2 = 0; i2 < Camera.getNumberOfCameras(); i2++) {
                f6841b.add(h(i2));
            }
        }
        return f6841b.get(i);
    }

    @Override // org.webrtc.e0
    public String[] a() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
            String strK = k(i);
            if (strK != null) {
                arrayList.add(strK);
                Logging.b("Camera1Enumerator", "Index: " + i + ". " + strK);
            } else {
                Logging.d("Camera1Enumerator", "Index: " + i + ". Failed to query camera name.");
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    @Override // org.webrtc.e0
    public g0 b(String str, g0.a aVar) {
        return new z(str, aVar, this.a);
    }

    @Override // org.webrtc.e0
    public List<d0.c> c(String str) {
        return l(i(str));
    }

    @Override // org.webrtc.e0
    public boolean d(String str) {
        Camera.CameraInfo cameraInfoJ = j(i(str));
        return cameraInfoJ != null && cameraInfoJ.facing == 1;
    }

    @Override // org.webrtc.e0
    public boolean e(String str) {
        Camera.CameraInfo cameraInfoJ = j(i(str));
        return cameraInfoJ != null && cameraInfoJ.facing == 0;
    }
}
