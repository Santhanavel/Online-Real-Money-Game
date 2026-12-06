package in.juspay.juspayppsafemode.c;

import android.util.Log;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, List<String>> f5672b;
    public final byte[] c;

    public b(int i, Map<String, List<String>> map, byte[] bArr) {
        this.a = i;
        this.f5672b = map;
        this.c = bArr;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("responseCode", this.a);
            jSONObject.put("responsePayload", this.c == null ? "null" : new String(this.c));
            jSONObject.put("headers", this.f5672b == null ? "{}" : this.f5672b);
        } catch (Exception e2) {
            Log.e("JuspayHttpResponse", "Error while converting JuspayHttpResponse to String", e2);
        }
        return jSONObject.toString();
    }
}
