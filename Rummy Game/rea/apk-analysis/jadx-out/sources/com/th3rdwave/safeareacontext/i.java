package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.o;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import java.util.Map;

/* JADX INFO: compiled from: SerializationUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class i {
    static Map<String, Float> a(a aVar) {
        return com.facebook.react.common.c.g("top", Float.valueOf(o.a(aVar.a)), "right", Float.valueOf(o.a(aVar.f5326b)), "bottom", Float.valueOf(o.a(aVar.c)), "left", Float.valueOf(o.a(aVar.d)));
    }

    static WritableMap b(a aVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("top", o.a(aVar.a));
        writableMapCreateMap.putDouble("right", o.a(aVar.f5326b));
        writableMapCreateMap.putDouble("bottom", o.a(aVar.c));
        writableMapCreateMap.putDouble("left", o.a(aVar.d));
        return writableMapCreateMap;
    }

    static Map<String, Float> c(c cVar) {
        return com.facebook.react.common.c.g("x", Float.valueOf(o.a(cVar.a)), "y", Float.valueOf(o.a(cVar.f5328b)), ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, Float.valueOf(o.a(cVar.c)), ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, Float.valueOf(o.a(cVar.d)));
    }

    static WritableMap d(c cVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", o.a(cVar.a));
        writableMapCreateMap.putDouble("y", o.a(cVar.f5328b));
        writableMapCreateMap.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, o.a(cVar.c));
        writableMapCreateMap.putDouble(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, o.a(cVar.d));
        return writableMapCreateMap;
    }
}
