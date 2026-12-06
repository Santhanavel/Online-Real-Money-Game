package com.clevertap.android.sdk.pushnotification.fcm;

import android.content.Context;
import android.text.TextUtils;
import com.clevertap.android.sdk.e0;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.pushnotification.PushConstants;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.h;
import com.google.firebase.messaging.FirebaseMessaging;

/* JADX INFO: compiled from: FcmSdkHandlerImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements e {
    private final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2622b;
    private final com.clevertap.android.sdk.pushnotification.c c;

    /* JADX INFO: compiled from: FcmSdkHandlerImpl.java */
    class a implements OnCompleteListener<String> {
        a() {
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public void onComplete(Task<String> task) {
            if (!task.r()) {
                c.this.a.z("PushProvider", PushConstants.a + "FCM token using googleservices.json failed", task.m());
                c.this.c.a(null, c.this.getPushType());
                return;
            }
            String strN = task.n() != null ? task.n() : null;
            c.this.a.y("PushProvider", PushConstants.a + "FCM token using googleservices.json - " + strN);
            c.this.c.a(strN, c.this.getPushType());
        }
    }

    public c(com.clevertap.android.sdk.pushnotification.c cVar, Context context, n nVar) {
        this.f2622b = context;
        this.a = nVar;
        this.c = cVar;
        e0.h(context);
    }

    String c() {
        return h.l().o().f();
    }

    @Override // com.clevertap.android.sdk.pushnotification.fcm.e
    public PushConstants.PushType getPushType() {
        return PushConstants.PushType.FCM;
    }

    @Override // com.clevertap.android.sdk.pushnotification.fcm.e
    public boolean isAvailable() {
        try {
            if (!com.clevertap.android.sdk.p0.d.a(this.f2622b)) {
                this.a.y("PushProvider", PushConstants.a + "Google Play services is currently unavailable.");
                return false;
            }
            if (!TextUtils.isEmpty(c())) {
                return true;
            }
            this.a.y("PushProvider", PushConstants.a + "The FCM sender ID is not set. Unable to register for FCM.");
            return false;
        } catch (Throwable th) {
            this.a.z("PushProvider", PushConstants.a + "Unable to register with FCM.", th);
            return false;
        }
    }

    @Override // com.clevertap.android.sdk.pushnotification.fcm.e
    public boolean isSupported() {
        return com.clevertap.android.sdk.p0.d.b(this.f2622b);
    }

    @Override // com.clevertap.android.sdk.pushnotification.fcm.e
    public void requestToken() {
        try {
            this.a.y("PushProvider", PushConstants.a + "Requesting FCM token using googleservices.json");
            FirebaseMessaging.g().j().b(new a());
        } catch (Throwable th) {
            this.a.z("PushProvider", PushConstants.a + "Error requesting FCM token", th);
            this.c.a(null, getPushType());
        }
    }
}
