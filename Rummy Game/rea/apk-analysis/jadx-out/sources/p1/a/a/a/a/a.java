package p1.a.a.a.a;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.amazon.identity.auth.device.AuthError;
import defpackage.q1;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6907b = "p1.a.a.a.a.a";
    private static a c;
    private b a;

    interface b {
        void a(String str, com.amazon.identity.auth.device.a.b.a aVar) throws AuthError;
    }

    static class c implements b {
        private static final String a = "p1.a.a.a.a.a$c";

        private c() {
        }

        private androidx.browser.customtabs.a b(com.amazon.identity.auth.device.a.b.a aVar) {
            androidx.browser.customtabs.a aVarI = aVar.i();
            aVarI.a.setPackage("com.android.chrome");
            return aVarI;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean d(Context context) {
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
            intent.setPackage("com.android.chrome");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            return (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) ? false : true;
        }

        @Override // p1.a.a.a.a.a.b
        public void a(String str, com.amazon.identity.auth.device.a.b.a aVar) throws AuthError {
            q1.i(a, "Starting custom tab");
            try {
                b(aVar).a(aVar.h(), Uri.parse(str));
            } catch (Exception e2) {
                throw new AuthError("Unable to Launch custom tab.", e2, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
            } catch (NoSuchMethodError e3) {
                throw new AuthError("The current version of chrome custom tabs being used by your application is not compatible with the sdk. Please use version 25+.", e3, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
            }
        }
    }

    static class d implements b {
        private static final String a = "p1.a.a.a.a.a$d";

        private d() {
        }

        private Intent b(String str, Context context) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
            intent.addFlags(1073741824);
            intent.putExtra("com.android.browser.application_id", context.getPackageName() + ".amazon.auth");
            return intent;
        }

        @Override // p1.a.a.a.a.a.b
        public void a(String str, com.amazon.identity.auth.device.a.b.a aVar) throws AuthError {
            q1.i(a, "Starting External Browser");
            try {
                Context contextH = aVar.h();
                contextH.startActivity(b(str, contextH));
            } catch (Exception e2) {
                q1.h(a, "Unable to Launch Browser: " + e2.getMessage());
                throw new AuthError("Unable to Launch Browser.", e2, AuthError.ERROR_TYPE.ERROR_UNKNOWN);
            }
        }
    }

    private a(b bVar) {
        this.a = bVar;
    }

    public static synchronized a a(Context context) {
        if (c == null) {
            c = c.d(context) ? new a(new c()) : new a(new d());
        }
        return c;
    }

    public void b(com.amazon.identity.auth.device.a.b.a aVar, String str) throws AuthError {
        b dVar;
        try {
            if (aVar.i() != null && aVar.j() != null && c.d(aVar.h())) {
                if (!(this.a instanceof c)) {
                    dVar = new c();
                }
                this.a.a(str, aVar);
                return;
            }
            dVar = new d();
            this.a.a(str, aVar);
            return;
        } catch (AuthError e2) {
            if (!(this.a instanceof c)) {
                throw e2;
            }
            q1.e(f6907b, "Error while opening chrome custom tab, Proceeding in device browser", e2);
            d dVar2 = new d();
            this.a = dVar2;
            dVar2.a(str, aVar);
            return;
        }
        this.a = dVar;
    }
}
