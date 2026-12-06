package com.reactnativehmssdk;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.g0;
import in.juspay.hypersdk.core.Labels;
import java.util.Map;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSSDKViewManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class HMSSDKViewManager extends SimpleViewManager<g> {
    public static final a Companion = new a(null);
    public static final String REACT_CLASS = "HMSView";
    private g0 reactContext;

    /* JADX INFO: compiled from: HMSSDKViewManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    private final Map<String, f> getHms() {
        HMSManager hMSManager;
        g0 g0Var = this.reactContext;
        if (g0Var == null || (hMSManager = (HMSManager) g0Var.getNativeModule(HMSManager.class)) == null) {
            return null;
        }
        return hMSManager.getHmsInstance();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return com.facebook.react.common.c.d("capture", 1);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        com.facebook.react.common.c.b bVarA = com.facebook.react.common.c.a();
        bVarA.b("topChange", com.facebook.react.common.c.d("phasedRegistrationNames", com.facebook.react.common.c.d("bubbled", "onChange")));
        return bVarA.a();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return com.facebook.react.common.c.d("captureFrame", com.facebook.react.common.c.d("registrationName", "onDataReturned"));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @com.facebook.react.uimanager.b1.a(name = Labels.Device.DATA)
    public final void setData(g gVar, ReadableMap readableMap) {
        l.e(gVar, "view");
        l.e(readableMap, Labels.Device.DATA);
        String string = readableMap.getString("trackId");
        String string2 = readableMap.getString("id");
        boolean z = readableMap.getBoolean("mirror");
        Map<String, f> hms = getHms();
        if (hms != null) {
            gVar.c(string2, string, hms, Boolean.valueOf(z));
        }
    }

    @com.facebook.react.uimanager.b1.a(name = "scaleType")
    public final void setScaleType(g gVar, String str) {
        l.e(gVar, "view");
        gVar.d(str);
    }

    @com.facebook.react.uimanager.b1.a(name = "setZOrderMediaOverlay")
    public final void setZOrderMediaOverlay(g gVar, Boolean bool) {
        l.e(gVar, "view");
        gVar.e(bool);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public g createViewInstance(g0 g0Var) {
        l.e(g0Var, "reactContext");
        this.reactContext = g0Var;
        return new g(g0Var);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(g gVar, String str, ReadableArray readableArray) {
        l.e(gVar, "root");
        if (l.a(str, "capture")) {
            gVar.a(readableArray);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(g gVar, int i, ReadableArray readableArray) {
        l.e(gVar, "root");
        if (i == 1) {
            gVar.a(readableArray);
        }
    }
}
