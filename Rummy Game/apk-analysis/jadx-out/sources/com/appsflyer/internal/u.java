package com.appsflyer.internal;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Looper;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class u {
    private static volatile u AFLogger;
    private static final BitSet afErrorLog = new BitSet(6);
    private static final Handler afInfoLog = new Handler(Looper.getMainLooper());
    boolean AFKeystoreWrapper;
    private final SensorManager AFVersionDeclaration;
    private boolean afWarnLog;
    final Handler valueOf;
    final Object values = new Object();
    private final Map<y, y> AFLogger$LogLevel = new HashMap(afErrorLog.size());
    private final Map<y, Map<String, Object>> init = new ConcurrentHashMap(afErrorLog.size());
    final Runnable AFInAppEventType = new Runnable() { // from class: com.appsflyer.internal.u.5
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (u.this.values) {
                final u uVar = u.this;
                uVar.afDebugLog.execute(new Runnable() { // from class: com.appsflyer.internal.u.4
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            for (Sensor sensor : u.this.AFVersionDeclaration.getSensorList(-1)) {
                                if (u.AFInAppEventType(sensor.getType())) {
                                    y yVar = new y(sensor, u.this.afDebugLog);
                                    if (!u.this.AFLogger$LogLevel.containsKey(yVar)) {
                                        u.this.AFLogger$LogLevel.put(yVar, yVar);
                                    }
                                    u.this.AFVersionDeclaration.registerListener((SensorEventListener) u.this.AFLogger$LogLevel.get(yVar), sensor, 0);
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        u.this.afWarnLog = true;
                    }
                });
                u.this.valueOf.postDelayed(u.this.onInstallConversionDataLoadedNative, 100L);
                u.this.AFKeystoreWrapper = true;
            }
        }
    };
    final Runnable AFInAppEventParameterName = new Runnable() { // from class: com.appsflyer.internal.u.2
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (u.this.values) {
                u uVar = u.this;
                uVar.afDebugLog.execute(uVar.new AnonymousClass9());
            }
        }
    };
    final Runnable afRDLog = new Runnable() { // from class: com.appsflyer.internal.u.1
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (u.this.values) {
                if (u.this.AFKeystoreWrapper) {
                    u.this.valueOf.removeCallbacks(u.this.AFInAppEventType);
                    u.this.valueOf.removeCallbacks(u.this.AFInAppEventParameterName);
                    u uVar = u.this;
                    uVar.afDebugLog.execute(uVar.new AnonymousClass9());
                    u.this.AFKeystoreWrapper = false;
                }
            }
        }
    };
    private int getLevel = 1;
    private long onInstallConversionFailureNative = 0;
    private final Runnable onInstallConversionDataLoadedNative = new Runnable() { // from class: com.appsflyer.internal.u.3
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (u.this.values) {
                if (u.this.getLevel == 0) {
                    u.this.getLevel = 1;
                }
                u.this.valueOf.postDelayed(u.this.AFInAppEventParameterName, ((long) u.this.getLevel) * 500);
            }
        }
    };
    final Executor afDebugLog = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: com.appsflyer.internal.u$9, reason: invalid class name */
    final class AnonymousClass9 implements Runnable {
        AnonymousClass9() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!u.this.AFLogger$LogLevel.isEmpty()) {
                    for (y yVar : u.this.AFLogger$LogLevel.values()) {
                        u.this.AFVersionDeclaration.unregisterListener(yVar);
                        yVar.values(u.this.init, true);
                    }
                }
            } catch (Throwable unused) {
            }
            u.this.getLevel = 0;
            u.this.afWarnLog = false;
        }
    }

    static {
        afErrorLog.set(1);
        afErrorLog.set(2);
        afErrorLog.set(4);
    }

    private u(SensorManager sensorManager, Handler handler) {
        this.AFVersionDeclaration = sensorManager;
        this.valueOf = handler;
    }

    static u values(Context context) {
        return AFLogger != null ? AFLogger : valueOf((SensorManager) context.getApplicationContext().getSystemService("sensor"), afInfoLog);
    }

    final void AFKeystoreWrapper() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.onInstallConversionFailureNative;
        if (j != 0) {
            this.getLevel++;
            if (j - jCurrentTimeMillis < 500) {
                this.valueOf.removeCallbacks(this.AFInAppEventParameterName);
                this.valueOf.post(this.AFInAppEventType);
            }
        } else {
            this.valueOf.post(this.afRDLog);
            this.valueOf.post(this.AFInAppEventType);
        }
        this.onInstallConversionFailureNative = jCurrentTimeMillis;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean AFInAppEventType(int i) {
        return i >= 0 && afErrorLog.get(i);
    }

    private static u valueOf(SensorManager sensorManager, Handler handler) {
        if (AFLogger == null) {
            synchronized (u.class) {
                if (AFLogger == null) {
                    AFLogger = new u(sensorManager, handler);
                }
            }
        }
        return AFLogger;
    }

    final List<Map<String, Object>> AFInAppEventParameterName() {
        Iterator<y> it = this.AFLogger$LogLevel.values().iterator();
        while (it.hasNext()) {
            it.next().values(this.init, true);
        }
        Map<y, Map<String, Object>> map = this.init;
        if (map != null && !map.isEmpty()) {
            return new CopyOnWriteArrayList(this.init.values());
        }
        return new CopyOnWriteArrayList(Collections.emptyList());
    }

    final Map<String, Object> AFInAppEventType() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<Map<String, Object>> listValueOf = valueOf();
        if (!listValueOf.isEmpty()) {
            concurrentHashMap.put("sensors", listValueOf);
        } else {
            List<Map<String, Object>> listAFInAppEventParameterName = AFInAppEventParameterName();
            if (!listAFInAppEventParameterName.isEmpty()) {
                concurrentHashMap.put("sensors", listAFInAppEventParameterName);
            }
        }
        return concurrentHashMap;
    }

    private List<Map<String, Object>> valueOf() {
        synchronized (this.values) {
            if (!this.AFLogger$LogLevel.isEmpty() && this.afWarnLog) {
                Iterator<y> it = this.AFLogger$LogLevel.values().iterator();
                while (it.hasNext()) {
                    it.next().values(this.init, false);
                }
            }
            if (this.init.isEmpty()) {
                return new CopyOnWriteArrayList(Collections.emptyList());
            }
            return new CopyOnWriteArrayList(this.init.values());
        }
    }
}
