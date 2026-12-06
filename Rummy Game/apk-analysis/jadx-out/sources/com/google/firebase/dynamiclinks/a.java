package com.google.firebase.dynamiclinks;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: DynamicLink.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final Bundle a;

    /* JADX INFO: compiled from: DynamicLink.java */
    public static final class b {
        final Bundle a;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DynamicLink.java */
        public static final class C0266a {
            private final Bundle a;

            public C0266a(String str) {
                Bundle bundle = new Bundle();
                this.a = bundle;
                bundle.putString("apn", str);
            }

            public b a() {
                return new b(this.a);
            }

            public C0266a b(Uri uri) {
                this.a.putParcelable("afl", uri);
                return this;
            }

            public C0266a c(int i) {
                this.a.putInt("amv", i);
                return this;
            }
        }

        private b(Bundle bundle) {
            this.a = bundle;
        }
    }

    /* JADX INFO: compiled from: DynamicLink.java */
    public static final class c {
        private final com.google.firebase.dynamiclinks.internal.g a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f4667b;
        private final Bundle c;

        public c(com.google.firebase.dynamiclinks.internal.g gVar) {
            this.a = gVar;
            Bundle bundle = new Bundle();
            this.f4667b = bundle;
            bundle.putString("apiKey", gVar.h().o().b());
            Bundle bundle2 = new Bundle();
            this.c = bundle2;
            this.f4667b.putBundle("parameters", bundle2);
        }

        private void l() {
            if (this.f4667b.getString("apiKey") == null) {
                throw new IllegalArgumentException("Missing API key. Set with setApiKey().");
            }
        }

        public a a() {
            com.google.firebase.dynamiclinks.internal.g.j(this.f4667b);
            return new a(this.f4667b);
        }

        public Task<com.google.firebase.dynamiclinks.d> b() {
            l();
            return this.a.g(this.f4667b);
        }

        public Task<com.google.firebase.dynamiclinks.d> c(int i) {
            l();
            this.f4667b.putInt("suffix", i);
            return this.a.g(this.f4667b);
        }

        public c d(b bVar) {
            this.c.putAll(bVar.a);
            return this;
        }

        public c e(String str) {
            if (str.matches("(https:\\/\\/)?[a-z0-9]{3,}\\.app\\.goo\\.gl$") || str.matches("(https:\\/\\/)?[a-z0-9]{3,}\\.page\\.link$")) {
                this.f4667b.putString("domain", str.replace("https://", ""));
            }
            this.f4667b.putString("domainUriPrefix", str);
            return this;
        }

        public c f(d dVar) {
            this.c.putAll(dVar.a);
            return this;
        }

        public c g(e eVar) {
            this.c.putAll(eVar.a);
            return this;
        }

        public c h(f fVar) {
            this.c.putAll(fVar.a);
            return this;
        }

        public c i(Uri uri) {
            this.c.putParcelable("link", uri);
            return this;
        }

        public c j(g gVar) {
            this.c.putAll(gVar.a);
            return this;
        }

        public c k(h hVar) {
            this.c.putAll(hVar.a);
            return this;
        }
    }

    /* JADX INFO: compiled from: DynamicLink.java */
    public static final class d {
        Bundle a;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DynamicLink.java */
        public static final class C0267a {
            private final Bundle a = new Bundle();

            public d a() {
                return new d(this.a);
            }

            public C0267a b(String str) {
                this.a.putString("utm_campaign", str);
                return this;
            }

            public C0267a c(String str) {
                this.a.putString("utm_content", str);
                return this;
            }

            public C0267a d(String str) {
                this.a.putString("utm_medium", str);
                return this;
            }

            public C0267a e(String str) {
                this.a.putString("utm_source", str);
                return this;
            }

            public C0267a f(String str) {
                this.a.putString("utm_term", str);
                return this;
            }
        }

        private d(Bundle bundle) {
            this.a = bundle;
        }
    }

    /* JADX INFO: compiled from: DynamicLink.java */
    public static final class e {
        final Bundle a;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.a$e$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DynamicLink.java */
        public static final class C0268a {
            private final Bundle a;

            public C0268a(String str) {
                Bundle bundle = new Bundle();
                this.a = bundle;
                bundle.putString("ibi", str);
            }

            public e a() {
                return new e(this.a);
            }

            public C0268a b(String str) {
                this.a.putString("isi", str);
                return this;
            }

            public C0268a c(String str) {
                this.a.putString("ius", str);
                return this;
            }

            public C0268a d(Uri uri) {
                this.a.putParcelable("ifl", uri);
                return this;
            }

            public C0268a e(String str) {
                this.a.putString("ipbi", str);
                return this;
            }

            public C0268a f(Uri uri) {
                this.a.putParcelable("ipfl", uri);
                return this;
            }

            public C0268a g(String str) {
                this.a.putString("imv", str);
                return this;
            }
        }

        private e(Bundle bundle) {
            this.a = bundle;
        }
    }

    /* JADX INFO: compiled from: DynamicLink.java */
    public static final class f {
        final Bundle a;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.a$f$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DynamicLink.java */
        public static final class C0269a {
            private final Bundle a = new Bundle();

            public f a() {
                return new f(this.a);
            }

            public C0269a b(String str) {
                this.a.putString("at", str);
                return this;
            }

            public C0269a c(String str) {
                this.a.putString("ct", str);
                return this;
            }

            public C0269a d(String str) {
                this.a.putString("pt", str);
                return this;
            }
        }

        private f(Bundle bundle) {
            this.a = bundle;
        }
    }

    /* JADX INFO: compiled from: DynamicLink.java */
    public static final class g {
        final Bundle a;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.a$g$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DynamicLink.java */
        public static final class C0270a {
            private final Bundle a = new Bundle();

            public g a() {
                return new g(this.a);
            }

            public C0270a b(boolean z) {
                this.a.putInt("efr", z ? 1 : 0);
                return this;
            }
        }

        private g(Bundle bundle) {
            this.a = bundle;
        }
    }

    /* JADX INFO: compiled from: DynamicLink.java */
    public static final class h {
        final Bundle a;

        /* JADX INFO: renamed from: com.google.firebase.dynamiclinks.a$h$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DynamicLink.java */
        public static final class C0271a {
            private final Bundle a = new Bundle();

            public h a() {
                return new h(this.a);
            }

            public C0271a b(String str) {
                this.a.putString("sd", str);
                return this;
            }

            public C0271a c(Uri uri) {
                this.a.putParcelable("si", uri);
                return this;
            }

            public C0271a d(String str) {
                this.a.putString("st", str);
                return this;
            }
        }

        private h(Bundle bundle) {
            this.a = bundle;
        }
    }

    a(Bundle bundle) {
        this.a = bundle;
    }

    public Uri a() {
        return com.google.firebase.dynamiclinks.internal.g.f(this.a);
    }
}
