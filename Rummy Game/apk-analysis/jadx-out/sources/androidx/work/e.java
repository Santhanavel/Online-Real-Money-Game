package androidx.work;

import android.app.Notification;

/* JADX INFO: compiled from: ForegroundInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1762b;
    private final Notification c;

    public e(int i, Notification notification, int i2) {
        this.a = i;
        this.c = notification;
        this.f1762b = i2;
    }

    public int a() {
        return this.f1762b;
    }

    public Notification b() {
        return this.c;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.a == eVar.a && this.f1762b == eVar.f1762b) {
            return this.c.equals(eVar.c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.a * 31) + this.f1762b) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.f1762b + ", mNotification=" + this.c + '}';
    }
}
