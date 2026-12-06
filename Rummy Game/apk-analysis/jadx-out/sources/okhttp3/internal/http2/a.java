package okhttp3.internal.http2;

import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: Header.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final f2.i d = f2.i.f5612e.d(Constants.COLON_SEPARATOR);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f2.i f6627e = f2.i.f5612e.d(":status");
    public static final f2.i f = f2.i.f5612e.d(":method");
    public static final f2.i g = f2.i.f5612e.d(":path");
    public static final f2.i h = f2.i.f5612e.d(":scheme");
    public static final f2.i i = f2.i.f5612e.d(":authority");
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f2.i f6628b;
    public final f2.i c;

    public a(f2.i iVar, f2.i iVar2) {
        kotlin.u.d.l.e(iVar, "name");
        kotlin.u.d.l.e(iVar2, "value");
        this.f6628b = iVar;
        this.c = iVar2;
        this.a = iVar.v() + 32 + this.c.v();
    }

    public final f2.i a() {
        return this.f6628b;
    }

    public final f2.i b() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.u.d.l.a(this.f6628b, aVar.f6628b) && kotlin.u.d.l.a(this.c, aVar.c);
    }

    public int hashCode() {
        f2.i iVar = this.f6628b;
        int iHashCode = (iVar != null ? iVar.hashCode() : 0) * 31;
        f2.i iVar2 = this.c;
        return iHashCode + (iVar2 != null ? iVar2.hashCode() : 0);
    }

    public String toString() {
        return this.f6628b.z() + ": " + this.c.z();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(String str, String str2) {
        this(f2.i.f5612e.d(str), f2.i.f5612e.d(str2));
        kotlin.u.d.l.e(str, "name");
        kotlin.u.d.l.e(str2, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(f2.i iVar, String str) {
        this(iVar, f2.i.f5612e.d(str));
        kotlin.u.d.l.e(iVar, "name");
        kotlin.u.d.l.e(str, "value");
    }
}
