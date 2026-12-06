package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends c2 {
    private static final String d = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f5628b;
    private j2 c;

    class a implements Runnable {
        final /* synthetic */ boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5629b;
        final /* synthetic */ AuthorizeRequest c;
        final /* synthetic */ Context d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f5630e;
        final /* synthetic */ String[] f;
        final /* synthetic */ n g;
        final /* synthetic */ Bundle h;
        final /* synthetic */ ag i;

        a(boolean z, boolean z2, AuthorizeRequest authorizeRequest, Context context, String str, String[] strArr, n nVar, Bundle bundle, ag agVar) {
            this.a = z;
            this.f5629b = z2;
            this.c = authorizeRequest;
            this.d = context;
            this.f5630e = str;
            this.f = strArr;
            this.g = nVar;
            this.h = bundle;
            this.i = agVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.a || this.f5629b) {
                    g.this.v(this.c, this.d, this.f5630e, this.f, this.g, this.h, this.i);
                    y1.d(this.d, false);
                } else {
                    this.g.b(new AuthError("WebView is not allowed for Authorization", AuthError.ERROR_TYPE.ERROR_BAD_PARAM));
                }
            } catch (AuthError e2) {
                this.g.b(e2);
            }
        }
    }

    class b implements n {
        final /* synthetic */ n a;

        b(g gVar, n nVar) {
            this.a = nVar;
        }

        @Override // defpackage.n
        public void a(Bundle bundle) {
            q1.j(g.d, "Code for Token Exchange Cancel");
            n nVar = this.a;
            if (nVar != null) {
                nVar.a(bundle);
            }
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            q1.h(g.d, "Code for Token Exchange Error. " + authError.getMessage());
            n nVar = this.a;
            if (nVar != null) {
                nVar.b(authError);
            }
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: d */
        public void onSuccess(Bundle bundle) {
            q1.i(g.d, "Code for Token Exchange success");
            n nVar = this.a;
            if (nVar != null) {
                nVar.onSuccess(bundle);
            }
        }
    }

    class c extends j1<Bundle> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f5631b;
        final /* synthetic */ Bundle c;

        c(g gVar, String[] strArr, Bundle bundle) {
            this.f5631b = strArr;
            this.c = bundle;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.j1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Bundle b(Context context, a2 a2Var) throws AuthError, RemoteException {
            return g.w(context, this.f5631b, a2Var, this.c);
        }
    }

    public g() {
        this(new k());
    }

    public g(k kVar) {
        this.c = j2.e();
        this.f5628b = kVar;
    }

    private Bundle p(Context context, String[] strArr, Bundle bundle) throws AuthError {
        Bundle bundleA = new c(this, strArr, bundle).a(context, this.f5628b);
        return bundleA != null ? bundleA : new Bundle();
    }

    private Bundle r(Bundle bundle) throws AuthError {
        Bundle bundleA;
        if (bundle.getBoolean(ch$b.GET_AUTH_CODE.f19a, false)) {
            String string = bundle.getString(ch$b.CODE_CHALLENGE.f19a);
            String string2 = bundle.getString(ch$b.CODE_CHALLENGE_METHOD.f19a);
            if (TextUtils.isEmpty(string)) {
                throw new AuthError("Must provide code challenge parameter.", AuthError.ERROR_TYPE.ERROR_MISSING_CODE_CHALLENGE);
            }
            bundleA = new Bundle();
            bundleA.putString("code_challenge", string);
            bundleA.putString("code_challenge_method", string2);
        } else {
            bundleA = this.c.a();
        }
        if (bundle.getString(ch$b.SCOPE_DATA.f19a) != null) {
            bundleA.putString("scope_data", bundle.getString(ch$b.SCOPE_DATA.f19a));
        }
        bundleA.putString(PaymentConstants.CLIENT_ID, bundle.getString(ch$b.CLIENT_ID.f19a));
        return bundleA;
    }

    private void t(Context context, String str, String str2, Bundle bundle, Bundle bundle2, n nVar) {
        h(context, str, str2, bundle, false, null, new p0(), new z1(), bundle2, new b(this, nVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(AuthorizeRequest authorizeRequest, Context context, String str, String[] strArr, n nVar, Bundle bundle, ag agVar) throws AuthError {
        bundle.getBundle(ch$b.EXTRA_URL_PARAMS.f19a).remove(PaymentConstants.CLIENT_ID);
        v1.b(context).e(new e2(authorizeRequest, str, strArr, bundle, agVar, nVar), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle w(Context context, String[] strArr, a2 a2Var, Bundle bundle) throws AuthError, RemoteException {
        Bundle bundleD0 = a2Var.d0(bundle, context.getPackageName(), strArr);
        if (bundleD0 != null) {
            bundleD0.setClassLoader(context.getClassLoader());
        }
        return bundleD0;
    }

    public void u(AuthorizeRequest authorizeRequest, Context context, String str, String str2, String str3, String[] strArr, boolean z, p0 p0Var, n nVar, Bundle bundle) throws AuthError {
        Bundle bundle2 = bundle;
        if (e1.b()) {
            q1.h(d, "authorize started on main thread");
            throw new IllegalStateException("authorize started on main thread");
        }
        ag agVarA = new z1().a(str, context);
        List<ak> listF = p0Var.f(context);
        String[] strArrL = c2.l(context, strArr, listF);
        boolean z2 = bundle2.getBoolean(ch$b.SANDBOX.f19a, false);
        if (bundle2 == Bundle.EMPTY) {
            bundle2 = new Bundle();
        }
        Bundle bundle3 = bundle2;
        bundle3.putBoolean(ch$b.CHECK_API_KEY.f19a, false);
        bundle3.putBoolean(ch$b.RETURN_CODE.f19a, true);
        bundle3.putString(ch$a.REGION.f17a, com.amazon.identity.auth.device.api.authorization.a.b(context).getStringValue());
        bundle3.putString(ch$b.CLIENT_ID.f19a, str2);
        bundle3.putString(ch$b.SDK_VERSION.f19a, "LWAAndroidSDK3.0.1");
        try {
            bundle3.putBundle(ch$b.EXTRA_URL_PARAMS.f19a, r(bundle3));
            Bundle bundleP = Bundle.EMPTY;
            if (!z2 && (y1.e(context) || listF == null || listF.size() == 0)) {
                bundleP = p(context, strArrL, bundle3);
            }
            Bundle bundle4 = bundleP;
            if (bundle4.containsKey("code") && !TextUtils.isEmpty(bundle4.getString("code"))) {
                if (bundle3.getBoolean(ch$b.GET_AUTH_CODE.f19a, false)) {
                    c2.j(bundle4.getString("code"), str2, str3, nVar);
                    return;
                } else {
                    t(context, str, this.c.b(), bundle4, bundle3, nVar);
                    y1.d(context, true);
                    return;
                }
            }
            if (!bundle4.containsKey("AUTH_ERROR_EXECEPTION") && !bundle4.containsKey(ch$b.AUTHORIZE.f19a) && !bundle4.containsKey(ch$b.CAUSE_ID.f19a)) {
                w.t(context).a();
                new Handler(Looper.getMainLooper()).post(new a(z, z2, authorizeRequest, context, str2, strArrL, nVar, bundle3, agVarA));
                return;
            }
            bundle4.setClassLoader(context.getClassLoader());
            if (bundle4.containsKey(ch$b.CAUSE_ID.f19a)) {
                nVar.a(bundle4);
                return;
            }
            if (bundle4.containsKey("AUTH_ERROR_EXECEPTION")) {
                nVar.b(AuthError.j(bundle4));
                return;
            }
            v.f(context);
            Bundle bundle5 = new Bundle();
            bundle5.putString(ch$b.AUTHORIZE.f19a, "authorized via service");
            nVar.onSuccess(bundle5);
        } catch (AuthError e2) {
            nVar.b(e2);
        }
    }
}
