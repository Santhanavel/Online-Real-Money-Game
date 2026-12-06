package org.webrtc;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Build;
import android.os.SystemClock;
import android.util.AndroidException;
import android.util.Range;
import android.util.Size;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: Camera2Enumerator.java */
/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
public class c0 implements e0 {
    private static final Map<String, List<d0.c>> c = new HashMap();
    final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final CameraManager f6853b;

    public c0(Context context) {
        this.a = context;
        this.f6853b = (CameraManager) context.getSystemService("camera");
    }

    static List<d0.c.a> f(Range<Integer>[] rangeArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (Range<Integer> range : rangeArr) {
            arrayList.add(new d0.c.a(((Integer) range.getLower()).intValue() * i, ((Integer) range.getUpper()).intValue() * i));
        }
        return arrayList;
    }

    private static List<q1> g(Size[] sizeArr) {
        if (sizeArr == null || sizeArr.length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(sizeArr.length);
        for (Size size : sizeArr) {
            arrayList.add(new q1(size.getWidth(), size.getHeight()));
        }
        return arrayList;
    }

    private CameraCharacteristics h(String str) {
        try {
            return this.f6853b.getCameraCharacteristics(str);
        } catch (AndroidException e2) {
            Logging.e("Camera2Enumerator", "Camera access exception", e2);
            return null;
        }
    }

    static int i(Range<Integer>[] rangeArr) {
        if (rangeArr.length != 0 && ((Integer) rangeArr[0].getUpper()).intValue() >= 1000) {
            return 1;
        }
        return RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
    }

    static List<d0.c> j(Context context, String str) {
        return k((CameraManager) context.getSystemService("camera"), str);
    }

    static List<d0.c> k(CameraManager cameraManager, String str) {
        long outputMinFrameDuration;
        synchronized (c) {
            if (c.containsKey(str)) {
                return c.get(str);
            }
            Logging.b("Camera2Enumerator", "Get supported formats for camera index " + str + ".");
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
                List<d0.c.a> listF = f(rangeArr, i(rangeArr));
                List<q1> listL = l(cameraCharacteristics);
                Iterator<d0.c.a> it = listF.iterator();
                int iMax = 0;
                while (it.hasNext()) {
                    iMax = Math.max(iMax, it.next().f6856b);
                }
                ArrayList arrayList = new ArrayList();
                for (q1 q1Var : listL) {
                    try {
                        outputMinFrameDuration = streamConfigurationMap.getOutputMinFrameDuration(SurfaceTexture.class, new Size(q1Var.a, q1Var.f6887b));
                    } catch (Exception unused) {
                        outputMinFrameDuration = 0;
                    }
                    int iRound = outputMinFrameDuration == 0 ? iMax : ((int) Math.round(1.0E9d / outputMinFrameDuration)) * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
                    arrayList.add(new d0.c(q1Var.a, q1Var.f6887b, 0, iRound));
                    Logging.b("Camera2Enumerator", "Format: " + q1Var.a + "x" + q1Var.f6887b + "@" + iRound);
                }
                c.put(str, arrayList);
                Logging.b("Camera2Enumerator", "Get supported formats for camera index " + str + " done. Time spent: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + " ms.");
                return arrayList;
            } catch (Exception e2) {
                Logging.e("Camera2Enumerator", "getCameraCharacteristics()", e2);
                return new ArrayList();
            }
        }
    }

    static List<q1> l(CameraCharacteristics cameraCharacteristics) {
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        int iIntValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue();
        List<q1> listG = g(streamConfigurationMap.getOutputSizes(SurfaceTexture.class));
        if (Build.VERSION.SDK_INT >= 22 || iIntValue != 2) {
            return listG;
        }
        Rect rect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        ArrayList arrayList = new ArrayList();
        for (q1 q1Var : listG) {
            if (rect.width() * q1Var.f6887b == rect.height() * q1Var.a) {
                arrayList.add(q1Var);
            }
        }
        return arrayList;
    }

    public static boolean m(Context context) {
        if (Build.VERSION.SDK_INT < 21) {
            return false;
        }
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        try {
            for (String str : cameraManager.getCameraIdList()) {
                if (((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
                    return false;
                }
            }
            return true;
        } catch (AndroidException | RuntimeException e2) {
            Logging.e("Camera2Enumerator", "Failed to check if camera2 is supported", e2);
            return false;
        }
    }

    @Override // org.webrtc.e0
    public String[] a() {
        try {
            return this.f6853b.getCameraIdList();
        } catch (AndroidException e2) {
            Logging.e("Camera2Enumerator", "Camera access exception", e2);
            return new String[0];
        }
    }

    @Override // org.webrtc.e0
    public g0 b(String str, g0.a aVar) {
        return new b0(this.a, str, aVar);
    }

    @Override // org.webrtc.e0
    public List<d0.c> c(String str) {
        return j(this.a, str);
    }

    @Override // org.webrtc.e0
    public boolean d(String str) {
        CameraCharacteristics cameraCharacteristicsH = h(str);
        return cameraCharacteristicsH != null && ((Integer) cameraCharacteristicsH.get(CameraCharacteristics.LENS_FACING)).intValue() == 0;
    }

    @Override // org.webrtc.e0
    public boolean e(String str) {
        CameraCharacteristics cameraCharacteristicsH = h(str);
        return cameraCharacteristicsH != null && ((Integer) cameraCharacteristicsH.get(CameraCharacteristics.LENS_FACING)).intValue() == 1;
    }
}
