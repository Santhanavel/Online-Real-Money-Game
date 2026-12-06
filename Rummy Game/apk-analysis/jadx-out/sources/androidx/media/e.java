package androidx.media;

import android.os.Build;

/* JADX INFO: compiled from: MediaSessionManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    f a;

    public e(String str, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.a = new g(str, i, i2);
        } else {
            this.a = new h(str, i, i2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            return this.a.equals(((e) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
