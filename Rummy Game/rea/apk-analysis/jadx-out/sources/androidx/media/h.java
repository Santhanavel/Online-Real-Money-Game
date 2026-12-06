package androidx.media;

import android.text.TextUtils;

/* JADX INFO: compiled from: MediaSessionManagerImplBase.java */
/* JADX INFO: loaded from: classes.dex */
class h implements f {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1471b;
    private int c;

    h(String str, int i, int i2) {
        this.a = str;
        this.f1471b = i;
        this.c = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return TextUtils.equals(this.a, hVar.a) && this.f1471b == hVar.f1471b && this.c == hVar.c;
    }

    public int hashCode() {
        return androidx.core.util.c.b(this.a, Integer.valueOf(this.f1471b), Integer.valueOf(this.c));
    }
}
