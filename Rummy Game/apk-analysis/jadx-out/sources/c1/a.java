package c1;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.apay.hardened.external.model.APayError;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;
import timber.log.Timber;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static a f1924b;
    public b a;

    public interface b {
        void a(String str, com.amazon.apay.hardened.external.model.a aVar) throws APayError;
    }

    public static class c implements b {
        public /* synthetic */ c(C0099a c0099a) {
        }

        public static /* synthetic */ boolean b(Context context) {
            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
            intent.setPackage("com.android.chrome");
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
            return listQueryIntentServices != null && listQueryIntentServices.size() > 0;
        }

        @Override // c1.a.b
        public void a(String str, com.amazon.apay.hardened.external.model.a aVar) throws APayError {
            c1.b.a("CustomTabInvoked");
            try {
                Context contextG = aVar.g();
                androidx.browser.customtabs.a aVarH = aVar.h();
                aVarH.a.setPackage("com.android.chrome");
                a.b(aVarH.a);
                aVarH.a(contextG, Uri.parse(str));
            } catch (Exception e2) {
                Timber.e(e2, "Unable to launch url on custom tab: %s", new Object[]{e2.getMessage()});
                throw new APayError(APayError.ErrorType.BROWSING_EXPERIENCE, "CustomTabError", "Unable to launch url on custom tab.", e2);
            } catch (NoSuchMethodError e3) {
                throw new APayError(APayError.ErrorType.BROWSING_EXPERIENCE, "CustomTabNoSuchMethodError", "The current version of chrome custom tabs being used by your application is not compatible with the sdk. Please use version 25+.", e3);
            }
        }
    }

    public static class d implements b {
        public /* synthetic */ d(C0099a c0099a) {
        }

        @Override // c1.a.b
        public void a(String str, com.amazon.apay.hardened.external.model.a aVar) throws APayError {
            c1.b.a("ExternalBrowserInvoked");
            try {
                Context contextG = aVar.g();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(268435456);
                intent.addFlags(1073741824);
                intent.putExtra("com.android.browser.application_id", contextG.getPackageName() + ".amazon.apay");
                a.b(intent);
                contextG.startActivity(intent);
            } catch (Exception e2) {
                Timber.e(e2, "Unable to launch url on browser: %s", new Object[]{e2.getMessage()});
                throw new APayError(APayError.ErrorType.BROWSING_EXPERIENCE, "ExternalBrowserError", "Unable to launch url on browser.", e2);
            }
        }
    }

    public a(b bVar) {
        this.a = bVar;
    }

    public static synchronized a a(Context context) {
        if (f1924b == null) {
            C0099a c0099a = null;
            if (c.b(context)) {
                c1.b.a("ChromeCustomTabsSupported");
                f1924b = new a(new c(c0099a));
            } else {
                c1.b.a("ChromeCustomTabsNotSupported");
                f1924b = new a(new d(c0099a));
            }
        }
        return f1924b;
    }

    public static /* synthetic */ void b(Intent intent) {
        Bundle bundle = new Bundle();
        bundle.putString("x-amz-sdk-version", "H.1.0.3");
        bundle.putString("x-amz-sdk-request-id", c1.b.c("operationId"));
        bundle.putString("x-amz-sdk-client-id", c1.b.c(PaymentConstants.CLIENT_ID_CAMEL));
        intent.putExtra("com.android.browser.headers", bundle);
    }

    public boolean c(com.amazon.apay.hardened.external.model.a aVar, String str) throws APayError {
        C0099a c0099a = null;
        if (aVar.h() == null || !c.b(aVar.g())) {
            this.a = new d(c0099a);
        } else if (!(this.a instanceof c)) {
            this.a = new c(c0099a);
        }
        try {
            this.a.a(str, aVar);
            c1.b.a("OpenUrlSuccess");
            return this.a instanceof c;
        } catch (APayError e2) {
            if (!(this.a instanceof c)) {
                throw e2;
            }
            Timber.w(e2, "Error while opening chrome custom tab, proceeding in device browser.", new Object[0]);
            c1.b.a("ExternalBrowserFallback");
            c1.b.a("ExternalBrowserInvoked");
            try {
                Context contextG = aVar.g();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(268435456);
                intent.addFlags(1073741824);
                intent.putExtra("com.android.browser.application_id", contextG.getPackageName() + ".amazon.apay");
                b(intent);
                contextG.startActivity(intent);
                return false;
            } catch (Exception e3) {
                Timber.e(e3, "Unable to launch url on browser: %s", new Object[]{e3.getMessage()});
                throw new APayError(APayError.ErrorType.BROWSING_EXPERIENCE, "ExternalBrowserError", "Unable to launch url on browser.", e3);
            }
        }
    }
}
