package com.RNFetchBlob;

import android.net.Uri;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import f2.g;
import in.juspay.hypersdk.core.Labels;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.a0;
import okhttp3.e0;

/* JADX INFO: compiled from: RNFetchBlobBody.java */
/* JADX INFO: loaded from: classes.dex */
class a extends e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InputStream f1972b;
    private ReadableArray d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f1973e;
    private String f;
    private RNFetchBlobReq.RequestType g;
    private a0 h;
    private File i;
    private long c = 0;
    private Boolean j = Boolean.FALSE;

    /* JADX INFO: renamed from: com.RNFetchBlob.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RNFetchBlobBody.java */
    static /* synthetic */ class C0100a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[RNFetchBlobReq.RequestType.values().length];
            a = iArr;
            try {
                iArr[RNFetchBlobReq.RequestType.SingleFile.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[RNFetchBlobReq.RequestType.AsIs.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[RNFetchBlobReq.RequestType.Others.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobBody.java */
    private class b {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f1974b;
        String c;
        public String d;

        b(a aVar, ReadableMap readableMap) {
            if (readableMap.hasKey("name")) {
                this.a = readableMap.getString("name");
            }
            if (readableMap.hasKey("filename")) {
                this.f1974b = readableMap.getString("filename");
            }
            if (readableMap.hasKey("type")) {
                this.c = readableMap.getString("type");
            } else {
                this.c = this.f1974b == null ? "text/plain" : "application/octet-stream";
            }
            if (readableMap.hasKey(Labels.Device.DATA)) {
                this.d = readableMap.getString(Labels.Device.DATA);
            }
        }
    }

    a(String str) {
        this.f1973e = str;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00ae A[PHI: r3 r7
  0x00ae: PHI (r3v3 long) = (r3v1 long), (r3v4 long) binds: [B:30:0x00d5, B:24:0x00ac] A[DONT_GENERATE, DONT_INLINE]
  0x00ae: PHI (r7v6 java.io.InputStream) = (r7v4 java.io.InputStream), (r7v7 java.io.InputStream) binds: [B:30:0x00d5, B:24:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    private ArrayList<b> k() throws IOException {
        int length;
        long length2;
        ArrayList<b> arrayList = new ArrayList<>();
        ReactApplicationContext reactApplicationContext = RNFetchBlob.RCTContext;
        long jAvailable = 0;
        for (int i = 0; i < this.d.size(); i++) {
            b bVar = new b(this, this.d.getMap(i));
            arrayList.add(bVar);
            String str = bVar.d;
            if (str == null) {
                f.a("RNFetchBlob multipart request builder has found a field without `data` property, the field `" + bVar.a + "` will be removed implicitly.");
            } else {
                if (bVar.f1974b == null) {
                    length = str.getBytes().length;
                } else if (str.startsWith("RNFetchBlob-file://")) {
                    String strW = d.w(str.substring(19));
                    if (d.q(strW)) {
                        try {
                            length = reactApplicationContext.getAssets().open(strW.replace("bundle-assets://", "")).available();
                        } catch (IOException e2) {
                            f.a(e2.getLocalizedMessage());
                        }
                    } else {
                        length2 = new File(d.w(strW)).length();
                    }
                    jAvailable += length2;
                } else if (str.startsWith("RNFetchBlob-content://")) {
                    String strSubstring = str.substring(22);
                    InputStream inputStreamOpenInputStream = null;
                    try {
                        try {
                            inputStreamOpenInputStream = reactApplicationContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
                            jAvailable += (long) inputStreamOpenInputStream.available();
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                            }
                        } catch (Throwable th) {
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        f.a("Failed to estimate form data length from content URI:" + strSubstring + ", " + e3.getLocalizedMessage());
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                    }
                } else {
                    length = Base64.decode(str, 0).length;
                }
                length2 = length;
                jAvailable += length2;
            }
        }
        this.c = jAvailable;
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x014a A[PHI: r10
  0x014a: PHI (r10v5 java.io.InputStream) = (r10v4 java.io.InputStream), (r10v6 java.io.InputStream) binds: [B:33:0x016f, B:27:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    private File l() throws IOException {
        String str = "RNFetchBlob-" + this.f1973e;
        File fileCreateTempFile = File.createTempFile("rnfb-form-tmp", "", RNFetchBlob.RCTContext.getCacheDir());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        ArrayList<b> arrayListK = k();
        ReactApplicationContext reactApplicationContext = RNFetchBlob.RCTContext;
        Iterator<b> it = arrayListK.iterator();
        while (it.hasNext()) {
            b next = it.next();
            String str2 = next.d;
            String str3 = next.a;
            if (str3 != null && str2 != null) {
                String str4 = "--" + str + "\r\n";
                Iterator<b> it2 = it;
                if (next.f1974b != null) {
                    fileOutputStream.write(((str4 + "Content-Disposition: form-data; name=\"" + str3 + "\"; filename=\"" + next.f1974b + "\"\r\n") + "Content-Type: " + next.c + "\r\n\r\n").getBytes());
                    if (str2.startsWith("RNFetchBlob-file://")) {
                        String strW = d.w(str2.substring(19));
                        if (d.q(strW)) {
                            try {
                                o(reactApplicationContext.getAssets().open(strW.replace("bundle-assets://", "")), fileOutputStream);
                            } catch (IOException e2) {
                                f.a("Failed to create form data asset :" + strW + ", " + e2.getLocalizedMessage());
                            }
                        } else {
                            File file = new File(d.w(strW));
                            if (file.exists()) {
                                o(new FileInputStream(file), fileOutputStream);
                            } else {
                                f.a("Failed to create form data from path :" + strW + ", file not exists.");
                            }
                        }
                    } else if (str2.startsWith("RNFetchBlob-content://")) {
                        String strSubstring = str2.substring(22);
                        InputStream inputStreamOpenInputStream = null;
                        try {
                            try {
                                inputStreamOpenInputStream = reactApplicationContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
                                o(inputStreamOpenInputStream, fileOutputStream);
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                            } catch (Exception e3) {
                                f.a("Failed to create form data from content URI:" + strSubstring + ", " + e3.getLocalizedMessage());
                                if (inputStreamOpenInputStream != null) {
                                    inputStreamOpenInputStream.close();
                                }
                            }
                        } catch (Throwable th) {
                            if (inputStreamOpenInputStream != null) {
                                inputStreamOpenInputStream.close();
                            }
                            throw th;
                        }
                    } else {
                        fileOutputStream.write(Base64.decode(str2, 0));
                    }
                } else {
                    fileOutputStream.write(((str4 + "Content-Disposition: form-data; name=\"" + str3 + "\"\r\n") + "Content-Type: " + next.c + "\r\n\r\n").getBytes());
                    fileOutputStream.write(next.d.getBytes());
                }
                fileOutputStream.write("\r\n".getBytes());
                it = it2;
            }
        }
        fileOutputStream.write(("--" + str + "--\r\n").getBytes());
        fileOutputStream.flush();
        fileOutputStream.close();
        return fileCreateTempFile;
    }

    private void m(long j) {
        RNFetchBlobProgressConfig rNFetchBlobProgressConfigJ = RNFetchBlobReq.j(this.f1973e);
        if (rNFetchBlobProgressConfigJ != null) {
            long j2 = this.c;
            if (j2 == 0 || !rNFetchBlobProgressConfigJ.a(j / j2)) {
                return;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("taskId", this.f1973e);
            writableMapCreateMap.putString("written", String.valueOf(j));
            writableMapCreateMap.putString("total", String.valueOf(this.c));
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) RNFetchBlob.RCTContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("RNFetchBlobProgress-upload", writableMapCreateMap);
        }
    }

    private InputStream n() throws Exception {
        if (!this.f.startsWith("RNFetchBlob-file://")) {
            if (!this.f.startsWith("RNFetchBlob-content://")) {
                try {
                    return new ByteArrayInputStream(Base64.decode(this.f, 0));
                } catch (Exception e2) {
                    throw new Exception("error when getting request stream: " + e2.getLocalizedMessage());
                }
            }
            String strSubstring = this.f.substring(22);
            try {
                return RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(strSubstring));
            } catch (Exception e3) {
                throw new Exception("error when getting request stream for content URI: " + strSubstring, e3);
            }
        }
        String strW = d.w(this.f.substring(19));
        if (d.q(strW)) {
            try {
                return RNFetchBlob.RCTContext.getAssets().open(strW.replace("bundle-assets://", ""));
            } catch (Exception e4) {
                throw new Exception("error when getting request stream from asset : " + e4.getLocalizedMessage());
            }
        }
        File file = new File(d.w(strW));
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            return new FileInputStream(file);
        } catch (Exception e5) {
            throw new Exception("error when getting request stream: " + e5.getLocalizedMessage());
        }
    }

    private void o(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[10240];
        while (true) {
            int i = inputStream.read(bArr);
            if (i <= 0) {
                inputStream.close();
                return;
            }
            fileOutputStream.write(bArr, 0, i);
        }
    }

    private void p(InputStream inputStream, g gVar) throws IOException {
        byte[] bArr = new byte[10240];
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr, 0, 10240);
            if (i <= 0) {
                inputStream.close();
                return;
            } else {
                gVar.d0(bArr, 0, i);
                j += (long) i;
                m(j);
            }
        }
    }

    @Override // okhttp3.e0
    public long a() {
        if (this.j.booleanValue()) {
            return -1L;
        }
        return this.c;
    }

    @Override // okhttp3.e0
    public a0 b() {
        return this.h;
    }

    @Override // okhttp3.e0
    public void h(g gVar) {
        try {
            p(this.f1972b, gVar);
        } catch (Exception e2) {
            f.a(e2.getLocalizedMessage());
            e2.printStackTrace();
        }
    }

    a i(boolean z) {
        this.j = Boolean.valueOf(z);
        return this;
    }

    boolean j() {
        try {
            if (this.i == null || !this.i.exists()) {
                return true;
            }
            this.i.delete();
            return true;
        } catch (Exception e2) {
            f.a(e2.getLocalizedMessage());
            return false;
        }
    }

    a q(ReadableArray readableArray) {
        this.d = readableArray;
        try {
            this.i = l();
            this.f1972b = new FileInputStream(this.i);
            this.c = this.i.length();
        } catch (Exception e2) {
            e2.printStackTrace();
            f.a("RNFetchBlob failed to create request multipart body :" + e2.getLocalizedMessage());
        }
        return this;
    }

    a r(String str) {
        this.f = str;
        if (str == null) {
            this.f = "";
            this.g = RNFetchBlobReq.RequestType.AsIs;
        }
        try {
            int i = C0100a.a[this.g.ordinal()];
            if (i == 1) {
                InputStream inputStreamN = n();
                this.f1972b = inputStreamN;
                this.c = inputStreamN.available();
            } else if (i == 2) {
                this.c = this.f.getBytes().length;
                this.f1972b = new ByteArrayInputStream(this.f.getBytes());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            f.a("RNFetchBlob failed to create single content request body :" + e2.getLocalizedMessage() + "\r\n");
        }
        return this;
    }

    a s(a0 a0Var) {
        this.h = a0Var;
        return this;
    }

    a t(RNFetchBlobReq.RequestType requestType) {
        this.g = requestType;
        return this;
    }
}
