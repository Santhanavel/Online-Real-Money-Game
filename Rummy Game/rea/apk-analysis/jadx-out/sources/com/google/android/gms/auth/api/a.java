package com.google.android.gms.auth.api;

import android.os.Bundle;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final com.google.android.gms.common.api.a<C0219a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<GoogleSignInOptions> f3408b;
    public static final com.google.android.gms.auth.api.credentials.a c;
    public static final com.google.android.gms.common.api.a.g d = new com.google.android.gms.common.api.a.g();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g f3409e = new com.google.android.gms.common.api.a.g();
    private static final com.google.android.gms.common.api.a.AbstractC0221a f = new f();
    private static final com.google.android.gms.common.api.a.AbstractC0221a g = new g();

    /* JADX INFO: renamed from: com.google.android.gms.auth.api.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
    @Deprecated
    public static class C0219a implements com.google.android.gms.common.api.a.d {
        public static final C0219a d = new C0219a(new C0220a());
        private final String a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3410b;
        private final String c;

        /* JADX INFO: renamed from: com.google.android.gms.auth.api.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
        @Deprecated
        public static class C0220a {
            protected Boolean a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            protected String f3411b;

            public C0220a() {
                this.a = Boolean.FALSE;
            }

            public final C0220a a(String str) {
                this.f3411b = str;
                return this;
            }

            public C0220a(C0219a c0219a) {
                this.a = Boolean.FALSE;
                C0219a.d(c0219a);
                this.a = Boolean.valueOf(c0219a.f3410b);
                this.f3411b = c0219a.c;
            }
        }

        public C0219a(C0220a c0220a) {
            this.f3410b = c0220a.a.booleanValue();
            this.c = c0220a.f3411b;
        }

        static /* bridge */ /* synthetic */ String d(C0219a c0219a) {
            String str = c0219a.a;
            return null;
        }

        public final Bundle c() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", null);
            bundle.putBoolean("force_save_dialog", this.f3410b);
            bundle.putString("log_session_id", this.c);
            return bundle;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0219a)) {
                return false;
            }
            C0219a c0219a = (C0219a) obj;
            String str = c0219a.a;
            return p.b(null, null) && this.f3410b == c0219a.f3410b && p.b(this.c, c0219a.c);
        }

        public final String f() {
            return this.c;
        }

        public int hashCode() {
            return p.c(null, Boolean.valueOf(this.f3410b), this.c);
        }
    }

    static {
        com.google.android.gms.common.api.a<c> aVar = b.a;
        a = new com.google.android.gms.common.api.a<>("Auth.CREDENTIALS_API", f, d);
        f3408b = new com.google.android.gms.common.api.a<>("Auth.GOOGLE_SIGN_IN_API", g, f3409e);
        com.google.android.gms.auth.api.e.a aVar2 = b.f3412b;
        c = new p1.c.a.c.b.c.f();
    }
}
