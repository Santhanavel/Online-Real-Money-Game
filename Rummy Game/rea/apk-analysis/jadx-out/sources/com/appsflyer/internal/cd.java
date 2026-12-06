package com.appsflyer.internal;

import android.content.Context;
import com.appsflyer.AFLogger;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class cd {
    public final ay AFInAppEventParameterName;
    Map<String, Object> AFInAppEventType;
    public volatile String AFKeystoreWrapper;
    private boolean valueOf = false;
    public volatile boolean values = false;

    public cd(ay ayVar) {
        this.AFInAppEventParameterName = ayVar;
    }

    private boolean AFKeystoreWrapper() {
        Map<String, Object> map = this.AFInAppEventType;
        return (map == null || map.isEmpty()) ? false : true;
    }

    public final boolean AFInAppEventParameterName() {
        return this.values;
    }

    public final Map<String, Object> AFInAppEventType() {
        HashMap map = new HashMap();
        if (AFKeystoreWrapper()) {
            map.put("lvl", this.AFInAppEventType);
        } else if (this.valueOf) {
            HashMap map2 = new HashMap();
            this.AFInAppEventType = map2;
            map2.put("error", "operation timed out.");
            map.put("lvl", this.AFInAppEventType);
        }
        return map;
    }

    public final boolean valueOf() {
        try {
            Class.forName("com.appsflyer.lvl.AppsFlyerLVL");
            final long jCurrentTimeMillis = System.currentTimeMillis();
            this.AFInAppEventType = new ConcurrentHashMap();
            Context context = this.AFInAppEventParameterName.valueOf;
            cg.b bVar = new cg.b() { // from class: com.appsflyer.internal.cd.2
                @Override // com.appsflyer.internal.cg.b
                public final void valueOf(String str, String str2) {
                    cd.this.AFInAppEventType.put("signedData", str);
                    cd.this.AFInAppEventType.put(PaymentConstants.SIGNATURE, str2);
                    cd.this.AFInAppEventType.put("ttr", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
                }

                @Override // com.appsflyer.internal.cg.b
                public final void valueOf(String str, Exception exc) {
                    String message = exc.getMessage();
                    if (message == null) {
                        message = "unknown";
                    }
                    cd.this.AFInAppEventType.put("error", message);
                    AFLogger.afErrorLog(str, exc, true);
                }
            };
            try {
                try {
                    try {
                        Class<?> cls = Class.forName("com.appsflyer.lvl.AppsFlyerLVL");
                        Class<?> cls2 = Class.forName("com.appsflyer.lvl.AppsFlyerLVL$resultListener");
                        cls.getMethod("checkLicense", Long.TYPE, Context.class, cls2).invoke(null, Long.valueOf(jCurrentTimeMillis), context, Proxy.newProxyInstance(cls2.getClassLoader(), new Class[]{cls2}, new InvocationHandler() { // from class: com.appsflyer.internal.cg.3
                            AnonymousClass3() {
                            }

                            @Override // java.lang.reflect.InvocationHandler
                            public final Object invoke(Object obj, Method method, Object[] objArr) {
                                if (method.getName().equals("onLvlResult")) {
                                    String str = objArr[0] != null ? (String) objArr[0] : null;
                                    String str2 = objArr[1] != null ? (String) objArr[1] : null;
                                    b bVar2 = bVar;
                                    if (bVar2 == null) {
                                        AFLogger.afDebugLog("onLvlResult invocation succeeded, but listener is null");
                                    } else if (str != null && str2 != null) {
                                        bVar2.valueOf(str, str2);
                                    } else if (str2 == null) {
                                        bVar.valueOf("onLvlResult with error", new Exception("AFLVL Invalid signature"));
                                    } else {
                                        bVar.valueOf("onLvlResult with error", new Exception("AFLVL Invalid signedData"));
                                    }
                                } else if (method.getName().equals("onLvlFailure")) {
                                    b bVar3 = bVar;
                                    if (bVar3 == null) {
                                        AFLogger.afDebugLog("onLvlFailure: listener is null");
                                    } else if (objArr[0] != null) {
                                        bVar3.valueOf("onLvlFailure with exception", (Exception) objArr[0]);
                                    } else {
                                        bVar3.valueOf("onLvlFailure", new Exception("unknown"));
                                    }
                                } else {
                                    b bVar4 = bVar;
                                    if (bVar4 != null) {
                                        bVar4.valueOf("lvlInvocation failed", new Exception("com.appsflyer.lvl.AppsFlyerLVL$resultListener invocation failed"));
                                    }
                                }
                                return null;
                            }
                        }));
                    } catch (ClassNotFoundException e2) {
                        bVar.valueOf(e2.getClass().getSimpleName(), e2);
                    }
                } catch (IllegalAccessException e3) {
                    bVar.valueOf(e3.getClass().getSimpleName(), e3);
                }
            } catch (NoSuchMethodException e4) {
                bVar.valueOf(e4.getClass().getSimpleName(), e4);
            } catch (InvocationTargetException e5) {
                bVar.valueOf(e5.getClass().getSimpleName(), e5);
            }
            this.valueOf = true;
        } catch (ClassNotFoundException unused) {
            this.valueOf = false;
        }
        return this.valueOf;
    }

    public final boolean values() {
        return this.valueOf && !AFKeystoreWrapper();
    }
}
