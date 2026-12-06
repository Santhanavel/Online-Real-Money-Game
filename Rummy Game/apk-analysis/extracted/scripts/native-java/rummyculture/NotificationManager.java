package com.gameskraft.rummyculture;

import android.content.Context;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.google.firebase.messaging.v0;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationManager extends ReactContextBaseJavaModule {
    private Context context;

    NotificationManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = null;
        this.context = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NotificationManager";
    }

    @ReactMethod
    public void onMessageReceived(String str) {
        MyFirebaseMessagingService myFirebaseMessagingService = new MyFirebaseMessagingService();
        try {
            JSONObject jSONObject = new JSONObject(str);
            HashMap map = new HashMap();
            JSONArray jSONArrayNames = jSONObject.names();
            for (int i = 0; i < jSONArrayNames.length(); i++) {
                String string = jSONArrayNames.getString(i);
                map.put(string, jSONObject.getString(string));
            }
            v0.b bVar = new v0.b("notification");
            bVar.d(map);
            myFirebaseMessagingService.onMessageReceived(bVar.b());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
