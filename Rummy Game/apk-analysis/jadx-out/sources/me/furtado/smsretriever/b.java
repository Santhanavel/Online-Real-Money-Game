package me.furtado.smsretriever;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.BaseActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.HintRequest;

/* JADX INFO: compiled from: PhoneNumberHelper.java */
/* JADX INFO: loaded from: classes4.dex */
final class b {
    private com.google.android.gms.common.api.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Promise f6544b;
    private c c;
    private final com.google.android.gms.common.api.d.b d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ActivityEventListener f6545e = new C0397b();

    /* JADX INFO: compiled from: PhoneNumberHelper.java */
    class a implements com.google.android.gms.common.api.d.b {
        a() {
        }

        @Override // com.google.android.gms.common.api.internal.f
        public void j(int i) {
            b.this.g("CONNECTION_SUSPENDED_ERROR_TYPE", "Client is temporarily in a disconnected state.");
            b.this.d();
        }

        @Override // com.google.android.gms.common.api.internal.f
        public void m(Bundle bundle) {
        }
    }

    /* JADX INFO: renamed from: me.furtado.smsretriever.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PhoneNumberHelper.java */
    class C0397b extends BaseActivityEventListener {
        C0397b() {
        }

        @Override // com.facebook.react.bridge.BaseActivityEventListener, com.facebook.react.bridge.ActivityEventListener
        public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
            super.onActivityResult(activity, i, i2, intent);
            if (i != 1 || i2 != -1) {
                b.this.g("ACTIVITY_RESULT_NOOK_ERROR_TYPE", "There was an error trying to get the phone number.");
                b.this.d();
            } else {
                b.this.h(((Credential) intent.getParcelableExtra("com.google.android.gms.credentials.Credential")).T());
                b.this.d();
            }
        }
    }

    /* JADX INFO: compiled from: PhoneNumberHelper.java */
    public interface c {
        void a();
    }

    b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        c cVar = this.c;
        if (cVar != null) {
            cVar.a();
            this.c = null;
        }
    }

    private com.google.android.gms.common.api.d f(Context context) {
        if (this.a == null) {
            com.google.android.gms.common.api.d.a aVar = new com.google.android.gms.common.api.d.a(context);
            aVar.b(this.d);
            aVar.a(com.google.android.gms.auth.api.a.a);
            this.a = aVar.c();
        }
        if (!this.a.m()) {
            this.a.d();
        }
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(String str, String str2) {
        Promise promise = this.f6544b;
        if (promise != null) {
            promise.reject(str, str2);
            this.f6544b = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Object obj) {
        Promise promise = this.f6544b;
        if (promise != null) {
            promise.resolve(obj);
            this.f6544b = null;
        }
    }

    ActivityEventListener e() {
        return this.f6545e;
    }

    void i(Context context, Activity activity, Promise promise) {
        if (promise == null) {
            d();
            return;
        }
        this.f6544b = promise;
        if (!me.furtado.smsretriever.a.b(context)) {
            g("UNAVAILABLE_ERROR_TYPE", "Google Play Services is not available.");
            d();
            return;
        }
        if (!me.furtado.smsretriever.a.a(context)) {
            g("UNSUPORTED_VERSION_ERROR_TYPE", "The device version of Google Play Services is not supported.");
            d();
            return;
        }
        if (activity == null) {
            g("ACTIVITY_NULL_ERROR_TYPE", "Activity is null.");
            d();
            return;
        }
        HintRequest.a aVar = new HintRequest.a();
        aVar.b(true);
        HintRequest hintRequestA = aVar.a();
        com.google.android.gms.common.api.d dVarF = f(context);
        try {
            activity.startIntentSenderForResult(com.google.android.gms.auth.api.a.c.a(dVarF, hintRequestA).getIntentSender(), 1, null, 0, 0, 0);
        } catch (IntentSender.SendIntentException unused) {
            g("SEND_INTENT_ERROR_TYPE", "There was an error trying to send intent.");
            d();
        } finally {
            if (dVarF.m()) {
                dVarF.e();
            }
        }
    }

    void j(c cVar) {
        this.c = cVar;
    }
}
