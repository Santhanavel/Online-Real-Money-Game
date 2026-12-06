package com.google.firebase.messaging;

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

/* JADX INFO: compiled from: GmsRpc.java */
/* JADX INFO: loaded from: classes2.dex */
class n0 {
    private final com.google.firebase.h a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q0 f4778b;
    private final com.google.android.gms.cloudmessaging.c c;
    private final com.google.firebase.m.b<com.google.firebase.o.i> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.m.b<HeartBeatInfo> f4779e;
    private final com.google.firebase.installations.h f;

    n0(com.google.firebase.h hVar, q0 q0Var, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2) {
        this(hVar, q0Var, new com.google.android.gms.cloudmessaging.c(hVar.j()), bVar, bVar2, hVar2);
    }

    private static String a(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private Task<String> c(Task<Bundle> task) {
        return task.k(d0.a, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.messaging.u
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task2) {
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
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean g(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    private void i(String str, String str2, Bundle bundle) throws ExecutionException, InterruptedException {
        HeartBeatInfo.HeartBeat heartBeatB;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        bundle.putString("gmp_app_id", this.a.o().c());
        bundle.putString("gmsv", Integer.toString(this.f4778b.d()));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", this.f4778b.a());
        bundle.putString("app_ver_name", this.f4778b.b());
        bundle.putString("firebase-app-name-hash", d());
        try {
            String strB = ((com.google.firebase.installations.k) com.google.android.gms.tasks.h.a(this.f.b(false))).b();
            if (TextUtils.isEmpty(strB)) {
                Log.w("FirebaseMessaging", "FIS auth token is empty");
            } else {
                bundle.putString("Goog-Firebase-Installations-Auth", strB);
            }
        } catch (InterruptedException | ExecutionException e2) {
            Log.e("FirebaseMessaging", "Failed to get FIS auth token", e2);
        }
        bundle.putString(AppsFlyerProperties.APP_ID, (String) com.google.android.gms.tasks.h.a(this.f.a()));
        bundle.putString("cliv", "fcm-" + BuildConfig.VERSION_NAME);
        HeartBeatInfo heartBeatInfo = this.f4779e.get();
        com.google.firebase.o.i iVar = this.d.get();
        if (heartBeatInfo == null || iVar == null || (heartBeatB = heartBeatInfo.b("fire-iid")) == HeartBeatInfo.HeartBeat.NONE) {
            return;
        }
        bundle.putString("Firebase-Client-Log-Type", Integer.toString(heartBeatB.getCode()));
        bundle.putString("Firebase-Client", iVar.a());
    }

    private Task<Bundle> j(String str, String str2, Bundle bundle) {
        try {
            i(str, str2, bundle);
            return this.c.a(bundle);
        } catch (InterruptedException | ExecutionException e2) {
            return com.google.android.gms.tasks.h.e(e2);
        }
    }

    Task<?> b() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE);
        return c(j(q0.c(this.a), "*", bundle));
    }

    Task<String> e() {
        return c(j(q0.c(this.a), "*", new Bundle()));
    }

    public /* synthetic */ String h(Task task) throws Exception {
        return f((Bundle) task.o(IOException.class));
    }

    Task<?> k(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return c(j(str, "/topics/" + str2, bundle));
    }

    Task<?> l(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE);
        return c(j(str, "/topics/" + str2, bundle));
    }

    n0(com.google.firebase.h hVar, q0 q0Var, com.google.android.gms.cloudmessaging.c cVar, com.google.firebase.m.b<com.google.firebase.o.i> bVar, com.google.firebase.m.b<HeartBeatInfo> bVar2, com.google.firebase.installations.h hVar2) {
        this.a = hVar;
        this.f4778b = q0Var;
        this.c = cVar;
        this.d = bVar;
        this.f4779e = bVar2;
        this.f = hVar2;
    }
}
