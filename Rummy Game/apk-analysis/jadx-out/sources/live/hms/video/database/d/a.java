package live.hms.video.database.d;

import com.google.gson.annotations.SerializedName;
import defpackage.d;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: AnalyticsEntityModel.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    @SerializedName(PaymentConstants.TIMESTAMP)
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("event_id")
    private String f6161b;

    @SerializedName("device_id")
    private String c;

    @SerializedName("agent")
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName(PaymentConstants.PAYLOAD)
    private HashMap<String, Object> f6162e;

    @SerializedName("event")
    private String f;

    @SerializedName("session_id")
    private String g;

    @SerializedName("peer_id")
    private String h;

    @SerializedName("token")
    private String i;

    public a(long j, String str, String str2, String str3, HashMap<String, Object> map, String str4, String str5, String str6, String str7) {
        l.e(str, "eventId");
        l.e(str2, "deviceId");
        l.e(str3, "agent");
        l.e(map, PaymentConstants.PAYLOAD);
        l.e(str4, "eventName");
        l.e(str5, "sessionId");
        l.e(str6, "peerId");
        l.e(str7, "token");
        this.a = j;
        this.f6161b = str;
        this.c = str2;
        this.d = str3;
        this.f6162e = map;
        this.f = str4;
        this.g = str5;
        this.h = str6;
        this.i = str7;
    }

    public final String a() {
        return this.f6161b;
    }

    public final String b() {
        return this.f;
    }

    public final HashMap<String, Object> c() {
        return this.f6162e;
    }

    public final String d() {
        return this.h;
    }

    public final String e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && l.a(this.f6161b, aVar.f6161b) && l.a(this.c, aVar.c) && l.a(this.d, aVar.d) && l.a(this.f6162e, aVar.f6162e) && l.a(this.f, aVar.f) && l.a(this.g, aVar.g) && l.a(this.h, aVar.h) && l.a(this.i, aVar.i);
    }

    public final long f() {
        return this.a;
    }

    public final String g() {
        return this.i;
    }

    public final void h(String str) {
        l.e(str, "<set-?>");
        this.d = str;
    }

    public int hashCode() {
        return (((((((((((((((d.a(this.a) * 31) + this.f6161b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f6162e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    public final void i(String str) {
        l.e(str, "<set-?>");
        this.c = str;
    }

    public final void j(String str) {
        l.e(str, "<set-?>");
        this.f6161b = str;
    }

    public final void k(String str) {
        l.e(str, "<set-?>");
        this.f = str;
    }

    public final void l(HashMap<String, Object> map) {
        l.e(map, "<set-?>");
        this.f6162e = map;
    }

    public final void m(String str) {
        l.e(str, "<set-?>");
        this.h = str;
    }

    public final void n(String str) {
        l.e(str, "<set-?>");
        this.g = str;
    }

    public final void o(long j) {
        this.a = j;
    }

    public final void p(String str) {
        l.e(str, "<set-?>");
        this.i = str;
    }

    public String toString() {
        return "AnalyticsEntityModel(timestamp=" + this.a + ", eventId=" + this.f6161b + ", deviceId=" + this.c + ", agent=" + this.d + ", payload=" + this.f6162e + ", eventName=" + this.f + ", sessionId=" + this.g + ", peerId=" + this.h + ", token=" + this.i + ')';
    }

    public /* synthetic */ a(long j, String str, String str2, String str3, HashMap map, String str4, String str5, String str6, String str7, int i, g gVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, map, (i & 32) != 0 ? "" : str4, (i & 64) != 0 ? "" : str5, (i & 128) != 0 ? "" : str6, (i & 256) != 0 ? "" : str7);
    }

    public a() {
        this(0L, "", "", "", new HashMap(), "", "", "", null, 256, null);
    }
}
