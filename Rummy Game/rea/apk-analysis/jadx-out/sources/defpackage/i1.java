package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i1 {
    private static final String a = "i1";

    public static List<String> a(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                arrayList.add(jSONArrayOptJSONArray.getString(i));
            } catch (JSONException unused) {
                q1.i(a, str + " has no mapping in json, returning null array");
                return null;
            }
        }
        return arrayList;
    }

    public static String[] b(JSONObject jSONObject, String str) {
        List<String> listA = a(jSONObject, str);
        if (listA == null) {
            return null;
        }
        return (String[]) listA.toArray(new String[listA.size()]);
    }
}
