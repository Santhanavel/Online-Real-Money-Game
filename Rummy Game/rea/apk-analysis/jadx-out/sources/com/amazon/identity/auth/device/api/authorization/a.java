package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import defpackage.ch$a;
import defpackage.ch$b;
import defpackage.l2;
import defpackage.n;
import defpackage.q1;
import defpackage.y1;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final String a = "com.amazon.identity.auth.device.api.authorization.a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f2163b;

    /* JADX INFO: renamed from: com.amazon.identity.auth.device.api.authorization.a$a, reason: collision with other inner class name */
    static class C0112a implements n {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AuthorizeRequest f2164b;

        C0112a(Context context, AuthorizeRequest authorizeRequest) {
            this.a = context;
            this.f2164b = authorizeRequest;
        }

        @Override // defpackage.n
        public void a(Bundle bundle) {
            this.f2164b.f(new AuthCancellation(bundle));
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            this.f2164b.b(authError);
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: d */
        public void onSuccess(Bundle bundle) {
            Context context = this.a;
            AuthorizeRequest authorizeRequest = this.f2164b;
            b.i(context, bundle, authorizeRequest, authorizeRequest.x());
        }
    }

    public static void a(AuthorizeRequest authorizeRequest) {
        Context contextI = authorizeRequest.i();
        q1.i(a, contextI.getPackageName() + " calling authorize");
        List<d> listR = authorizeRequest.r();
        int size = listR.size();
        String[] strArr = new String[size];
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < size; i++) {
            d dVar = listR.get(i);
            String name = dVar.getName();
            strArr[i] = name;
            if (dVar.a() != null) {
                try {
                    jSONObject.put(name, dVar.a());
                } catch (JSONException e2) {
                    q1.c(a, "Unable to serialize scope data for scope \"" + name + "\"", dVar.a().toString(), e2);
                }
            }
        }
        Bundle bundle = new Bundle();
        if (jSONObject.length() > 0) {
            bundle.putString(ch$b.SCOPE_DATA.f19a, jSONObject.toString());
        }
        if (authorizeRequest.q() == AuthorizeRequest.GrantType.AUTHORIZATION_CODE) {
            bundle.putBoolean(ch$b.GET_AUTH_CODE.f19a, true);
        }
        if (authorizeRequest.o() != null) {
            bundle.putString(ch$b.CODE_CHALLENGE.f19a, authorizeRequest.o());
        }
        if (authorizeRequest.p() != null) {
            bundle.putString(ch$b.CODE_CHALLENGE_METHOD.f19a, authorizeRequest.p());
        }
        bundle.putBoolean(ch$a.RETURN_ACCESS_TOKEN.f17a, true);
        l2.h(contextI).g(authorizeRequest, contextI, strArr, bundle, new C0112a(contextI, authorizeRequest));
    }

    public static Region b(Context context) {
        return l2.h(context).b(context);
    }

    public static boolean c(Context context) {
        if (f2163b == null) {
            f2163b = Boolean.valueOf(y1.f(context));
        }
        return f2163b.booleanValue();
    }

    public static void d(Context context, Region region) {
        l2.h(context).j(context, region);
    }
}
