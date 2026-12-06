package in.juspay.juspayppsafemode;

import android.content.Context;
import android.content.Intent;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static void a(Context context, String str, String str2, JSONObject jSONObject) {
        Intent intent = new Intent(GlobalConstants.INTENT_LOG_ACTION);
        intent.putExtra("key", str);
        intent.putExtra("label", str2);
        intent.putExtra("value", jSONObject.toString());
        u.f.a.a.b(context).d(intent);
    }
}
