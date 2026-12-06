package com.facebook.react.uimanager;

/* JADX INFO: compiled from: YogaNodePool.java */
/* JADX INFO: loaded from: classes2.dex */
public class a1 {
    private static final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.facebook.react.common.a<com.facebook.yoga.i> f3127b;

    public static com.facebook.react.common.a<com.facebook.yoga.i> a() {
        com.facebook.react.common.a<com.facebook.yoga.i> aVar;
        com.facebook.react.common.a<com.facebook.yoga.i> aVar2 = f3127b;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (a) {
            if (f3127b == null) {
                f3127b = new com.facebook.react.common.a<>(1024);
            }
            aVar = f3127b;
        }
        return aVar;
    }
}
