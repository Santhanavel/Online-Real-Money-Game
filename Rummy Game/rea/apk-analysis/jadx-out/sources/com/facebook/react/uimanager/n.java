package com.facebook.react.uimanager;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.views.text.ReactBaseTextShadowNode;

/* JADX INFO: compiled from: OnLayoutEvent.java */
/* JADX INFO: loaded from: classes2.dex */
public class n extends com.facebook.react.uimanager.events.c<n> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final androidx.core.util.f<n> f3166e = new androidx.core.util.f<>(20);
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3167b;
    private int c;
    private int d;

    private n() {
    }

    @Deprecated
    public static n b(int i, int i2, int i3, int i4, int i5) {
        return c(-1, i, i2, i3, i4, i5);
    }

    public static n c(int i, int i2, int i3, int i4, int i5, int i6) {
        n nVarB = f3166e.b();
        if (nVarB == null) {
            nVarB = new n();
        }
        nVarB.a(i, i2, i3, i4, i5, i6);
        return nVarB;
    }

    protected void a(int i, int i2, int i3, int i4, int i5, int i6) {
        super.init(i, i2);
        this.a = i3;
        this.f3167b = i4;
        this.c = i5;
        this.d = i6;
    }

    @Override // com.facebook.react.uimanager.events.c
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", o.a(this.a));
        writableMapCreateMap.putDouble("y", o.a(this.f3167b));
        writableMapCreateMap.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, o.a(this.c));
        writableMapCreateMap.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, o.a(this.d));
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("layout", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", getViewTag());
        return writableMapCreateMap2;
    }

    @Override // com.facebook.react.uimanager.events.c
    public String getEventName() {
        return "topLayout";
    }

    @Override // com.facebook.react.uimanager.events.c
    public void onDispose() {
        f3166e.a(this);
    }
}
