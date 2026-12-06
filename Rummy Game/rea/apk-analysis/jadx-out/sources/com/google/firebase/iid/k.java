package com.google.firebase.iid;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.tasks.Task;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: com.google.firebase:firebase-iid@@21.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    private final com.google.firebase.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f4703b;
    private final com.google.android.gms.cloudmessaging.c c;
    private final com.google.firebase.m.b<com.google.firebase.o.i> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.m.b<HeartBeatInfo> f4704e;
    private final com.google.firebase.installations.h f;

    k(com.google.firebase.h hVar, n nVar, com.google.android.gms.cloudmessaging.c cVar, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2) {
        this.a = hVar;
        this.f4703b = nVar;
        this.c = cVar;
        this.d = bVar;
        this.f4704e = bVar2;
        this.f = hVar2;
    }

    public k(com.google.firebase.h hVar, n nVar, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2) {
        this(hVar, nVar, new com.google.android.gms.cloudmessaging.c(hVar.j()), bVar, bVar2, hVar2);
    }

    private static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task<String> c(Task<Bundle> task) {
        return task.k(b.a(), new com.google.android.gms.tasks.a(this) { // from class: com.google.firebase.iid.j
            private final k a;

            {
                this.a = this;
            }

            @Override // com.google.android.gms.tasks.a
            public Object a(Task task2) {
                return this.a.h(task2);
            }
        });
    }

    private String d() {
        try {
            return a(MessageDigest.getInstance("SHA-1").digest(this.a.n().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String f(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        String strValueOf = String.valueOf(bundle);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 21);
        sb.append("Unexpected response: ");
        sb.append(strValueOf);
        Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean g(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private Bundle i(String str, String str2, String str3, Bundle bundle) {
        HeartBeatInfo.HeartBeat heartBeatB;
        bundle.putString("scope", str3);
        bundle.putString("sender", str2);
        bundle.putString("subtype", str2);
        bundle.putString(AppsFlyerProperties.APP_ID, str);
        bundle.putString("gmp_app_id", this.a.o().c());
        bundle.putString("gmsv", Integer.toString(this.f4703b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f4703b.a());
        bundle.putString("app_ver_name", this.f4703b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.k) com.google.android.gms.tasks.h.a(this.f.b(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseInstanceId", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("FirebaseInstanceId", "Failed to get FIS auth token", e2);
        }
        bundle.putString("cliv", "fiid-21.1.0");
        HeartBeatInfo heartBeatInfo = this.f4704e.get();
        com.google.firebase.o.i iVar = this.d.get();
        if (heartBeatInfo != null && iVar != null && (heartBeatB = heartBeatInfo.b("fire-iid")) != HeartBeatInfo.HeartBeat.NONE) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatB.getCode()));
            bundle.putString("Firebase-Client", iVar.a());
        }
        return bundle;
    }

    private Task<Bundle> j(String str, String str2, String str3, Bundle bundle) {
        i(str, str2, str3, bundle);
        return this.c.a(bundle);
    }

    public Task<?> b(String str, String str2, String str3) {
        Bundle bundle = new Bundle();
        bundle.putString("delete", com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE);
        return c(j(str, str2, str3, bundle));
    }

    public Task<String> e(String str, String str2, String str3) {
        return c(j(str, str2, str3, new Bundle()));
    }

    final /* synthetic */ String h(Task task) throws Exception {
        return f((Bundle) task.o(IOException.class));
    }
}
