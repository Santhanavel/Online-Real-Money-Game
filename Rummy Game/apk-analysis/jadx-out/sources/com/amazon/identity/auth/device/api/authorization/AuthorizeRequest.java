package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AuthorizeRequest extends com.amazon.identity.auth.device.b.c<b, c, AuthCancellation, AuthError> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<d> f2158b;
    private GrantType c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2159e;
    private boolean f;

    public enum GrantType {
        ACCESS_TOKEN,
        AUTHORIZATION_CODE
    }

    public static final class a extends com.amazon.identity.auth.device.b.c.a<AuthorizeRequest> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AuthorizeRequest f2160b;

        public a(com.amazon.identity.auth.device.a.b.a aVar) {
            super(aVar);
            this.f2160b = new AuthorizeRequest(this.a);
        }

        public a a(d... dVarArr) {
            this.f2160b.n(dVarArr);
            return this;
        }

        public AuthorizeRequest b() {
            return this.f2160b;
        }

        public a c(GrantType grantType) {
            this.f2160b.u(grantType);
            return this;
        }

        public a d(boolean z) {
            this.f2160b.w(z);
            return this;
        }

        public a e(String str, String str2) {
            this.f2160b.v(str, str2);
            return this;
        }
    }

    AuthorizeRequest(com.amazon.identity.auth.device.a.b.a aVar) {
        super(aVar);
        this.f2158b = new LinkedList();
        this.c = GrantType.ACCESS_TOKEN;
        this.f = true;
    }

    @Override // com.amazon.identity.auth.device.b.a
    public final String e() {
        return "com.amazon.identity.auth.device.authorization.request.authorize";
    }

    @Override // com.amazon.identity.auth.device.b.c
    public final Class<b> j() {
        return b.class;
    }

    @Override // com.amazon.identity.auth.device.b.c
    public final Bundle l() {
        Bundle bundle = new Bundle();
        String[] strArr = new String[this.f2158b.size()];
        for (int i = 0; i < this.f2158b.size(); i++) {
            strArr[i] = this.f2158b.get(i).getName();
        }
        bundle.putStringArray("requestedScopes", strArr);
        bundle.putBoolean("shouldReturnUserData", x());
        return bundle;
    }

    public void n(d... dVarArr) {
        Collections.addAll(this.f2158b, dVarArr);
    }

    public String o() {
        return this.d;
    }

    public String p() {
        return this.f2159e;
    }

    public GrantType q() {
        return this.c;
    }

    public List<d> r() {
        return this.f2158b;
    }

    public void s(String str) {
        this.d = str;
    }

    public void t(String str) {
        this.f2159e = str;
    }

    public void u(GrantType grantType) {
        this.c = grantType;
    }

    public void v(String str, String str2) {
        s(str);
        t(str2);
    }

    public void w(boolean z) {
        this.f = z;
    }

    public boolean x() {
        return this.f;
    }
}
