package com.appsflyer.internal;

import android.util.Base64;
import com.appsflyer.AFLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o {
    final ay AFInAppEventParameterName;

    public interface b {
        void AFInAppEventType(String str);

        void AFKeystoreWrapper(String str, String str2, String str3);
    }

    o() {
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final String AFInAppEventParameterName(k kVar) {
        OutputStreamWriter outputStreamWriter;
        OutputStreamWriter outputStreamWriter2 = null;
        try {
            File file = new File(this.AFInAppEventParameterName.valueOf.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
                return null;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 40) {
                AFLogger.afInfoLog("CACHE: reached cache limit, not caching request");
                return null;
            }
            StringBuilder sb = new StringBuilder("CACHE: caching request with URL: ");
            sb.append(kVar.AFKeystoreWrapper);
            AFLogger.afInfoLog(sb.toString());
            String string = Long.toString(System.currentTimeMillis());
            File file2 = new File(new File(this.AFInAppEventParameterName.valueOf.getFilesDir(), "AFRequestCache"), string);
            file2.createNewFile();
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2.getPath(), true));
            try {
                try {
                    outputStreamWriter.write("version=");
                    outputStreamWriter.write(kVar.valueOf);
                    outputStreamWriter.write(10);
                    outputStreamWriter.write("url=");
                    outputStreamWriter.write(kVar.AFKeystoreWrapper);
                    outputStreamWriter.write(10);
                    outputStreamWriter.write("data=");
                    outputStreamWriter.write(Base64.encodeToString(kVar.AFKeystoreWrapper(), 2));
                    outputStreamWriter.write(10);
                    bo boVar = kVar.AFInAppEventParameterName;
                    if (boVar != null) {
                        outputStreamWriter.write("type=");
                        outputStreamWriter.write(boVar.name());
                        outputStreamWriter.write(10);
                    }
                    outputStreamWriter.flush();
                    AFLogger.afInfoLog("CACHE: done, cacheKey: ".concat(String.valueOf(string)));
                    try {
                        outputStreamWriter.close();
                    } catch (IOException e2) {
                        AFLogger.afErrorLog(e2);
                    }
                    return string;
                } catch (Exception e3) {
                    e = e3;
                    AFLogger.afErrorLog("CACHE: Could not cache request", e);
                    if (outputStreamWriter != null) {
                        try {
                            outputStreamWriter.close();
                        } catch (IOException e4) {
                            AFLogger.afErrorLog(e4);
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                outputStreamWriter2 = outputStreamWriter;
                if (outputStreamWriter2 != null) {
                    try {
                        outputStreamWriter2.close();
                    } catch (IOException e5) {
                        AFLogger.afErrorLog(e5);
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            outputStreamWriter = null;
        } catch (Throwable th2) {
            th = th2;
            if (outputStreamWriter2 != null) {
                outputStreamWriter2.close();
            }
            throw th;
        }
    }

    public final List<k> valueOf() {
        ArrayList arrayList = new ArrayList();
        try {
            File file = new File(this.AFInAppEventParameterName.valueOf.getFilesDir(), "AFRequestCache");
            if (!file.exists()) {
                file.mkdir();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return arrayList;
            }
            for (File file2 : fileArrListFiles) {
                StringBuilder sb = new StringBuilder("CACHE: Found cached request");
                sb.append(file2.getName());
                AFLogger.afInfoLog(sb.toString());
                arrayList.add(AFInAppEventParameterName(file2));
            }
        } catch (Exception e2) {
            AFLogger.afErrorLog("CACHE: Could not get cached requests", e2);
        }
        return arrayList;
    }

    public o(ay ayVar) {
        this.AFInAppEventParameterName = ayVar;
    }

    private static k AFInAppEventParameterName(File file) throws Throwable {
        FileReader fileReader;
        FileReader fileReader2 = null;
        try {
            fileReader = new FileReader(file);
            try {
                char[] cArr = new char[(int) file.length()];
                fileReader.read(cArr);
                k kVar = new k(cArr);
                kVar.AFInAppEventType = file.getName();
                try {
                    fileReader.close();
                } catch (IOException e2) {
                    AFLogger.afErrorLog(e2);
                }
                return kVar;
            } catch (Exception unused) {
                if (fileReader != null) {
                    try {
                        fileReader.close();
                    } catch (IOException e3) {
                        AFLogger.afErrorLog(e3);
                    }
                }
                return null;
            } catch (Throwable th) {
                th = th;
                fileReader2 = fileReader;
                if (fileReader2 != null) {
                    try {
                        fileReader2.close();
                    } catch (IOException e4) {
                        AFLogger.afErrorLog(e4);
                    }
                }
                throw th;
            }
        } catch (Exception unused2) {
            fileReader = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final boolean AFInAppEventParameterName(String str) {
        File file = new File(new File(this.AFInAppEventParameterName.valueOf.getFilesDir(), "AFRequestCache"), str);
        StringBuilder sb = new StringBuilder("CACHE: Deleting ");
        sb.append(str);
        sb.append(" from cache");
        AFLogger.afInfoLog(sb.toString());
        if (!file.exists()) {
            return true;
        }
        try {
            return file.delete();
        } catch (Exception e2) {
            StringBuilder sb2 = new StringBuilder("CACHE: Could not delete ");
            sb2.append(str);
            sb2.append(" from cache");
            AFLogger.afErrorLog(sb2.toString(), e2);
            return false;
        }
    }
}
