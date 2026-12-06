package androidx.core.app;

import android.app.Person;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: Person.java */
/* JADX INFO: loaded from: classes.dex */
public class m {
    CharSequence a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IconCompat f1186b;
    String c;
    String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f1187e;
    boolean f;

    /* JADX INFO: compiled from: Person.java */
    public static class a {
        CharSequence a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        IconCompat f1188b;
        String c;
        String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f1189e;
        boolean f;

        public m a() {
            return new m(this);
        }

        public a b(boolean z) {
            this.f1189e = z;
            return this;
        }

        public a c(IconCompat iconCompat) {
            this.f1188b = iconCompat;
            return this;
        }

        public a d(boolean z) {
            this.f = z;
            return this;
        }

        public a e(String str) {
            this.d = str;
            return this;
        }

        public a f(CharSequence charSequence) {
            this.a = charSequence;
            return this;
        }

        public a g(String str) {
            this.c = str;
            return this;
        }
    }

    m(a aVar) {
        this.a = aVar.a;
        this.f1186b = aVar.f1188b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.f1187e = aVar.f1189e;
        this.f = aVar.f;
    }

    public IconCompat a() {
        return this.f1186b;
    }

    public String b() {
        return this.d;
    }

    public CharSequence c() {
        return this.a;
    }

    public String d() {
        return this.c;
    }

    public boolean e() {
        return this.f1187e;
    }

    public boolean f() {
        return this.f;
    }

    public String g() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        if (this.a == null) {
            return "";
        }
        return "name:" + ((Object) this.a);
    }

    public Person h() {
        return new Person.Builder().setName(c()).setIcon(a() != null ? a().r() : null).setUri(d()).setKey(b()).setBot(e()).setImportant(f()).build();
    }

    public Bundle i() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.a);
        IconCompat iconCompat = this.f1186b;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.q() : null);
        bundle.putString("uri", this.c);
        bundle.putString("key", this.d);
        bundle.putBoolean("isBot", this.f1187e);
        bundle.putBoolean("isImportant", this.f);
        return bundle;
    }
}
