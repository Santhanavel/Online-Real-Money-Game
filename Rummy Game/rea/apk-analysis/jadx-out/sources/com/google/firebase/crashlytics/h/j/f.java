package com.google.firebase.crashlytics.h.j;

import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MetaDataStore.java */
/* JADX INFO: loaded from: classes2.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f4484b = Charset.forName("UTF-8");
    private final com.google.firebase.crashlytics.h.l.f a;

    /* JADX INFO: compiled from: MetaDataStore.java */
    class a extends JSONObject {
        final /* synthetic */ String a;

        a(String str) throws JSONException {
            this.a = str;
            put("userId", this.a);
        }
    }

    public f(com.google.firebase.crashlytics.h.l.f fVar) {
        this.a = fVar;
    }

    private static Map<String, String> d(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, k(jSONObject, next));
        }
        return map;
    }

    private String e(String str) throws JSONException {
        return k(new JSONObject(str), "userId");
    }

    private static String f(Map<String, String> map) {
        return new JSONObject(map).toString();
    }

    private static void i(File file) {
        if (file.exists() && file.delete()) {
            com.google.firebase.crashlytics.h.f.f().g("Deleted corrupt file: " + file.getAbsolutePath());
        }
    }

    private static String j(String str) throws JSONException {
        return new a(str).toString();
    }

    private static String k(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str, null);
    }

    public File a(String str) {
        return this.a.o(str, "internal-keys");
    }

    public File b(String str) {
        return this.a.o(str, "keys");
    }

    public File c(String str) {
        return this.a.o(str, "user-data");
    }

    Map<String, String> g(String str, boolean z) throws Throwable {
        FileInputStream fileInputStream;
        Exception e2;
        File fileA = z ? a(str) : b(str);
        if (!fileA.exists() || fileA.length() == 0) {
            i(fileA);
            return Collections.emptyMap();
        }
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(fileA);
            try {
                try {
                    Map<String, String> mapD = d(CommonUtils.C(fileInputStream));
                    CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                    return mapD;
                } catch (Exception e3) {
                    e2 = e3;
                    com.google.firebase.crashlytics.h.f.f().l("Error deserializing user metadata.", e2);
                    i(fileA);
                    CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                    return Collections.emptyMap();
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                CommonUtils.e(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e4) {
            fileInputStream = null;
            e2 = e4;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.e(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public String h(String str) throws Throwable {
        FileInputStream fileInputStream;
        File fileC = c(str);
        FileInputStream fileInputStream2 = null;
        if (!fileC.exists() || fileC.length() == 0) {
            com.google.firebase.crashlytics.h.f.f().b("No userId set for session " + str);
            i(fileC);
            return null;
        }
        try {
            fileInputStream = new FileInputStream(fileC);
            try {
                try {
                    String strE = e(CommonUtils.C(fileInputStream));
                    com.google.firebase.crashlytics.h.f.f().b("Loaded userId " + strE + " for session " + str);
                    CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                    return strE;
                } catch (Exception e2) {
                    e = e2;
                    com.google.firebase.crashlytics.h.f.f().l("Error deserializing user metadata.", e);
                    i(fileC);
                    CommonUtils.e(fileInputStream, "Failed to close user metadata file.");
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                fileInputStream2 = fileInputStream;
                CommonUtils.e(fileInputStream2, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            CommonUtils.e(fileInputStream2, "Failed to close user metadata file.");
            throw th;
        }
    }

    public void l(String str, Map<String, String> map, boolean z) throws Throwable {
        File fileA = z ? a(str) : b(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strF = f(map);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileA), f4484b));
                try {
                    bufferedWriter2.write(strF);
                    bufferedWriter2.flush();
                    CommonUtils.e(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception e2) {
                    e = e2;
                    bufferedWriter = bufferedWriter2;
                    com.google.firebase.crashlytics.h.f.f().l("Error serializing key/value metadata.", e);
                    i(fileA);
                    CommonUtils.e(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.e(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public void m(String str, String str2) throws Throwable {
        File fileC = c(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String strJ = j(str2);
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), f4484b));
                try {
                    bufferedWriter2.write(strJ);
                    bufferedWriter2.flush();
                    CommonUtils.e(bufferedWriter2, "Failed to close user metadata file.");
                } catch (Exception e2) {
                    e = e2;
                    bufferedWriter = bufferedWriter2;
                    com.google.firebase.crashlytics.h.f.f().l("Error serializing user metadata.", e);
                    CommonUtils.e(bufferedWriter, "Failed to close user metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    CommonUtils.e(bufferedWriter, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
