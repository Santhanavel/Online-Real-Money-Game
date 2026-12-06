package com.amazon.apay.hardened.activity;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.z;
import androidx.work.n;
import com.amazon.apay.hardened.R$id;
import com.amazon.apay.hardened.R$layout;
import com.amazon.apay.hardened.external.model.APayAuthResponse$Status;
import com.amazon.apay.hardened.external.model.APayError;
import com.amazon.apay.hardened.worker.RecordPublishWorker;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthCancellation;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import in.juspay.hypersdk.core.PaymentConstants;
import timber.log.Timber;

/* JADX INFO: loaded from: classes.dex */
public class APayBrowserActivity extends AppCompatActivity implements p1.c.a.c.d.a.InterfaceC0422a {
    public w1.a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.amazon.identity.auth.device.a.b.a f2144b;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                c1.a.a(APayBrowserActivity.this).c(com.amazon.apay.hardened.external.model.a.c(APayBrowserActivity.this, c1.b.c(PaymentConstants.CLIENT_ID_CAMEL), com.amazon.apay.hardened.a.b.a), APayBrowserActivity.this.a.q());
            } catch (APayError e2) {
                c1.b.a("PAYMENT_FAILURE");
                APayBrowserActivity.this.o(APayError.ErrorType.BROWSING_EXPERIENCE, "START_BROWSING_ERROR", e2.getMessage(), e2);
                APayBrowserActivity.this.finish();
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ String a;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (APayBrowserActivity.this.r()) {
                    b bVar = b.this;
                    APayBrowserActivity.this.o(APayError.ErrorType.AUTH_ERROR, bVar.a, "Operation cancelled", null);
                } else {
                    b bVar2 = b.this;
                    APayBrowserActivity.this.o(APayError.ErrorType.PAYMENT_ERROR, bVar2.a, "Operation cancelled", null);
                }
                APayBrowserActivity.this.finish();
            }
        }

        public b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            APayBrowserActivity.k(APayBrowserActivity.this);
            new Handler().postDelayed(new a(), 1000L);
        }
    }

    public final class c extends com.amazon.identity.auth.device.api.authorization.b {
        public c() {
        }

        @Override // com.amazon.identity.auth.device.api.authorization.b, com.amazon.identity.auth.device.b.b
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            Timber.e(authError, "LWAAuthorizeListener:onError invoked", new Object[0]);
            c1.b.a("AuthError");
            APayBrowserActivity.this.o(APayError.ErrorType.AUTH_ERROR, "START_BROWSING_ERROR", authError.getMessage(), authError);
        }

        @Override // com.amazon.identity.auth.device.api.authorization.b, com.amazon.identity.auth.device.b.b
        /* JADX INFO: renamed from: j */
        public void f(AuthCancellation authCancellation) {
            Timber.i("LWAAuthorizeListener: onCancel called %s", new Object[]{authCancellation.toString()});
            c1.b.a("AuthCancelled");
            if (authCancellation.a() != AuthCancellation.Cause.FAILED_AUTHENTICATION) {
                APayBrowserActivity.this.a("OPERATION_CANCELLED");
                return;
            }
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("AUTH_STATUS", APayAuthResponse$Status.DENIED);
            intent.putExtras(bundle);
            APayBrowserActivity.this.i(intent, -1);
        }

        @Override // com.amazon.identity.auth.device.api.authorization.b, com.amazon.identity.auth.device.b.b
        /* JADX INFO: renamed from: k */
        public void onSuccess(com.amazon.identity.auth.device.api.authorization.c cVar) {
            Timber.i("LWAAuthorizeListener:onSuccess invoked: %s", new Object[]{cVar});
            c1.b.a("AuthSuccess");
            Intent intent = new Intent();
            Bundle bundle = new Bundle();
            bundle.putSerializable("AUTH_STATUS", APayAuthResponse$Status.GRANTED);
            bundle.putSerializable("authCode", cVar.a());
            bundle.putSerializable("lwaClientId", cVar.b());
            bundle.putSerializable("redirectUri", cVar.c());
            intent.putExtras(bundle);
            intent.putExtras(bundle);
            APayBrowserActivity.this.i(intent, -1);
            APayBrowserActivity.this.finish();
        }
    }

    public static /* synthetic */ void k(APayBrowserActivity aPayBrowserActivity) {
        if (aPayBrowserActivity.r()) {
            ((TextView) aPayBrowserActivity.findViewById(R$id.loading_text)).setText("Canceling your Amazon Pay authorization");
        } else {
            ((TextView) aPayBrowserActivity.findViewById(R$id.loading_text)).setText("Canceling your Amazon Pay transaction");
        }
    }

    public final void a(String str) {
        runOnUiThread(new b(str));
    }

    @Override // p1.c.a.c.d.a.InterfaceC0422a
    public void c() {
    }

    @Override // p1.c.a.c.d.a.InterfaceC0422a
    public void f(int i, Intent intent) {
    }

    public void h() {
        Timber.i("ApayBrowserActivity:initAuthorize invoked", new Object[0]);
        c1.b.a("AuthInitialize");
        com.amazon.identity.auth.device.a.b.a aVarF = com.amazon.identity.auth.device.a.b.a.f(this, getIntent(), com.amazon.apay.hardened.a.b.a);
        this.f2144b = aVarF;
        aVarF.o(new c());
        AuthorizeRequest.a aVar = new AuthorizeRequest.a(this.f2144b);
        aVar.a(b.a.f1910b);
        aVar.d(false);
        aVar.c(AuthorizeRequest.GrantType.AUTHORIZATION_CODE);
        aVar.e(this.a.k(), "S256");
        AuthorizeRequest authorizeRequestB = aVar.b();
        com.amazon.identity.auth.device.api.authorization.a.d(this, b.a.a);
        com.amazon.identity.auth.device.api.authorization.a.a(authorizeRequestB);
    }

    public final void i(Intent intent, int i) {
        Timber.i("ApayBrowserActivity:handleOperationComplete invoked with data : %s", new Object[]{intent.toString()});
        PendingIntent pendingIntentO = this.a.o();
        if (i == 0) {
            if (this.a.f() != null) {
                pendingIntentO = this.a.f();
            }
            c1.b.a("OperationCancelled");
        } else {
            c1.b.a("OperationCompleted");
        }
        try {
            if (pendingIntentO != null) {
                Timber.d("Sending data through PendingIntent: %s", new Object[]{Integer.valueOf(i)});
                pendingIntentO.send(this, i, intent);
            } else {
                Timber.d("Sending data through onActivityResult: %s", new Object[]{Integer.valueOf(i)});
                setResult(i, intent);
            }
        } catch (PendingIntent.CanceledException e2) {
            Timber.e(e2, "Error sending results through PendingIntent", new Object[0]);
        }
        finish();
    }

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        c1.b.a("ExtractStateSuccess");
        Timber.i("APayBrowserActivity:extractState invoked for operation: %s", new Object[]{this.a.p()});
        this.a.h((b.c) bundle.getSerializable("operation"));
        this.a.l((PendingIntent) bundle.getParcelable("COMPLETION_INTENT"));
        this.a.g((PendingIntent) bundle.getParcelable("CANCEL_INTENT"));
        this.a.j(bundle.getBoolean("HAS_BROWSER_LAUNCHED", false));
        this.a.n(bundle.getBoolean("HAS_ON_NEW_INTENT_CALLED", false));
        this.a.i(bundle.getString("codeChallenge"));
        if (bundle.containsKey("PAY_URL")) {
            this.a.m(bundle.getString("PAY_URL"));
            Timber.i("extractState: with payUrl : %s", new Object[]{this.a.q()});
        }
    }

    public final void o(APayError.ErrorType errorType, String str, String str2, Exception exc) {
        Timber.e(exc, "ApayBrowserActivity:handleError invoked with error: %s", new Object[]{str});
        c1.b.a(str);
        i(new APayError(errorType, str, str2, exc).b(), 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Timber.d("ApayBrowserActivity:onCreate invoked", new Object[0]);
        Thread.setDefaultUncaughtExceptionHandler(new e.a(this));
        setContentView(R$layout.activity_browser_apay);
        this.a = (w1.a) new z(this).a(w1.a.class);
        if (bundle == null) {
            j(getIntent().getExtras());
        } else {
            j(bundle);
        }
        p1.c.a.c.d.a.b(this, this);
        c1.b.a("APayBrowserOnCreateSuccess");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Timber.i("ApayBrowserActivity:onDestroy invoked", new Object[0]);
        this.a.j(false);
        this.a.n(false);
        if (!c1.b.a) {
            c1.b.c.e(new n.a(RecordPublishWorker.class).b());
        }
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Timber.d("ApayBrowserActivity:onNewIntent invoked", new Object[0]);
        setIntent(intent);
        this.a.n(true);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Timber.d("ApayBrowserActivity:onResume invoked", new Object[0]);
        if (!this.a.r()) {
            if (r()) {
                h();
            } else {
                p();
            }
            this.a.j(true);
            return;
        }
        Intent intent = getIntent();
        if (intent.getData() != null) {
            c1.b.a("BrowserRedirectSuccess");
            Timber.i("ApayBrowserActivity:onResume with data:%s", new Object[]{intent.getData().toString()});
            intent.putExtra("success", getIntent().getData());
            i(intent, -1);
            return;
        }
        if (!this.a.s()) {
            Timber.i("onResume: operation cancelled", new Object[0]);
            a("OPERATION_CANCELLED");
        } else if (this.f2144b != null) {
            Timber.i("In onResume: requestContext not null, sending redirect info to auth sdk", new Object[0]);
            this.f2144b.l();
        } else {
            Timber.e("onResume: Unable to continue with operation. Returning.", new Object[0]);
            a("LowMemory");
            finish();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        c1.b.a("SaveStateSuccess");
        Timber.i("APayBrowserActivity:onSaveInstanceState invoked for operation: %s", new Object[]{this.a.p()});
        bundle.putBoolean("HAS_BROWSER_LAUNCHED", this.a.r());
        bundle.putBoolean("HAS_ON_NEW_INTENT_CALLED", this.a.s());
        bundle.putParcelable("COMPLETION_INTENT", this.a.o());
        bundle.putParcelable("CANCEL_INTENT", this.a.f());
        bundle.putSerializable("operation", this.a.p());
        bundle.putSerializable("PAY_URL", this.a.q());
        bundle.putSerializable("codeChallenge", this.a.k());
    }

    public void p() {
        new Handler().postDelayed(new a(), 200L);
    }

    public final boolean r() {
        return this.a.p() != null && (this.a.p().equals(b.c.GET_AUTHORIZATION_INTENT) || this.a.p().equals(b.c.AUTHORIZE));
    }
}
