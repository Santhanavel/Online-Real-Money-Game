package com.learnium.RNDeviceInfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: compiled from: RNInstallReferrerClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static Class<?> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Class<?> f5021e;
    private static Class<?> f;
    private final SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f5022b;
    private Object c;

    /* JADX INFO: renamed from: com.learnium.RNDeviceInfo.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNInstallReferrerClient.java */
    private class C0290b implements InvocationHandler {
        private C0290b() {
        }

        public void a() {
            Log.d("RNInstallReferrerClient", "InstallReferrerService disconnected");
        }

        public void b(int i) {
            if (i != 0) {
                if (i == 1) {
                    Log.d("InstallReferrerState", "SERVICE_UNAVAILABLE");
                    return;
                } else {
                    if (i != 2) {
                        return;
                    }
                    Log.d("InstallReferrerState", "FEATURE_NOT_SUPPORTED");
                    return;
                }
            }
            try {
                Log.d("InstallReferrerState", "OK");
                String str = (String) b.f.getMethod("getInstallReferrer", new Class[0]).invoke(b.d.getMethod("getInstallReferrer", new Class[0]).invoke(b.this.f5022b, new Object[0]), new Object[0]);
                SharedPreferences.Editor editorEdit = b.this.a.edit();
                editorEdit.putString("installReferrer", str);
                editorEdit.apply();
                b.d.getMethod("endConnection", new Class[0]).invoke(b.this.f5022b, new Object[0]);
            } catch (Exception e2) {
                System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e2.getMessage());
                e2.printStackTrace(System.err);
            }
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            try {
                if (name.equals("onInstallReferrerSetupFinished") && objArr != null && (objArr[0] instanceof Integer)) {
                    b(((Integer) objArr[0]).intValue());
                    return null;
                }
                if (!name.equals("onInstallReferrerServiceDisconnected")) {
                    return null;
                }
                a();
                return null;
            } catch (Exception e2) {
                throw new RuntimeException("unexpected invocation exception: " + e2.getMessage());
            }
        }
    }

    static {
        try {
            d = Class.forName("com.android.installreferrer.api.InstallReferrerClient");
            f5021e = Class.forName("com.android.installreferrer.api.InstallReferrerStateListener");
            f = Class.forName("com.android.installreferrer.api.ReferrerDetails");
        } catch (Exception unused) {
            System.err.println("RNInstallReferrerClient exception. 'installreferrer' APIs are unavailable.");
        }
    }

    b(Context context) {
        this.a = context.getSharedPreferences("react-native-device-info", 0);
        Class<?> cls = d;
        if (cls == null || f5021e == null || f == null) {
            return;
        }
        try {
            Object objInvoke = cls.getMethod("newBuilder", Context.class).invoke(null, context);
            this.f5022b = objInvoke.getClass().getMethod("build", new Class[0]).invoke(objInvoke, new Object[0]);
            this.c = Proxy.newProxyInstance(f5021e.getClassLoader(), new Class[]{f5021e}, new C0290b());
            d.getMethod("startConnection", f5021e).invoke(this.f5022b, this.c);
        } catch (Exception e2) {
            System.err.println("RNInstallReferrerClient exception. getInstallReferrer will be unavailable: " + e2.getMessage());
            e2.printStackTrace(System.err);
        }
    }
}
