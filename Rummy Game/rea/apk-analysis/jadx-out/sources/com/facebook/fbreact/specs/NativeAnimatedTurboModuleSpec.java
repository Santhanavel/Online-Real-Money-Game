package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReactModuleWithSpec;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p1.b.i.a.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class NativeAnimatedTurboModuleSpec extends ReactContextBaseJavaModule implements ReactModuleWithSpec, TurboModule {
    public NativeAnimatedTurboModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @ReactMethod
    @a
    public abstract void addAnimatedEventToView(double d, String str, ReadableMap readableMap);

    @ReactMethod
    @a
    public abstract void addListener(String str);

    @ReactMethod
    @a
    public abstract void connectAnimatedNodeToView(double d, double d3);

    @ReactMethod
    @a
    public abstract void connectAnimatedNodes(double d, double d3);

    @ReactMethod
    @a
    public abstract void createAnimatedNode(double d, ReadableMap readableMap);

    @ReactMethod
    @a
    public abstract void disconnectAnimatedNodeFromView(double d, double d3);

    @ReactMethod
    @a
    public abstract void disconnectAnimatedNodes(double d, double d3);

    @ReactMethod
    @a
    public abstract void dropAnimatedNode(double d);

    @ReactMethod
    @a
    public abstract void extractAnimatedNodeOffset(double d);

    @ReactMethod
    @a
    public abstract void finishOperationBatch();

    @ReactMethod
    @a
    public abstract void flattenAnimatedNodeOffset(double d);

    @ReactMethod
    @a
    public abstract void getValue(double d, Callback callback);

    @ReactMethod
    @a
    public abstract void removeAnimatedEventFromView(double d, String str, double d3);

    @ReactMethod
    @a
    public abstract void removeListeners(double d);

    @ReactMethod
    @a
    public abstract void restoreDefaultValues(double d);

    @ReactMethod
    @a
    public abstract void setAnimatedNodeOffset(double d, double d3);

    @ReactMethod
    @a
    public abstract void setAnimatedNodeValue(double d, double d3);

    @ReactMethod
    @a
    public abstract void startAnimatingNode(double d, double d3, ReadableMap readableMap, Callback callback);

    @ReactMethod
    @a
    public abstract void startListeningToAnimatedNodeValue(double d);

    @ReactMethod
    @a
    public abstract void startOperationBatch();

    @ReactMethod
    @a
    public abstract void stopAnimation(double d);

    @ReactMethod
    @a
    public abstract void stopListeningToAnimatedNodeValue(double d);
}
