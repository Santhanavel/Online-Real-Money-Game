package com.RNFetchBlob;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.views.scroll.ReactScrollViewHelper;

/* JADX INFO: compiled from: RNFetchBlobConfig.java */
/* JADX INFO: loaded from: classes.dex */
class b {
    public Boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1975b;
    public String c;
    public ReadableMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f1976e;
    public Boolean f;
    public String g;
    public Boolean h;
    public Boolean i;
    public long j;
    public Boolean k;
    public Boolean l;
    public ReadableArray m;

    b(ReadableMap readableMap) {
        this.f = Boolean.FALSE;
        this.i = Boolean.TRUE;
        this.j = 60000L;
        this.k = Boolean.FALSE;
        this.l = Boolean.TRUE;
        this.m = null;
        if (readableMap == null) {
            return;
        }
        this.a = Boolean.valueOf(readableMap.hasKey("fileCache") ? readableMap.getBoolean("fileCache") : false);
        this.f1975b = readableMap.hasKey("path") ? readableMap.getString("path") : null;
        this.c = readableMap.hasKey("appendExt") ? readableMap.getString("appendExt") : "";
        this.f1976e = Boolean.valueOf(readableMap.hasKey("trusty") ? readableMap.getBoolean("trusty") : false);
        this.f = Boolean.valueOf(readableMap.hasKey("wifiOnly") ? readableMap.getBoolean("wifiOnly") : false);
        if (readableMap.hasKey("addAndroidDownloads")) {
            this.d = readableMap.getMap("addAndroidDownloads");
        }
        if (readableMap.hasKey("binaryContentTypes")) {
            this.m = readableMap.getArray("binaryContentTypes");
        }
        String str = this.f1975b;
        if (str != null && str.toLowerCase().contains("?append=true")) {
            this.i = Boolean.FALSE;
        }
        if (readableMap.hasKey("overwrite")) {
            this.i = Boolean.valueOf(readableMap.getBoolean("overwrite"));
        }
        if (readableMap.hasKey("followRedirect")) {
            this.l = Boolean.valueOf(readableMap.getBoolean("followRedirect"));
        }
        this.g = readableMap.hasKey("key") ? readableMap.getString("key") : null;
        if (readableMap.hasKey("contentType")) {
            readableMap.getString("contentType");
        }
        this.k = Boolean.valueOf(readableMap.hasKey("increment") ? readableMap.getBoolean("increment") : false);
        this.h = Boolean.valueOf(readableMap.hasKey(ReactScrollViewHelper.AUTO) ? readableMap.getBoolean(ReactScrollViewHelper.AUTO) : false);
        if (readableMap.hasKey("timeout")) {
            this.j = readableMap.getInt("timeout");
        }
    }
}
