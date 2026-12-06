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
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.a0;
import okhttp3.g0;

/* JADX INFO: compiled from: RNFetchBlobFileResp.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f1982b;
    g0 c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ReactApplicationContext f1983e;
    FileOutputStream f;
    long d = 0;
    boolean g = false;

    /* JADX INFO: renamed from: com.RNFetchBlob.g.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNFetchBlobFileResp.java */
    private class C0102b implements c0 {
        private C0102b() {
        }

        private void a(String str, long j, long j2) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("taskId", str);
            writableMapCreateMap.putString("written", String.valueOf(j));
            writableMapCreateMap.putString("total", String.valueOf(j2));
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) b.this.f1983e.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobProgress", writableMapCreateMap);
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            b.this.f.close();
        }

        @Override // f2.c0
        public d0 j() {
            return null;
        }

        @Override // f2.c0
        public long u0(f fVar, long j) throws IOException {
            int i = (int) j;
            try {
                byte[] bArr = new byte[i];
                long j2 = b.this.c.a().read(bArr, 0, i);
                b.this.d += j2 > 0 ? j2 : 0L;
                if (j2 > 0) {
                    b.this.f.write(bArr, 0, (int) j2);
                } else if (b.this.f() == -1 && j2 == -1) {
                    b.this.g = true;
                }
                RNFetchBlobProgressConfig rNFetchBlobProgressConfigI = RNFetchBlobReq.i(b.this.f1982b);
                if (b.this.f() != 0) {
                    float f = b.this.f() != -1 ? b.this.d / b.this.f() : b.this.g ? 1.0f : 0.0f;
                    if (rNFetchBlobProgressConfigI != null && rNFetchBlobProgressConfigI.a(f)) {
                        if (b.this.f() != -1) {
                            a(b.this.f1982b, b.this.d, b.this.f());
                        } else if (b.this.g) {
                            a(b.this.f1982b, b.this.d, b.this.d);
                        } else {
                            a(b.this.f1982b, 0L, b.this.f());
                        }
                    }
                }
                return j2;
            } catch (Exception unused) {
                return -1L;
            }
        }
    }

    public b(ReactApplicationContext reactApplicationContext, String str, g0 g0Var, String str2, boolean z) throws IOException {
        this.f1983e = reactApplicationContext;
        this.f1982b = str;
        this.c = g0Var;
        if (str2 != null) {
            boolean z2 = !z;
            String strReplace = str2.replace("?append=true", "");
            File file = new File(strReplace);
            File parentFile = file.getParentFile();
            if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
                if (!file.exists()) {
                    file.createNewFile();
                }
                this.f = new FileOutputStream(new File(strReplace), z2);
            } else {
                throw new IllegalStateException("Couldn't create dir: " + parentFile);
            }
        }
    }

    @Override // okhttp3.g0
    public long f() {
        return this.c.f();
    }

    @Override // okhttp3.g0
    public a0 g() {
        return this.c.g();
    }

    @Override // okhttp3.g0
    public h m() {
        return q.d(new C0102b());
    }

    public boolean s() {
        return this.d == f() || (f() == -1 && this.g);
    }
}
