package live.hms.video.utils;

import in.juspay.hypersdk.core.Labels;
import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: HMSPermissionsChecker.kt */
/* JADX INFO: loaded from: classes3.dex */
final class e {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSException f6529b;

    public e(String str, HMSException hMSException) {
        kotlin.u.d.l.e(str, Labels.System.PERMISSION);
        kotlin.u.d.l.e(hMSException, "errorToThrow");
        this.a = str;
        this.f6529b = hMSException;
    }

    public final HMSException a() {
        return this.f6529b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.u.d.l.a(this.a, eVar.a) && kotlin.u.d.l.a(this.f6529b, eVar.f6529b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f6529b.hashCode();
    }

    public String toString() {
        return "CheckedPermissions(permission=" + this.a + ", errorToThrow=" + this.f6529b + ')';
    }
}
