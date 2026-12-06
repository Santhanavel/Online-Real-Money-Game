package com.facebook.react.modules.fresco;

import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: ReactNetworkImageRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends ImageRequest {
    private final ReadableMap x;

    protected a(ImageRequestBuilder imageRequestBuilder, ReadableMap readableMap) {
        super(imageRequestBuilder);
        this.x = readableMap;
    }

    public static a x(ImageRequestBuilder imageRequestBuilder, ReadableMap readableMap) {
        return new a(imageRequestBuilder, readableMap);
    }

    public ReadableMap y() {
        return this.x;
    }
}
