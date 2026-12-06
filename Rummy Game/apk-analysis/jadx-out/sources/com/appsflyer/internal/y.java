package com.appsflyer.internal;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class y implements SensorEventListener {
    private final int AFInAppEventType;
    long AFKeystoreWrapper;
    private final String AFLogger;
    private final Executor afDebugLog;
    private final int afErrorLog;
    private final String afInfoLog;
    double values;
    final float[][] valueOf = new float[2][];
    final long[] AFInAppEventParameterName = new long[2];

    y(Sensor sensor, Executor executor) {
        this.afDebugLog = executor;
        this.AFInAppEventType = sensor.getType();
        String name = sensor.getName();
        this.AFLogger = name == null ? "" : name;
        String vendor = sensor.getVendor();
        String str = vendor != null ? vendor : "";
        this.afInfoLog = str;
        this.afErrorLog = ((((this.AFInAppEventType + 31) * 31) + this.AFLogger.hashCode()) * 31) + str.hashCode();
    }

    private boolean AFInAppEventParameterName() {
        return this.valueOf[0] != null;
    }

    static /* synthetic */ double AFInAppEventType(float[] fArr, float[] fArr2) {
        int iMin = Math.min(fArr.length, fArr2.length);
        double dPow = 0.0d;
        for (int i = 0; i < iMin; i++) {
            dPow += StrictMath.pow(fArr[i] - fArr2[i], 2.0d);
        }
        return Math.sqrt(dPow);
    }

    private boolean AFKeystoreWrapper(int i, String str, String str2) {
        return this.AFInAppEventType == i && this.AFLogger.equals(str) && this.afInfoLog.equals(str2);
    }

    private static List<Float> values(float[] fArr) {
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return AFKeystoreWrapper(yVar.AFInAppEventType, yVar.AFLogger, yVar.afInfoLog);
    }

    public final int hashCode() {
        return this.afErrorLog;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        final long j = sensorEvent.timestamp;
        final float[] fArr = sensorEvent.values;
        this.afDebugLog.execute(new Runnable() { // from class: com.appsflyer.internal.y.2
            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                y yVar = y.this;
                float[][] fArr2 = yVar.valueOf;
                float[] fArr3 = fArr2[0];
                if (fArr3 == null) {
                    float[] fArr4 = fArr;
                    fArr2[0] = Arrays.copyOf(fArr4, fArr4.length);
                    y.this.AFInAppEventParameterName[0] = jCurrentTimeMillis;
                    return;
                }
                float[] fArr5 = fArr2[1];
                if (fArr5 == null) {
                    float[] fArr6 = fArr;
                    float[] fArrCopyOf = Arrays.copyOf(fArr6, fArr6.length);
                    y yVar2 = y.this;
                    yVar2.valueOf[1] = fArrCopyOf;
                    yVar2.AFInAppEventParameterName[1] = jCurrentTimeMillis;
                    yVar2.values = y.AFInAppEventType(fArr3, fArrCopyOf);
                    return;
                }
                long j2 = j;
                if (50000000 <= j2 - yVar.AFKeystoreWrapper) {
                    yVar.AFKeystoreWrapper = j2;
                    if (Arrays.equals(fArr5, fArr)) {
                        y.this.AFInAppEventParameterName[1] = jCurrentTimeMillis;
                        return;
                    }
                    double dAFInAppEventType = y.AFInAppEventType(fArr3, fArr);
                    y yVar3 = y.this;
                    if (dAFInAppEventType > yVar3.values) {
                        float[][] fArr7 = yVar3.valueOf;
                        float[] fArr8 = fArr;
                        fArr7[1] = Arrays.copyOf(fArr8, fArr8.length);
                        y yVar4 = y.this;
                        yVar4.AFInAppEventParameterName[1] = jCurrentTimeMillis;
                        yVar4.values = dAFInAppEventType;
                    }
                }
            }
        });
    }

    private Map<String, Object> AFKeystoreWrapper() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(7);
        concurrentHashMap.put("sT", Integer.valueOf(this.AFInAppEventType));
        concurrentHashMap.put("sN", this.AFLogger);
        concurrentHashMap.put("sV", this.afInfoLog);
        float[] fArr = this.valueOf[0];
        if (fArr != null) {
            concurrentHashMap.put("sVS", values(fArr));
        }
        float[] fArr2 = this.valueOf[1];
        if (fArr2 != null) {
            concurrentHashMap.put("sVE", values(fArr2));
        }
        return concurrentHashMap;
    }

    final void values(Map<y, Map<String, Object>> map, boolean z) {
        if (AFInAppEventParameterName()) {
            map.put(this, AFKeystoreWrapper());
            if (z) {
                int length = this.valueOf.length;
                for (int i = 0; i < length; i++) {
                    this.valueOf[i] = null;
                }
                int length2 = this.AFInAppEventParameterName.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    this.AFInAppEventParameterName[i2] = 0;
                }
                this.values = 0.0d;
                this.AFKeystoreWrapper = 0L;
                return;
            }
            return;
        }
        if (map.containsKey(this)) {
            return;
        }
        map.put(this, AFKeystoreWrapper());
    }
}
