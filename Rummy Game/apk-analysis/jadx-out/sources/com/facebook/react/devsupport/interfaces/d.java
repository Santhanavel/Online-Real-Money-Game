package com.facebook.react.devsupport.interfaces;

import android.view.View;
import com.facebook.react.bridge.NativeModuleCallExceptionHandler;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;

/* JADX INFO: compiled from: DevSupportManager.java */
/* JADX INFO: loaded from: classes2.dex */
public interface d extends NativeModuleCallExceptionHandler {
    void a(boolean z);

    String b();

    View c(String str);

    void d();

    boolean e();

    void f(boolean z);

    void g();

    void h(ReactContext reactContext);

    void i();

    void j(String str, ReadableArray readableArray, int i);

    void k(boolean z);

    String l();

    void m(String str, b bVar);

    void n(View view);

    void o(boolean z);

    com.facebook.react.modules.debug.c.a p();

    void q();

    void r();

    boolean s();

    void t();

    void u(ReactContext reactContext);

    void v(String str, ReadableArray readableArray, int i);

    void w(e eVar);

    void x(String str, c cVar);
}
