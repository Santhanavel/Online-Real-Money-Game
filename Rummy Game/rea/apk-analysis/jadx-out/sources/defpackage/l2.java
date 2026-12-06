package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.api.authorization.Region;
import java.util.Arrays;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes3.dex */
public class l2 {
    private static final String c = "l2";
    private static final z1 d = new z1();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p0 f6058e = new p0();
    private static l2 f;
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ag f6059b;

    class a implements Runnable {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ n f6060b;
        final /* synthetic */ Bundle c;
        final /* synthetic */ AuthorizeRequest d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String[] f6061e;

        a(Context context, n nVar, Bundle bundle, AuthorizeRequest authorizeRequest, String[] strArr) {
            this.a = context;
            this.f6060b = nVar;
            this.c = bundle;
            this.d = authorizeRequest;
            this.f6061e = strArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!l2.this.k(this.a)) {
                this.f6060b.b(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
                return;
            }
            Bundle bundle = this.c == null ? new Bundle() : new Bundle(this.c);
            if (!bundle.containsKey(ch$b.SANDBOX.f19a)) {
                bundle.putBoolean(ch$b.SANDBOX.f19a, com.amazon.identity.auth.device.api.authorization.a.c(this.a));
            }
            try {
                new g().u(this.d, this.a, this.a.getPackageName(), l2.this.a, l2.this.d(this.a), this.f6061e, true, l2.f6058e, this.f6060b, bundle);
            } catch (AuthError e2) {
                this.f6060b.b(e2);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a1 f6062b;
        final /* synthetic */ Bundle c;

        class a implements com.amazon.identity.auth.device.c.a {
            a() {
            }

            @Override // com.amazon.identity.auth.device.a.a
            /* JADX INFO: renamed from: c */
            public void b(AuthError authError) {
                b.this.f6062b.b(authError);
            }

            @Override // com.amazon.identity.auth.device.a.a
            /* JADX INFO: renamed from: d */
            public void onSuccess(Bundle bundle) {
                b.this.f6062b.onSuccess(bundle);
            }
        }

        b(Context context, a1 a1Var, Bundle bundle) {
            this.a = context;
            this.f6062b = a1Var;
            this.c = bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!l2.this.k(this.a)) {
                this.f6062b.b(new AuthError("APIKey is invalid", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
                return;
            }
            Bundle bundle = this.c == null ? new Bundle() : new Bundle(this.c);
            if (!bundle.containsKey(ch$b.SANDBOX.f19a)) {
                bundle.putBoolean(ch$b.SANDBOX.f19a, com.amazon.identity.auth.device.api.authorization.a.c(this.a));
            }
            Context context = this.a;
            n2.f(context, context.getPackageName(), bundle, new a());
        }
    }

    public l2(Context context) {
        ag agVarA = d.a(context.getPackageName(), context);
        this.f6059b = agVarA;
        if (agVarA == null || agVarA.y() == null) {
            throw new IllegalArgumentException("Invalid API Key");
        }
        this.a = this.f6059b.y();
        i(context);
    }

    public static l2 h(Context context) {
        if (f == null) {
            synchronized (l2.class) {
                if (f == null) {
                    f = new l2(context);
                }
            }
        }
        return f;
    }

    private void i(Context context) {
        z zVar;
        String strC = k1.c(context, context.getPackageName());
        if ("development".equalsIgnoreCase(strC)) {
            zVar = z.DEVO;
        } else if (!"gamma".equalsIgnoreCase(strC)) {
            return;
        } else {
            zVar = z.PRE_PROD;
        }
        h1.d(zVar);
    }

    public Region b(Context context) {
        Region regionB = y1.b(context);
        return Region.AUTO == regionB ? new k2(context, this.f6059b).a() : regionB;
    }

    public String c() {
        return this.a;
    }

    public String d(Context context) {
        return d.c(context);
    }

    public Future<Bundle> f(Context context, Bundle bundle, com.amazon.identity.auth.device.c.a aVar) {
        q1.i(c, context.getPackageName() + " calling getProfile");
        a1 a1Var = new a1(aVar);
        e1.f5602b.execute(new b(context, a1Var, bundle));
        return a1Var;
    }

    public Future<Bundle> g(AuthorizeRequest authorizeRequest, Context context, String[] strArr, Bundle bundle, n nVar) {
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("scopes must not be null or empty!");
        }
        q1.i(c, context.getPackageName() + " calling authorize: scopes=" + Arrays.toString(strArr));
        e1.f5602b.execute(new a(context, nVar, bundle, authorizeRequest, strArr));
        return null;
    }

    public void j(Context context, Region region) {
        if (h1.a() != region) {
            y1.c(context, region);
            h1.c(region);
        }
    }

    public boolean k(Context context) {
        return d.e(context) && this.a != null;
    }
}
