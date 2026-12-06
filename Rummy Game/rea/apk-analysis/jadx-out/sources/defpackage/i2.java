package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;

/* JADX INFO: loaded from: classes3.dex */
public final class i2 {
    private static final String a = "i2";

    static class a implements n {
        final /* synthetic */ n a;

        a(n nVar) {
            this.a = nVar;
        }

        @Override // defpackage.n
        public void a(Bundle bundle) {
            q1.j(i2.a, "Code for Token Exchange Cancel");
            n nVar = this.a;
            if (nVar != null) {
                nVar.a(bundle);
            }
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            q1.j(i2.a, "Code for Token Exchange Error. " + authError.getMessage());
            n nVar = this.a;
            if (nVar != null) {
                nVar.b(authError);
            }
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: d */
        public void onSuccess(Bundle bundle) {
            q1.j(i2.a, "Code for Token Exchange success");
            n nVar = this.a;
            if (nVar != null) {
                nVar.onSuccess(bundle);
            }
        }
    }

    public static void b(Context context, Uri uri, String[] strArr, boolean z, n nVar) {
        h2 h2Var = new h2();
        q1.b(a, "Received response from WebBroswer for OAuth2 flow", "response=" + uri.toString());
        try {
            Bundle bundleA = h2Var.a(uri, strArr);
            if (bundleA.containsKey(ch$b.CAUSE_ID.f19a)) {
                nVar.a(bundleA);
                return;
            }
            if (bundleA.getBoolean(ch$b.GET_AUTH_CODE.f19a, false)) {
                c2.j(bundleA.getString("code"), l2.h(context).c(), l2.h(context).d(context), nVar);
            } else {
                Bundle bundle = new Bundle();
                bundle.putBoolean(ch$a.RETURN_ACCESS_TOKEN.f17a, z);
                new c2().h(context, context.getPackageName(), j2.e().b(), bundleA, false, null, new p0(), new z1(), bundle, new a(nVar));
            }
        } catch (AuthError e2) {
            if (nVar != null) {
                nVar.b(e2);
            }
        }
    }
}
