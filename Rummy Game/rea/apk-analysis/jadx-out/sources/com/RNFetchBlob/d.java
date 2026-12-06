package com.RNFetchBlob;

import android.content.res.AssetFileDescriptor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.Base64;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import in.juspay.hypersdk.core.Labels;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: RNFetchBlobFS.java */
/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static HashMap<String, d> f1977e = new HashMap<>();
    private ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceEventManagerModule.RCTDeviceEventEmitter f1978b;
    private String c = "base64";
    private OutputStream d = null;

    /* JADX INFO: compiled from: RNFetchBlobFS.java */
    static class a extends AsyncTask<String, Integer, Integer> {
        final /* synthetic */ Callback a;

        a(Callback callback) {
            this.a = callback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(String... strArr) {
            WritableArray writableArrayCreateArray = Arguments.createArray();
            if (strArr[0] == null) {
                this.a.invoke("the path specified for lstat is either `null` or `undefined`.");
                return 0;
            }
            File file = new File(strArr[0]);
            if (!file.exists()) {
                this.a.invoke("failed to lstat path `" + strArr[0] + "` because it does not exist or it is not a folder");
                return 0;
            }
            if (file.isDirectory()) {
                for (String str : file.list()) {
                    writableArrayCreateArray.pushMap(d.D(file.getPath() + "/" + str));
                }
            } else {
                writableArrayCreateArray.pushMap(d.D(file.getAbsolutePath()));
            }
            this.a.invoke(null, writableArrayCreateArray);
            return 0;
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobFS.java */
    class b implements MediaScannerConnection.OnScanCompletedListener {
        final /* synthetic */ Callback a;

        b(d dVar, Callback callback) {
            this.a = callback;
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String str, Uri uri) {
            this.a.invoke(null, Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: RNFetchBlobFS.java */
    static class c extends AsyncTask<ReadableArray, Integer, Integer> {
        final /* synthetic */ Callback a;

        c(Callback callback) {
            this.a = callback;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer doInBackground(ReadableArray... readableArrayArr) {
            try {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < readableArrayArr[0].size(); i++) {
                    String string = readableArrayArr[0].getString(i);
                    File file = new File(string);
                    if (file.exists() && !file.delete()) {
                        arrayList.add(string);
                    }
                }
                if (arrayList.isEmpty()) {
                    this.a.invoke(null, Boolean.TRUE);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to delete: ");
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb.append((String) it.next());
                        sb.append(", ");
                    }
                    this.a.invoke(sb.toString());
                }
            } catch (Exception e2) {
                this.a.invoke(e2.getLocalizedMessage());
            }
            return Integer.valueOf(readableArrayArr[0].size());
        }
    }

    d(ReactApplicationContext reactApplicationContext) {
        this.a = reactApplicationContext;
        this.f1978b = (DeviceEventManagerModule.RCTDeviceEventEmitter) reactApplicationContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class);
    }

    static void B(String str, String str2, int i, int i2, String str3, Promise promise) {
        try {
            String strW = w(str);
            File file = new File(strW);
            if (file.isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + strW + "' is a directory");
                return;
            }
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + strW + "'");
                return;
            }
            int length = (int) file.length();
            int iMin = Math.min(length, i2) - i;
            FileInputStream fileInputStream = new FileInputStream(new File(strW));
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
            int iSkip = (int) fileInputStream.skip(i);
            if (iSkip != i) {
                promise.reject("EUNSPECIFIED", "Skipped " + iSkip + " instead of the specified " + i + " bytes, size is " + length);
                return;
            }
            byte[] bArr = new byte[10240];
            int i3 = 0;
            while (i3 < iMin) {
                int i4 = fileInputStream.read(bArr, 0, 10240);
                int i5 = iMin - i3;
                if (i4 <= 0) {
                    break;
                }
                fileOutputStream.write(bArr, 0, Math.min(i5, i4));
                i3 += i4;
            }
            fileInputStream.close();
            fileOutputStream.flush();
            fileOutputStream.close();
            promise.resolve(str2);
        } catch (Exception e2) {
            e2.printStackTrace();
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    static void C(String str, Callback callback) {
        try {
            String strW = w(str);
            WritableMap writableMapD = D(strW);
            if (writableMapD == null) {
                callback.invoke("failed to stat path `" + strW + "` because it does not exist or it is not a folder", null);
            } else {
                callback.invoke(null, writableMapD);
            }
        } catch (Exception e2) {
            callback.invoke(e2.getLocalizedMessage());
        }
    }

    static WritableMap D(String str) {
        try {
            String strW = w(str);
            WritableMap writableMapCreateMap = Arguments.createMap();
            if (q(strW)) {
                String strReplace = strW.replace("bundle-assets://", "");
                AssetFileDescriptor assetFileDescriptorOpenFd = RNFetchBlob.RCTContext.getAssets().openFd(strReplace);
                writableMapCreateMap.putString("filename", strReplace);
                writableMapCreateMap.putString("path", strW);
                writableMapCreateMap.putString("type", "asset");
                writableMapCreateMap.putString("size", String.valueOf(assetFileDescriptorOpenFd.getLength()));
                writableMapCreateMap.putInt("lastModified", 0);
            } else {
                File file = new File(strW);
                if (!file.exists()) {
                    return null;
                }
                writableMapCreateMap.putString("filename", file.getName());
                writableMapCreateMap.putString("path", file.getPath());
                writableMapCreateMap.putString("type", file.isDirectory() ? "directory" : "file");
                writableMapCreateMap.putString("size", String.valueOf(file.length()));
                writableMapCreateMap.putString("lastModified", String.valueOf(file.lastModified()));
            }
            return writableMapCreateMap;
        } catch (Exception unused) {
            return null;
        }
    }

    private static byte[] E(String str, String str2) {
        if (str2.equalsIgnoreCase("ascii")) {
            return str.getBytes(Charset.forName("US-ASCII"));
        }
        if (str2.toLowerCase().contains("base64")) {
            return Base64.decode(str, 2);
        }
        return str2.equalsIgnoreCase("utf8") ? str.getBytes(Charset.forName("UTF-8")) : str.getBytes(Charset.forName("US-ASCII"));
    }

    static void F(String str, Callback callback) {
        try {
            e(new File(w(str)));
            callback.invoke(null, Boolean.TRUE);
        } catch (Exception e2) {
            callback.invoke(e2.getLocalizedMessage(), Boolean.FALSE);
        }
    }

    static void G(String str, ReadableArray readableArray, Callback callback) {
        try {
            OutputStream outputStream = f1977e.get(str).d;
            byte[] bArr = new byte[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                bArr[i] = (byte) readableArray.getInt(i);
            }
            outputStream.write(bArr);
            callback.invoke(new Object[0]);
        } catch (Exception e2) {
            callback.invoke(e2.getLocalizedMessage());
        }
    }

    static void H(String str, String str2, Callback callback) {
        d dVar = f1977e.get(str);
        try {
            dVar.d.write(E(str2, dVar.c));
            callback.invoke(new Object[0]);
        } catch (Exception e2) {
            callback.invoke(e2.getLocalizedMessage());
        }
    }

    static void I(String str, ReadableArray readableArray, boolean z, Promise promise) {
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    promise.reject("ENOTDIR", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file, z);
            try {
                byte[] bArr = new byte[readableArray.size()];
                for (int i = 0; i < readableArray.size(); i++) {
                    bArr[i] = (byte) readableArray.getInt(i);
                }
                fileOutputStream.write(bArr);
                fileOutputStream.close();
                promise.resolve(Integer.valueOf(readableArray.size()));
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (FileNotFoundException unused) {
            promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
        } catch (Exception e2) {
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    static void J(String str, String str2, String str3, boolean z, Promise promise) {
        int length;
        FileOutputStream fileOutputStream;
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    promise.reject("EUNSPECIFIED", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            if (str2.equalsIgnoreCase("uri")) {
                String strW = w(str3);
                File file2 = new File(strW);
                if (!file2.exists()) {
                    promise.reject("ENOENT", "No such file '" + str + "' ('" + strW + "')");
                    return;
                }
                byte[] bArr = new byte[10240];
                FileInputStream fileInputStream = null;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                    try {
                        fileOutputStream = new FileOutputStream(file, z);
                        length = 0;
                        while (true) {
                            try {
                                int i = fileInputStream2.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                length += i;
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                throw th;
                            }
                        }
                        fileInputStream2.close();
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = null;
                }
            } else {
                byte[] bArrE = E(str3, str2);
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, z);
                try {
                    fileOutputStream2.write(bArrE);
                    length = bArrE.length;
                    fileOutputStream2.close();
                } catch (Throwable th4) {
                    fileOutputStream2.close();
                    throw th4;
                }
            }
            promise.resolve(Integer.valueOf(length));
        } catch (FileNotFoundException unused) {
            promise.reject("ENOENT", "File '" + str + "' does not exist and could not be created, or it is a directory");
        } catch (Exception e2) {
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    static void a(String str, Callback callback) {
        try {
            OutputStream outputStream = f1977e.get(str).d;
            f1977e.remove(str);
            outputStream.close();
            callback.invoke(new Object[0]);
        } catch (Exception e2) {
            callback.invoke(e2.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[Catch: Exception -> 0x00c6, TRY_LEAVE, TryCatch #6 {Exception -> 0x00c6, blocks: (B:44:0x00c2, B:48:0x00ca), top: B:71:0x00c2 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00fc A[Catch: Exception -> 0x00f8, TRY_LEAVE, TryCatch #4 {Exception -> 0x00f8, blocks: (B:57:0x00f4, B:61:0x00fc), top: B:69:0x00f4 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static void b(String str, String str2, Callback callback) {
        FileOutputStream fileOutputStream;
        String str3;
        String strW = w(str);
        InputStream inputStream = null;
        try {
            if (!r(strW)) {
                callback.invoke("Source file at path`" + strW + "` does not exist");
                return;
            }
            if (!new File(str2).exists() && !new File(str2).createNewFile()) {
                callback.invoke("Destination file at '" + str2 + "' already exists");
                return;
            }
            InputStream inputStreamP = p(strW);
            try {
                fileOutputStream = new FileOutputStream(str2);
                try {
                    byte[] bArr = new byte[10240];
                    while (true) {
                        int i = inputStreamP.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    if (inputStreamP != null) {
                        try {
                            inputStreamP.close();
                        } catch (Exception e2) {
                            str3 = "" + e2.getLocalizedMessage();
                        }
                    }
                    fileOutputStream.close();
                    str3 = "";
                } catch (Exception e3) {
                    e = e3;
                    inputStream = inputStreamP;
                    e = e;
                    try {
                        str3 = "" + e.getLocalizedMessage();
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Exception e4) {
                                str3 = str3 + e4.getLocalizedMessage();
                            }
                        } else if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                            } catch (Exception e5) {
                                String str4 = "" + e5.getLocalizedMessage();
                                throw th;
                            }
                        } else if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    inputStream = inputStreamP;
                    th = th;
                    if (inputStream != null) {
                        inputStream.close();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } else if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            if (str3 != "") {
                callback.invoke(str3);
            } else {
                callback.invoke(new Object[0]);
            }
        } catch (Exception e7) {
            e = e7;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    static void c(String str, String str2, String str3, Promise promise) {
        try {
            File file = new File(str);
            boolean zCreateNewFile = file.createNewFile();
            if (str3.equals("uri")) {
                File file2 = new File(str2.replace("RNFetchBlob-file://", ""));
                if (!file2.exists()) {
                    promise.reject("ENOENT", "Source file : " + str2 + " does not exist");
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(file2);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[10240];
                for (int i = fileInputStream.read(bArr); i > 0; i = fileInputStream.read(bArr)) {
                    fileOutputStream.write(bArr, 0, i);
                }
                fileInputStream.close();
                fileOutputStream.close();
            } else {
                if (!zCreateNewFile) {
                    promise.reject("EEXIST", "File `" + str + "` already exists");
                    return;
                }
                new FileOutputStream(file).write(E(str2, str3));
            }
            promise.resolve(str);
        } catch (Exception e2) {
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    static void d(String str, ReadableArray readableArray, Promise promise) {
        try {
            File file = new File(str);
            if (!file.createNewFile()) {
                promise.reject("EEXIST", "File at path `" + str + "` already exists");
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[readableArray.size()];
            for (int i = 0; i < readableArray.size(); i++) {
                bArr[i] = (byte) readableArray.getInt(i);
            }
            fileOutputStream.write(bArr);
            promise.resolve(str);
        } catch (Exception e2) {
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    private static void e(File file) throws IOException {
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                throw new NullPointerException("Received null trying to list files of directory '" + file + "'");
            }
            for (File file2 : fileArrListFiles) {
                e(file2);
            }
        }
        if (file.delete()) {
            return;
        }
        throw new IOException("Failed to delete '" + file + "'");
    }

    static void f(Callback callback) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (Build.VERSION.SDK_INT >= 18) {
            writableMapCreateMap.putString("internal_free", String.valueOf(statFs.getFreeBytes()));
            writableMapCreateMap.putString("internal_total", String.valueOf(statFs.getTotalBytes()));
            StatFs statFs2 = new StatFs(Environment.getExternalStorageDirectory().getPath());
            writableMapCreateMap.putString("external_free", String.valueOf(statFs2.getFreeBytes()));
            writableMapCreateMap.putString("external_total", String.valueOf(statFs2.getTotalBytes()));
        }
        callback.invoke(null, writableMapCreateMap);
    }

    private void g(String str, String str2, WritableArray writableArray) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putArray("detail", writableArray);
        this.f1978b.emit(str, writableMapCreateMap);
    }

    private void h(String str, String str2, String str3) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putString("detail", str3);
        this.f1978b.emit(str, writableMapCreateMap);
    }

    private void i(String str, String str2, String str3, String str4) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("event", str2);
        writableMapCreateMap.putString("code", str3);
        writableMapCreateMap.putString("detail", str4);
        this.f1978b.emit(str, writableMapCreateMap);
    }

    static void j(String str, Callback callback) {
        if (q(str)) {
            try {
                RNFetchBlob.RCTContext.getAssets().openFd(str.replace("bundle-assets://", ""));
                callback.invoke(Boolean.TRUE, Boolean.FALSE);
                return;
            } catch (IOException unused) {
                Boolean bool = Boolean.FALSE;
                callback.invoke(bool, bool);
                return;
            }
        }
        String strW = w(str);
        if (strW != null) {
            callback.invoke(Boolean.valueOf(new File(strW).exists()), Boolean.valueOf(new File(strW).isDirectory()));
        } else {
            Boolean bool2 = Boolean.FALSE;
            callback.invoke(bool2, bool2);
        }
    }

    public static void k(ReactApplicationContext reactApplicationContext, Promise promise) {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            promise.reject("RNFetchBlob.getSDCardApplicationDir", "External storage not mounted");
            return;
        }
        try {
            promise.resolve(reactApplicationContext.getExternalFilesDir(null).getParentFile().getAbsolutePath());
        } catch (Exception e2) {
            promise.reject("RNFetchBlob.getSDCardApplicationDir", e2.getLocalizedMessage());
        }
    }

    public static void l(Promise promise) {
        if (Environment.getExternalStorageState().equals("mounted")) {
            promise.resolve(Environment.getExternalStorageDirectory().getAbsolutePath());
        } else {
            promise.reject("RNFetchBlob.getSDCardDir", "External storage not mounted");
        }
    }

    static Map<String, Object> m(ReactApplicationContext reactApplicationContext) {
        HashMap map = new HashMap();
        map.put("DocumentDir", reactApplicationContext.getFilesDir().getAbsolutePath());
        map.put("CacheDir", reactApplicationContext.getCacheDir().getAbsolutePath());
        map.put("DCIMDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath());
        map.put("PictureDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).getAbsolutePath());
        map.put("MusicDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC).getAbsolutePath());
        map.put("DownloadDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
        map.put("MovieDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).getAbsolutePath());
        map.put("RingtoneDir", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_RINGTONES).getAbsolutePath());
        if (Environment.getExternalStorageState().equals("mounted")) {
            map.put("SDCardDir", Environment.getExternalStorageDirectory().getAbsolutePath());
            File externalFilesDir = reactApplicationContext.getExternalFilesDir(null);
            if (externalFilesDir != null) {
                map.put("SDCardApplicationDir", externalFilesDir.getParentFile().getAbsolutePath());
            } else {
                map.put("SDCardApplicationDir", "");
            }
        }
        map.put("MainBundleDir", reactApplicationContext.getApplicationInfo().dataDir);
        return map;
    }

    static String n(String str) {
        return RNFetchBlob.RCTContext.getFilesDir() + "/RNFetchBlobTmp_" + str;
    }

    static void o(String str, String str2, Promise promise) {
        try {
            HashMap map = new HashMap();
            map.put("md5", "MD5");
            map.put("sha1", "SHA-1");
            map.put("sha224", "SHA-224");
            map.put("sha256", "SHA-256");
            map.put("sha384", "SHA-384");
            map.put("sha512", "SHA-512");
            if (!map.containsKey(str2)) {
                promise.reject("EINVAL", "Invalid algorithm '" + str2 + "', must be one of md5, sha1, sha224, sha256, sha384, sha512");
                return;
            }
            File file = new File(str);
            if (file.isDirectory()) {
                promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory");
                return;
            }
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + str + "'");
                return;
            }
            MessageDigest messageDigest = MessageDigest.getInstance((String) map.get(str2));
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[1048576];
            if (file.length() != 0) {
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    } else {
                        messageDigest.update(bArr, 0, i);
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            for (byte b2 : messageDigest.digest()) {
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            }
            promise.resolve(sb.toString());
        } catch (Exception e2) {
            e2.printStackTrace();
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    private static InputStream p(String str) throws IOException {
        return str.startsWith("bundle-assets://") ? RNFetchBlob.RCTContext.getAssets().open(str.replace("bundle-assets://", "")) : new FileInputStream(new File(str));
    }

    static boolean q(String str) {
        return str != null && str.startsWith("bundle-assets://");
    }

    private static boolean r(String str) {
        if (!str.startsWith("bundle-assets://")) {
            return new File(str).exists();
        }
        try {
            RNFetchBlob.RCTContext.getAssets().open(str.replace("bundle-assets://", ""));
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    static void s(String str, Promise promise) {
        try {
            String strW = w(str);
            File file = new File(strW);
            if (!file.exists()) {
                promise.reject("ENOENT", "No such file '" + strW + "'");
                return;
            }
            if (!file.isDirectory()) {
                promise.reject("ENOTDIR", "Not a directory '" + strW + "'");
                return;
            }
            String[] list = new File(strW).list();
            WritableArray writableArrayCreateArray = Arguments.createArray();
            for (String str2 : list) {
                writableArrayCreateArray.pushString(str2);
            }
            promise.resolve(writableArrayCreateArray);
        } catch (Exception e2) {
            e2.printStackTrace();
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    static void t(String str, Callback callback) {
        new a(callback).execute(w(str));
    }

    static void u(String str, Promise promise) {
        File file = new File(str);
        if (file.exists()) {
            StringBuilder sb = new StringBuilder();
            sb.append(file.isDirectory() ? "Folder" : "File");
            sb.append(" '");
            sb.append(str);
            sb.append("' already exists");
            promise.reject("EEXIST", sb.toString());
            return;
        }
        try {
            if (file.mkdirs()) {
                promise.resolve(Boolean.TRUE);
                return;
            }
            promise.reject("EUNSPECIFIED", "mkdir failed to create some or all directories in '" + str + "'");
        } catch (Exception e2) {
            promise.reject("EUNSPECIFIED", e2.getLocalizedMessage());
        }
    }

    static void v(String str, String str2, Callback callback) {
        File file = new File(str);
        if (!file.exists()) {
            callback.invoke("Source file at path `" + str + "` does not exist");
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            FileOutputStream fileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i == -1) {
                    fileInputStream.close();
                    fileOutputStream.flush();
                    file.delete();
                    callback.invoke(new Object[0]);
                    return;
                }
                fileOutputStream.write(bArr, 0, i);
            }
        } catch (FileNotFoundException unused) {
            callback.invoke("Source file not found.");
        } catch (Exception e2) {
            callback.invoke(e2.toString());
        }
    }

    static String w(String str) {
        if (str == null) {
            return null;
        }
        if (!str.matches("\\w+\\:.*")) {
            return str;
        }
        if (str.startsWith("file://")) {
            return str.replace("file://", "");
        }
        return str.startsWith("bundle-assets://") ? str : com.RNFetchBlob.Utils.a.c(RNFetchBlob.RCTContext, Uri.parse(str));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x003f A[Catch: Exception -> 0x00ff, FileNotFoundException -> 0x0108, TryCatch #2 {FileNotFoundException -> 0x0108, Exception -> 0x00ff, blocks: (B:7:0x000e, B:9:0x0014, B:14:0x0076, B:16:0x0093, B:35:0x00d1, B:36:0x00db, B:37:0x00e4, B:39:0x00eb, B:40:0x00f3, B:41:0x00f7, B:23:0x00ae, B:26:0x00b8, B:29:0x00c2, B:11:0x003f, B:12:0x005b), top: B:51:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:12:0x005b A[Catch: Exception -> 0x00ff, FileNotFoundException -> 0x0108, TryCatch #2 {FileNotFoundException -> 0x0108, Exception -> 0x00ff, blocks: (B:7:0x000e, B:9:0x0014, B:14:0x0076, B:16:0x0093, B:35:0x00d1, B:36:0x00db, B:37:0x00e4, B:39:0x00eb, B:40:0x00f3, B:41:0x00f7, B:23:0x00ae, B:26:0x00b8, B:29:0x00c2, B:11:0x003f, B:12:0x005b), top: B:51:0x000e }] */
    static void x(String str, String str2, Promise promise) {
        int length;
        byte[] bArr;
        int i;
        String strW = w(str);
        if (strW != null) {
            str = strW;
        }
        if (strW != null) {
            try {
                if (strW.startsWith("bundle-assets://")) {
                    String strReplace = str.replace("bundle-assets://", "");
                    length = (int) RNFetchBlob.RCTContext.getAssets().openFd(strReplace).getLength();
                    bArr = new byte[length];
                    InputStream inputStreamOpen = RNFetchBlob.RCTContext.getAssets().open(strReplace);
                    i = inputStreamOpen.read(bArr, 0, length);
                    inputStreamOpen.close();
                } else if (strW == null) {
                    InputStream inputStreamOpenInputStream = RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(str));
                    length = inputStreamOpenInputStream.available();
                    bArr = new byte[length];
                    i = inputStreamOpenInputStream.read(bArr);
                    inputStreamOpenInputStream.close();
                } else {
                    File file = new File(str);
                    length = (int) file.length();
                    bArr = new byte[length];
                    FileInputStream fileInputStream = new FileInputStream(file);
                    int i2 = fileInputStream.read(bArr);
                    fileInputStream.close();
                    i = i2;
                }
            } catch (FileNotFoundException e2) {
                String localizedMessage = e2.getLocalizedMessage();
                if (localizedMessage.contains("EISDIR")) {
                    promise.reject("EISDIR", "Expecting a file but '" + str + "' is a directory; " + localizedMessage);
                    return;
                }
                promise.reject("ENOENT", "No such file '" + str + "'; " + localizedMessage);
                return;
            } catch (Exception e3) {
                promise.reject("EUNSPECIFIED", e3.getLocalizedMessage());
                return;
            }
        } else if (strW == null) {
            InputStream inputStreamOpenInputStream2 = RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(str));
            length = inputStreamOpenInputStream2.available();
            bArr = new byte[length];
            i = inputStreamOpenInputStream2.read(bArr);
            inputStreamOpenInputStream2.close();
        } else {
            File file2 = new File(str);
            length = (int) file2.length();
            bArr = new byte[length];
            FileInputStream fileInputStream2 = new FileInputStream(file2);
            int i3 = fileInputStream2.read(bArr);
            fileInputStream2.close();
            i = i3;
        }
        if (i < length) {
            promise.reject("EUNSPECIFIED", "Read only " + i + " bytes of " + length);
            return;
        }
        String lowerCase = str2.toLowerCase();
        byte b2 = -1;
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -1396204209) {
            if (iHashCode != 3600241) {
                if (iHashCode == 93106001 && lowerCase.equals("ascii")) {
                    b2 = 1;
                }
            } else if (lowerCase.equals("utf8")) {
                b2 = 2;
            }
        } else if (lowerCase.equals("base64")) {
            b2 = 0;
        }
        if (b2 == 0) {
            promise.resolve(Base64.encodeToString(bArr, 2));
            return;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                promise.resolve(new String(bArr));
                return;
            } else {
                promise.resolve(new String(bArr));
                return;
            }
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (byte b3 : bArr) {
            writableArrayCreateArray.pushInt(b3);
        }
        promise.resolve(writableArrayCreateArray);
    }

    static void z(ReadableArray readableArray, Callback callback) {
        new c(callback).execute(readableArray);
    }

    void A(String[] strArr, String[] strArr2, Callback callback) {
        try {
            MediaScannerConnection.scanFile(this.a, strArr, strArr2, new b(this, callback));
        } catch (Exception e2) {
            callback.invoke(e2.getLocalizedMessage(), null);
        }
    }

    void K(String str, String str2, boolean z, Callback callback) {
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (file.exists()) {
                if (file.isDirectory()) {
                    callback.invoke("EISDIR", "Expecting a file but '" + str + "' is a directory");
                    return;
                }
            } else {
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    callback.invoke("ENOTDIR", "Failed to create parent directory of '" + str + "'");
                    return;
                }
                if (!file.createNewFile()) {
                    callback.invoke("ENOENT", "File '" + str + "' does not exist and could not be created");
                    return;
                }
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str, z);
            this.c = str2;
            String string = UUID.randomUUID().toString();
            f1977e.put(string, this);
            this.d = fileOutputStream;
            callback.invoke(null, null, string);
        } catch (Exception e2) {
            callback.invoke("EUNSPECIFIED", "Failed to create write stream at path `" + str + "`; " + e2.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x010e A[Catch: Exception -> 0x0117, FileNotFoundException -> 0x0137, TryCatch #2 {FileNotFoundException -> 0x0137, Exception -> 0x0117, blocks: (B:6:0x0018, B:14:0x002b, B:16:0x0031, B:20:0x005b, B:23:0x0069, B:24:0x0073, B:26:0x0079, B:28:0x008e, B:54:0x010e, B:55:0x0113, B:30:0x0094, B:32:0x009c, B:34:0x00a2, B:36:0x00a9, B:37:0x00b1, B:39:0x00b6, B:41:0x00bd, B:43:0x00c3, B:47:0x00cc, B:50:0x00e4, B:48:0x00da, B:52:0x00f0, B:18:0x0042, B:19:0x0051), top: B:61:0x0018 }] */
    void y(String str, String str2, int i, int i2, String str3) {
        boolean z;
        String strW = w(str);
        String str4 = strW != null ? strW : str;
        try {
            int i3 = str2.equalsIgnoreCase("base64") ? 4095 : 4096;
            if (i > 0) {
                i3 = i;
            }
            InputStream inputStreamOpenInputStream = (strW == null || !str4.startsWith("bundle-assets://")) ? strW == null ? RNFetchBlob.RCTContext.getContentResolver().openInputStream(Uri.parse(str4)) : new FileInputStream(new File(str4)) : RNFetchBlob.RCTContext.getAssets().open(str4.replace("bundle-assets://", ""));
            byte[] bArr = new byte[i3];
            boolean zEqualsIgnoreCase = str2.equalsIgnoreCase("utf8");
            int i4 = -1;
            String str5 = Labels.Device.DATA;
            int i5 = 0;
            if (zEqualsIgnoreCase) {
                CharsetEncoder charsetEncoderNewEncoder = Charset.forName("UTF-8").newEncoder();
                while (true) {
                    int i6 = inputStreamOpenInputStream.read(bArr);
                    if (i6 == -1) {
                        break;
                    }
                    charsetEncoderNewEncoder.encode(ByteBuffer.wrap(bArr).asCharBuffer());
                    h(str3, Labels.Device.DATA, new String(bArr, i5, i6));
                    if (i2 > 0) {
                        SystemClock.sleep(i2);
                    }
                    i5 = 0;
                }
            } else {
                if (!str2.equalsIgnoreCase("ascii")) {
                    if (str2.equalsIgnoreCase("base64")) {
                        while (true) {
                            int i7 = inputStreamOpenInputStream.read(bArr);
                            if (i7 == i4) {
                                break;
                            }
                            if (i7 < i3) {
                                byte[] bArr2 = new byte[i7];
                                System.arraycopy(bArr, 0, bArr2, 0, i7);
                                h(str3, str5, Base64.encodeToString(bArr2, 2));
                            } else {
                                h(str3, str5, Base64.encodeToString(bArr, 2));
                            }
                            if (i2 > 0) {
                                SystemClock.sleep(i2);
                                str5 = str5;
                                i4 = -1;
                            }
                        }
                    } else {
                        i(str3, "error", "EINVAL", "Unrecognized encoding `" + str2 + "`, should be one of `base64`, `utf8`, `ascii`");
                        z = true;
                    }
                    if (!z) {
                        h(str3, "end", "");
                    }
                    inputStreamOpenInputStream.close();
                }
                while (true) {
                    int i8 = inputStreamOpenInputStream.read(bArr);
                    if (i8 == -1) {
                        break;
                    }
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i9 = 0; i9 < i8; i9++) {
                        writableArrayCreateArray.pushInt(bArr[i9]);
                    }
                    g(str3, Labels.Device.DATA, writableArrayCreateArray);
                    if (i2 > 0) {
                        SystemClock.sleep(i2);
                    }
                }
            }
            z = false;
            if (!z) {
                h(str3, "end", "");
            }
            inputStreamOpenInputStream.close();
        } catch (FileNotFoundException unused) {
            i(str3, "error", "ENOENT", "No such file '" + str4 + "'");
        } catch (Exception e2) {
            i(str3, "error", "EUNSPECIFIED", "Failed to convert data to " + str2 + " encoded string. This might be because this encoding cannot be used for this data.");
            e2.printStackTrace();
        }
    }
}
