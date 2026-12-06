package com.dylanvann.fastimage;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.j.j;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.g0;
import com.facebook.react.views.text.ReactBaseTextShadowNode;

/* JADX INFO: loaded from: classes.dex */
public class FastImageRequestListener implements f<Drawable> {
    static final String REACT_ON_ERROR_EVENT = "onFastImageError";
    static final String REACT_ON_LOAD_END_EVENT = "onFastImageLoadEnd";
    static final String REACT_ON_LOAD_EVENT = "onFastImageLoad";
    private String key;

    FastImageRequestListener(String str) {
        this.key = str;
    }

    private static WritableMap mapFromResource(Drawable drawable) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_WIDTH, drawable.getIntrinsicWidth());
        writableNativeMap.putInt(ReactBaseTextShadowNode.PROP_SHADOW_OFFSET_HEIGHT, drawable.getIntrinsicHeight());
        return writableNativeMap;
    }

    @Override // com.bumptech.glide.request.f
    public boolean onLoadFailed(GlideException glideException, Object obj, j<Drawable> jVar, boolean z) {
        FastImageOkHttpProgressGlideModule.forget(this.key);
        if (!(jVar instanceof com.bumptech.glide.request.j.f)) {
            return false;
        }
        b bVar = (b) ((com.bumptech.glide.request.j.f) jVar).i();
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) ((g0) bVar.getContext()).getJSModule(RCTEventEmitter.class);
        int id = bVar.getId();
        rCTEventEmitter.receiveEvent(id, REACT_ON_ERROR_EVENT, new WritableNativeMap());
        rCTEventEmitter.receiveEvent(id, REACT_ON_LOAD_END_EVENT, new WritableNativeMap());
        return false;
    }

    @Override // com.bumptech.glide.request.f
    public boolean onResourceReady(Drawable drawable, Object obj, j<Drawable> jVar, DataSource dataSource, boolean z) {
        if (!(jVar instanceof com.bumptech.glide.request.j.f)) {
            return false;
        }
        b bVar = (b) ((com.bumptech.glide.request.j.f) jVar).i();
        RCTEventEmitter rCTEventEmitter = (RCTEventEmitter) ((g0) bVar.getContext()).getJSModule(RCTEventEmitter.class);
        int id = bVar.getId();
        rCTEventEmitter.receiveEvent(id, REACT_ON_LOAD_EVENT, mapFromResource(drawable));
        rCTEventEmitter.receiveEvent(id, REACT_ON_LOAD_END_EVENT, new WritableNativeMap());
        return false;
    }
}
