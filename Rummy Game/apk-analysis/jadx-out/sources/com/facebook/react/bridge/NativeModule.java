package com.facebook.react.bridge;

import p1.b.i.a.a;

/* JADX INFO: loaded from: classes2.dex */
@a
public interface NativeModule {

    public interface NativeMethod {
        String getType();

        void invoke(JSInstance jSInstance, ReadableArray readableArray);
    }

    boolean canOverrideExistingModule();

    String getName();

    void initialize();

    void invalidate();

    void onCatalystInstanceDestroy();
}
