package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: ContentInfoCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    final ClipData a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f1265b;
    final int c;
    final Uri d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Bundle f1266e;

    /* JADX INFO: compiled from: ContentInfoCompat.java */
    public static final class a {
        ClipData a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1267b;
        int c;
        Uri d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Bundle f1268e;

        public a(ClipData clipData, int i) {
            this.a = clipData;
            this.f1267b = i;
        }

        public c a() {
            return new c(this);
        }

        public a b(Bundle bundle) {
            this.f1268e = bundle;
            return this;
        }

        public a c(int i) {
            this.c = i;
            return this;
        }

        public a d(Uri uri) {
            this.d = uri;
            return this;
        }
    }

    c(a aVar) {
        ClipData clipData = aVar.a;
        androidx.core.util.g.e(clipData);
        this.a = clipData;
        int i = aVar.f1267b;
        androidx.core.util.g.b(i, 0, 3, "source");
        this.f1265b = i;
        int i2 = aVar.c;
        androidx.core.util.g.d(i2, 1);
        this.c = i2;
        this.d = aVar.d;
        this.f1266e = aVar.f1268e;
    }

    static String a(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    static String e(int i) {
        if (i == 0) {
            return "SOURCE_APP";
        }
        if (i == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i != 2) {
            return i != 3 ? String.valueOf(i) : "SOURCE_DRAG_AND_DROP";
        }
        return "SOURCE_INPUT_METHOD";
    }

    public ClipData b() {
        return this.a;
    }

    public int c() {
        return this.c;
    }

    public int d() {
        return this.f1265b;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("ContentInfoCompat{clip=");
        sb.append(this.a.getDescription());
        sb.append(", source=");
        sb.append(e(this.f1265b));
        sb.append(", flags=");
        sb.append(a(this.c));
        if (this.d == null) {
            str = "";
        } else {
            str = ", hasLinkUri(" + this.d.toString().length() + ")";
        }
        sb.append(str);
        sb.append(this.f1266e != null ? ", hasExtras" : "");
        sb.append("}");
        return sb.toString();
    }
}
