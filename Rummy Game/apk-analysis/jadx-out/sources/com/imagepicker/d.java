package com.imagepicker;

import android.text.TextUtils;
import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Boolean f5016b;
    Boolean c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f5017e;
    int f;
    int g;
    Boolean h;
    int i;
    Boolean j;
    String k;

    d(ReadableMap readableMap) {
        this.d = 1;
        this.j = Boolean.FALSE;
        this.k = readableMap.getString("mediaType");
        this.a = readableMap.getInt("selectionLimit");
        this.f5016b = Boolean.valueOf(readableMap.getBoolean("includeBase64"));
        this.c = Boolean.valueOf(readableMap.getBoolean("includeExtra"));
        String string = readableMap.getString("videoQuality");
        if (!TextUtils.isEmpty(string) && !string.toLowerCase().equals("high")) {
            this.d = 0;
        }
        if (readableMap.getString("cameraType").equals("front")) {
            this.j = Boolean.TRUE;
        }
        this.f5017e = (int) (readableMap.getDouble("quality") * 100.0d);
        this.g = readableMap.getInt("maxHeight");
        this.f = readableMap.getInt("maxWidth");
        this.h = Boolean.valueOf(readableMap.getBoolean("saveToPhotos"));
        this.i = readableMap.getInt("durationLimit");
    }
}
