package com.RNFetchBlob.g;

import com.RNFetchBlob.RNFetchBlobProgressConfig;
import com.RNFetchBlob.RNFetchBlobReq;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import f2.c0;
import f2.d0;
import f2.f;
import f2.h;
import f2.q;
import java.io.IOException;
import java.nio.charset.Charset;
import okhttp3.a0;
import okhttp3.g0;

/* JADX INFO: compiled from: RNFetchBlobDefaultResp.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f1979b;
    ReactApplicationContext c;
    g0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f1980e;

    /* JADX INFO: renamed from: com.RNFetchBlob.g.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNFetchBlobDefaultResp.java */
    private class C0101a implements c0 {
        h a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f1981b = 0;

        C0101a(h hVar) {
            this.a = hVar;
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // f2.c0
        public d0 j() {
            return null;
        }

        @Override // f2.c0
        public long u0(f fVar, long j) throws IOException {
            long jU0 = this.a.u0(fVar, j);
            this.f1981b += jU0 > 0 ? jU0 : 0L;
            RNFetchBlobProgressConfig rNFetchBlobProgressConfigI = RNFetchBlobReq.i(a.this.f1979b);
            long jF = a.this.f();
            if (rNFetchBlobProgressConfigI != null && jF != 0 && rNFetchBlobProgressConfigI.a(this.f1981b / a.this.f())) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putString("taskId", a.this.f1979b);
                writableMapCreateMap.putString("written", String.valueOf(this.f1981b));
                writableMapCreateMap.putString("total", String.valueOf(a.this.f()));
                if (a.this.f1980e) {
                    writableMapCreateMap.putString("chunk", fVar.c0(Charset.defaultCharset()));
                } else {
                    writableMapCreateMap.putString("chunk", "");
                }
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) a.this.c.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobProgress", writableMapCreateMap);
            }
            return jU0;
        }
    }

    public a(ReactApplicationContext reactApplicationContext, String str, g0 g0Var, boolean z) {
        this.f1980e = false;
        this.c = reactApplicationContext;
        this.f1979b = str;
        this.d = g0Var;
        this.f1980e = z;
    }

    @Override // okhttp3.g0
    public long f() {
        return this.d.f();
    }

    @Override // okhttp3.g0
    public a0 g() {
        return this.d.g();
    }

    @Override // okhttp3.g0
    public h m() {
        return q.d(new C0101a(this.d.m()));
    }
}
