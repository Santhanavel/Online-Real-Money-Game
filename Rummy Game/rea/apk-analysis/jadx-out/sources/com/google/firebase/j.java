package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.common.internal.u;
import com.google.android.gms.common.util.o;
import in.juspay.hypersdk.core.PaymentConstants;

/* JADX INFO: compiled from: FirebaseOptions.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4740b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f4741e;
    private final String f;
    private final String g;

    /* JADX INFO: compiled from: FirebaseOptions.java */
    public static final class b {
        private String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f4742b;
        private String c;
        private String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f4743e;
        private String f;
        private String g;

        public j a() {
            return new j(this.f4742b, this.a, this.c, this.d, this.f4743e, this.f, this.g);
        }

        public b b(String str) {
            r.h(str, "ApiKey must be set.");
            this.a = str;
            return this;
        }

        public b c(String str) {
            r.h(str, "ApplicationId must be set.");
            this.f4742b = str;
            return this;
        }

        public b d(String str) {
            this.c = str;
            return this;
        }

        public b e(String str) {
            this.d = str;
            return this;
        }

        public b f(String str) {
            this.f4743e = str;
            return this;
        }

        public b g(String str) {
            this.g = str;
            return this;
        }

        public b h(String str) {
            this.f = str;
            return this;
        }
    }

    public static j a(Context context) {
        u uVar = new u(context);
        String strA = uVar.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new j(strA, uVar.a("google_api_key"), uVar.a("firebase_database_url"), uVar.a("ga_trackingId"), uVar.a("gcm_defaultSenderId"), uVar.a("google_storage_bucket"), uVar.a(PaymentConstants.PROJECT_ID));
    }

    public String b() {
        return this.a;
    }

    public String c() {
        return this.f4740b;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return p.b(this.f4740b, jVar.f4740b) && p.b(this.a, jVar.a) && p.b(this.c, jVar.c) && p.b(this.d, jVar.d) && p.b(this.f4741e, jVar.f4741e) && p.b(this.f, jVar.f) && p.b(this.g, jVar.g);
    }

    public String f() {
        return this.f4741e;
    }

    public String g() {
        return this.g;
    }

    public String h() {
        return this.f;
    }

    public int hashCode() {
        return p.c(this.f4740b, this.a, this.c, this.d, this.f4741e, this.f, this.g);
    }

    public String toString() {
        p.a aVarD = p.d(this);
        aVarD.a("applicationId", this.f4740b);
        aVarD.a("apiKey", this.a);
        aVarD.a("databaseUrl", this.c);
        aVarD.a("gcmSenderId", this.f4741e);
        aVarD.a("storageBucket", this.f);
        aVarD.a("projectId", this.g);
        return aVarD.toString();
    }

    private j(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        r.o(!o.a(str), "ApplicationId must be set.");
        this.f4740b = str;
        this.a = str2;
        this.c = str3;
        this.d = str4;
        this.f4741e = str5;
        this.f = str6;
        this.g = str7;
    }
}
