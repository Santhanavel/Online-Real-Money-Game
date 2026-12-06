package com.amazon.apay.hardened.a;

import android.content.Context;
import android.content.Intent;
import androidx.work.n;
import androidx.work.t;
import b.c;
import com.amazon.apay.hardened.activity.APayBrowserActivity;
import com.amazon.apay.hardened.worker.StorePackageVersionWorker;
import in.juspay.hypersdk.core.PaymentConstants;
import org.json.JSONArray;
import timber.log.Timber;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static androidx.browser.customtabs.a a;

    public static class a extends Timber.Tree {
        public /* synthetic */ a(com.amazon.apay.hardened.a.a aVar) {
        }
    }

    public static void a(com.amazon.apay.hardened.external.model.a aVar, Intent intent) {
        intent.putExtra("COMPLETION_INTENT", aVar.f());
        intent.putExtra("CANCEL_INTENT", aVar.d());
        aVar.g().startActivity(intent);
    }

    public static void b(com.amazon.apay.hardened.external.model.a aVar, c cVar) {
        Timber.plant(new a(null));
        Timber.d("AmazonPayManager:init invoked: %s", new Object[]{cVar});
        u1.c.f(aVar.g());
        a = aVar.h();
        Context contextG = aVar.g();
        c1.b.c = t.j(contextG);
        c1.b.f1925b = new c1.c(contextG.getSharedPreferences("APAY_RECORDS", 0));
        c1.b.c.e(new n.a(StorePackageVersionWorker.class).b());
        c1.b.f1925b.c("events", new JSONArray().toString());
        c1.b.b("operation", cVar.name());
        c1.b.b("operationId", aVar.i());
        c1.b.b(PaymentConstants.CLIENT_ID_CAMEL, aVar.e());
    }

    public static void c(com.amazon.apay.hardened.external.model.a aVar, String str) {
        b(aVar, c.CHARGE);
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = String.valueOf(a != null);
        Timber.i("charge called with payUrl %s. Custom tab intent supplied: %s", objArr);
        u1.c.g(str);
        u1.c.a(aVar.f(), "CompletionIntent");
        Intent intent = new Intent(aVar.g(), (Class<?>) APayBrowserActivity.class);
        intent.putExtra("PAY_URL", str);
        intent.putExtra("operation", c.CHARGE);
        a(aVar, intent);
    }

    public static Intent d(com.amazon.apay.hardened.external.model.a aVar, String str) {
        b(aVar, c.GET_AUTHORIZATION_INTENT);
        Object[] objArr = new Object[1];
        objArr[0] = String.valueOf(a != null);
        Timber.i("getAuthorizationIntent called. Custom tab intent supplied: %s", objArr);
        u1.c.h(str, "Code Challenge");
        Intent intent = new Intent(aVar.g(), (Class<?>) APayBrowserActivity.class);
        intent.putExtra("codeChallenge", str);
        intent.putExtra("operation", c.GET_AUTHORIZATION_INTENT);
        return intent;
    }
}
