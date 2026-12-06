package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.systrace.Systrace;

/* JADX INFO: compiled from: UIImplementationProvider.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class l0 {
    k0 a(ReactApplicationContext reactApplicationContext, w0 w0Var, com.facebook.react.uimanager.events.d dVar, int i) {
        Systrace.c(0L, "UIImplementationProvider.createUIImplementation[3]");
        try {
            return new k0(reactApplicationContext, w0Var, dVar, i);
        } finally {
            Systrace.g(0L);
        }
    }
}
