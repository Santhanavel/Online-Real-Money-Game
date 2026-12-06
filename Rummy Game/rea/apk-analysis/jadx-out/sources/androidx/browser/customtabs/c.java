package androidx.browser.customtabs;

import android.os.IBinder;

/* JADX INFO: compiled from: CustomTabsSessionToken.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    final t.a.a.a a;

    c(t.a.a.a aVar) {
        this.a = aVar;
    }

    IBinder a() {
        return this.a.asBinder();
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            return ((c) obj).a().equals(this.a.asBinder());
        }
        return false;
    }

    public int hashCode() {
        return a().hashCode();
    }
}
