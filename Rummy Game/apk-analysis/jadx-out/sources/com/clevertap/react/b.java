package com.clevertap.react;

import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: CleverTapUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static WritableMap a(Map<String, ? extends Object> map) {
        String string;
        JSONObject jSONObject = map != null ? new JSONObject(map) : new JSONObject();
        WritableMap writableMapCreateMap = Arguments.createMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String string2 = null;
            try {
                string = itKeys.next().toString();
                try {
                    string2 = jSONObject.get(string).toString();
                } catch (Throwable th) {
                    th = th;
                    Log.e("CleverTapUtils", th.getLocalizedMessage());
                }
            } catch (Throwable th2) {
                th = th2;
                string = null;
            }
            if (string != null && string2 != null) {
                writableMapCreateMap.putString(string, string2);
            }
        }
        return writableMapCreateMap;
    }
}
