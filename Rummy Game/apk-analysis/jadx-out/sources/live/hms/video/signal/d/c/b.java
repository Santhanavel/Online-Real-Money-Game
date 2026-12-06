package live.hms.video.signal.d.c;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.text.p;
import kotlin.u.d.l;
import live.hms.video.signal.HMSSignalMethod;
import live.hms.video.utils.g;

/* JADX INFO: compiled from: JsonRpcRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {

    @SerializedName("id")
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("method")
    private final String f6520b;

    @SerializedName("params")
    private final a c;

    @SerializedName("jsonrpc")
    private final String d;

    public b(String str, String str2, a aVar) {
        l.e(str, "id");
        l.e(str2, "method");
        l.e(aVar, "params");
        this.a = str;
        this.f6520b = str2;
        this.c = aVar;
        this.d = "2.0";
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.f6520b;
    }

    public final a c() {
        return this.c;
    }

    public final String d() {
        JsonObject jsonObject = new JsonObject();
        if (!p.q(a())) {
            jsonObject.addProperty("id", a());
        }
        jsonObject.addProperty("method", b());
        jsonObject.add("params", g.b(c()));
        jsonObject.addProperty("jsonrpc", "2.0");
        return g.a(jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.a, bVar.a) && l.a(this.f6520b, bVar.f6520b) && l.a(this.c, bVar.c);
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f6520b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "JsonRpcRequest(id=" + this.a + ", method=" + this.f6520b + ", params=" + this.c + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(HMSSignalMethod hMSSignalMethod, a aVar) {
        this("", hMSSignalMethod.toString(), aVar);
        l.e(hMSSignalMethod, "method");
        l.e(aVar, "params");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(String str, HMSSignalMethod hMSSignalMethod, a aVar) {
        this(str, hMSSignalMethod.toString(), aVar);
        l.e(str, "id");
        l.e(hMSSignalMethod, "method");
        l.e(aVar, "params");
    }
}
