package com.clevertap.android.sdk.p0;

import android.content.Context;
import android.text.TextUtils;
import com.clevertap.android.sdk.n;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2611b;

    public b(Context context, n nVar) {
        this.f2611b = context;
        this.a = nVar;
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            synchronized (b.class) {
                try {
                    File file = new File(this.f2611b.getFilesDir(), str);
                    if (file.exists() && file.isDirectory()) {
                        for (String str2 : file.list()) {
                            this.a.m().s(this.a.d(), "File" + str2 + " isDeleted:" + new File(file, str2).delete());
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.a.m().s(this.a.d(), "writeFileOnInternalStorage: failed" + str + " Error:" + e2.getLocalizedMessage());
        }
    }

    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            synchronized (b.class) {
                try {
                    File file = new File(this.f2611b.getFilesDir(), str);
                    if (file.exists()) {
                        if (file.delete()) {
                            this.a.m().s(this.a.d(), "File Deleted:" + str);
                        } else {
                            this.a.m().s(this.a.d(), "Failed to delete file" + str);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            this.a.m().s(this.a.d(), "writeFileOnInternalStorage: failed" + str + " Error:" + e2.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b0  */
    public String c(String str) throws Throwable {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        Exception e2;
        try {
            fileInputStream = new FileInputStream(new File(this.f2611b.getFilesDir() + "/" + str));
            try {
                StringBuilder sb = new StringBuilder();
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    fileInputStream.close();
                                    String string = sb.toString();
                                    fileInputStream.close();
                                    inputStreamReader.close();
                                    bufferedReader.close();
                                    return string;
                                }
                                sb.append(line);
                            } catch (Exception e3) {
                                e2 = e3;
                                this.a.m().s(this.a.d(), "[Exception While Reading: " + e2.getLocalizedMessage());
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (inputStreamReader != null) {
                                    inputStreamReader.close();
                                }
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                return "";
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        th = th2;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    bufferedReader = null;
                    e2 = e;
                    this.a.m().s(this.a.d(), "[Exception While Reading: " + e2.getLocalizedMessage());
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return "";
                } catch (Throwable th3) {
                    th = th3;
                    bufferedReader = null;
                    th = th;
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                inputStreamReader = null;
                bufferedReader = null;
            } catch (Throwable th4) {
                th = th4;
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Exception e6) {
            inputStreamReader = null;
            bufferedReader = null;
            e2 = e6;
            fileInputStream = null;
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = null;
            th = th5;
            fileInputStream = null;
        }
    }

    public void d(String str, String str2, JSONObject jSONObject) throws IOException {
        if (jSONObject != null) {
            FileWriter fileWriter = null;
            try {
                try {
                    if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                        synchronized (b.class) {
                            try {
                                File file = new File(this.f2611b.getFilesDir(), str);
                                if (!file.exists() && !file.mkdir()) {
                                    return;
                                }
                                FileWriter fileWriter2 = new FileWriter(new File(file, str2), false);
                                try {
                                    fileWriter2.append((CharSequence) jSONObject.toString());
                                    fileWriter2.flush();
                                    fileWriter2.close();
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    fileWriter = fileWriter2;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    this.a.m().s(this.a.d(), "writeFileOnInternalStorage: failed" + e2.getLocalizedMessage());
                    if (fileWriter != null) {
                        fileWriter.close();
                    }
                }
            } catch (Throwable th3) {
                if (fileWriter != null) {
                    fileWriter.close();
                }
                throw th3;
            }
        }
    }
}
