package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import defpackage.ch$b;
import defpackage.ch$c;
import defpackage.l2;
import defpackage.q1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class User {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f2161b = "com.amazon.identity.auth.device.api.authorization.User";
    private final Map<String, String> a;

    enum a {
        NAME("name"),
        EMAIL("email"),
        USER_ID("user_id"),
        POSTAL_CODE("postal_code");


        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public final String f27a;

        a(String str) {
            this.f27a = str;
        }
    }

    static class b implements com.amazon.identity.auth.device.c.a {
        final /* synthetic */ com.amazon.identity.auth.device.a.a a;

        b(com.amazon.identity.auth.device.a.a aVar) {
            this.a = aVar;
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            this.a.b(authError);
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: d */
        public void onSuccess(Bundle bundle) {
            this.a.onSuccess(User.a(bundle.getBundle(ch$b.PROFILE.f19a)));
        }
    }

    User(Map<String, String> map) {
        this.a = map;
    }

    static User a(Bundle bundle) {
        HashMap map = new HashMap(bundle.size());
        for (String str : bundle.keySet()) {
            map.put(str, bundle.getString(str));
        }
        return new User(map);
    }

    private static void b(Context context, l2 l2Var, com.amazon.identity.auth.device.a.a<User, AuthError> aVar) {
        q1.i(f2161b, context.getPackageName() + " calling fetch");
        Bundle bundle = new Bundle();
        bundle.putBoolean(ch$c.FAIL_ON_INSUFFICIENT_SCOPE.f21a, true);
        l2Var.f(context, bundle, new b(aVar));
    }

    public static void c(Context context, com.amazon.identity.auth.device.a.a<User, AuthError> aVar) {
        b(context, l2.h(context), aVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || User.class != obj.getClass()) {
            return false;
        }
        Map<String, String> map = this.a;
        Map<String, String> map2 = ((User) obj).a;
        if (map == null) {
            if (map2 != null) {
                return false;
            }
        } else if (!map.equals(map2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Map<String, String> map = this.a;
        return 31 + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return String.format("%s={userInfo=%s}", super.toString(), this.a);
    }
}
