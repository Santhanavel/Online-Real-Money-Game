package com.facebook.react.fabric;

import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.soloader.SoLoader;
import com.facebook.systrace.Systrace;

/* JADX INFO: compiled from: FabricSoLoader.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static volatile boolean a = false;

    public static void a() {
        if (a) {
            return;
        }
        Systrace.c(0L, "FabricSoLoader.staticInit::load:fabricjni");
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_START);
        SoLoader.j("fabricjni");
        ReactMarker.logMarker(ReactMarkerConstants.LOAD_REACT_NATIVE_SO_FILE_END);
        Systrace.g(0L);
        a = true;
    }
}
