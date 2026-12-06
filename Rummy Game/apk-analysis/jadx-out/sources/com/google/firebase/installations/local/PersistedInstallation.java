package com.google.firebase.installations.local;

import com.google.firebase.h;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class PersistedInstallation {
    private File a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f4723b;

    public enum RegistrationStatus {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public PersistedInstallation(h hVar) {
        this.f4723b = hVar;
    }

    private File a() {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = new File(this.f4723b.j().getFilesDir(), "PersistedInstallation." + this.f4723b.p() + ".json");
                }
            }
        }
        return this.a;
    }

    private JSONObject c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(a());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    public c b(c cVar) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", cVar.d());
            jSONObject.put("Status", cVar.g().ordinal());
            jSONObject.put("AuthToken", cVar.b());
            jSONObject.put("RefreshToken", cVar.f());
            jSONObject.put("TokenCreationEpochInSecs", cVar.h());
            jSONObject.put("ExpiresInSecs", cVar.c());
            jSONObject.put("FisError", cVar.e());
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f4723b.j().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!fileCreateTempFile.renameTo(a())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
        return cVar;
    }

    public c d() {
        JSONObject jSONObjectC = c();
        String strOptString = jSONObjectC.optString("Fid", null);
        int iOptInt = jSONObjectC.optInt("Status", RegistrationStatus.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectC.optString("AuthToken", null);
        String strOptString3 = jSONObjectC.optString("RefreshToken", null);
        long jOptLong = jSONObjectC.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectC.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObjectC.optString("FisError", null);
        c.a aVarA = c.a();
        aVarA.d(strOptString);
        aVarA.g(RegistrationStatus.values()[iOptInt]);
        aVarA.b(strOptString2);
        aVarA.f(strOptString3);
        aVarA.h(jOptLong);
        aVarA.c(jOptLong2);
        aVarA.e(strOptString4);
        return aVarA.a();
    }
}
