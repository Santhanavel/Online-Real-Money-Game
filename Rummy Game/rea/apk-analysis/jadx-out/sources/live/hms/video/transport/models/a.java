package live.hms.video.transport.models;

import kotlin.u.d.l;

/* JADX INFO: compiled from: ConnectParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6521b;
    private final String c;

    public a(String str, String str2, String str3) {
        l.e(str, "token");
        l.e(str2, "peerId");
        l.e(str3, "endpoint");
        this.a = str;
        this.f6521b = str2;
        this.c = str3;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.f6521b;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.a, aVar.a) && l.a(this.f6521b, aVar.f6521b) && l.a(this.c, aVar.c);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f6521b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "ConnectParameters(token=" + this.a + ", peerId=" + this.f6521b + ", endpoint=" + this.c + ')';
    }
}
