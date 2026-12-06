package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConfigStorageClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {
    private static final Map<String, o> c = new HashMap();
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4899b;

    private o(Context context, String str) {
        this.a = context;
        this.f4899b = str;
    }

    public static synchronized o c(Context context, String str) {
        if (!c.containsKey(str)) {
            c.put(str, new o(context, str));
        }
        return c.get(str);
    }

    public synchronized Void a() {
        this.a.deleteFile(this.f4899b);
        return null;
    }

    String b() {
        return this.f4899b;
    }

    public synchronized k d() throws IOException {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th;
        try {
            try {
                fileInputStreamOpenFileInput = this.a.openFileInput(this.f4899b);
                try {
                    int iAvailable = fileInputStreamOpenFileInput.available();
                    byte[] bArr = new byte[iAvailable];
                    fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                    k kVarB = k.b(new JSONObject(new String(bArr, "UTF-8")));
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return kVarB;
                } catch (FileNotFoundException | JSONException unused) {
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (FileNotFoundException | JSONException unused2) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th4) {
            fileInputStreamOpenFileInput = null;
            th = th4;
        }
    }

    public synchronized Void e(k kVar) throws IOException {
        FileOutputStream fileOutputStreamOpenFileOutput = this.a.openFileOutput(this.f4899b, 0);
        try {
            fileOutputStreamOpenFileOutput.write(kVar.toString().getBytes("UTF-8"));
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable th) {
            fileOutputStreamOpenFileOutput.close();
            throw th;
        }
        return null;
    }
}
