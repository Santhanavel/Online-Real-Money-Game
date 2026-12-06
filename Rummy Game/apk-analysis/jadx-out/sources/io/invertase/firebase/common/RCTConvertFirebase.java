package io.invertase.firebase.common;

import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.firebase.h;
import com.google.firebase.j;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class RCTConvertFirebase {
    private static String TAG = "RCTConvertFirebase";

    public static Map<String, Object> firebaseAppToMap(h hVar) {
        String strN = hVar.n();
        j jVarO = hVar.o();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put("name", strN);
        map3.put("automaticDataCollectionEnabled", Boolean.valueOf(hVar.u()));
        map2.put("apiKey", jVarO.b());
        map2.put("appId", jVarO.c());
        map2.put("projectId", jVarO.g());
        map2.put("databaseURL", jVarO.d());
        map2.put("gaTrackingId", jVarO.e());
        map2.put("messagingSenderId", jVarO.f());
        map2.put("storageBucket", jVarO.h());
        map.put("options", map2);
        map.put("appConfig", map3);
        return map;
    }

    public static WritableMap firebaseAppToWritableMap(h hVar) {
        return Arguments.makeNativeMap(firebaseAppToMap(hVar));
    }

    public static WritableMap mapPutValue(String str, Object obj, WritableMap writableMap) {
        if (obj == null) {
            writableMap.putNull(str);
            return writableMap;
        }
        String name = obj.getClass().getName();
        switch (name) {
            case "java.lang.Boolean":
                writableMap.putBoolean(str, ((Boolean) obj).booleanValue());
                return writableMap;
            case "java.lang.Long":
                writableMap.putDouble(str, ((Long) obj).longValue());
                return writableMap;
            case "java.lang.Float":
                writableMap.putDouble(str, ((Float) obj).floatValue());
                return writableMap;
            case "java.lang.Double":
                writableMap.putDouble(str, ((Double) obj).doubleValue());
                return writableMap;
            case "java.lang.Integer":
                writableMap.putInt(str, ((Integer) obj).intValue());
                return writableMap;
            case "java.lang.String":
                writableMap.putString(str, (String) obj);
                return writableMap;
            case "org.json.JSONObject$1":
                writableMap.putString(str, obj.toString());
                return writableMap;
            default:
                if (List.class.isAssignableFrom(obj.getClass())) {
                    writableMap.putArray(str, Arguments.makeNativeArray((List) obj));
                } else if (Map.class.isAssignableFrom(obj.getClass())) {
                    WritableMap writableMapCreateMap = Arguments.createMap();
                    for (Map.Entry entry : ((Map) obj).entrySet()) {
                        mapPutValue((String) entry.getKey(), entry.getValue(), writableMapCreateMap);
                    }
                    writableMap.putMap(str, writableMapCreateMap);
                } else {
                    Log.d(TAG, "utils:mapPutValue:unknownType:" + name);
                    writableMap.putNull(str);
                }
                return writableMap;
        }
    }

    public static h readableMapToFirebaseApp(ReadableMap readableMap, ReadableMap readableMap2, Context context) {
        j.b bVar = new j.b();
        String string = readableMap2.getString("name");
        bVar.b(readableMap.getString("apiKey"));
        bVar.c(readableMap.getString("appId"));
        bVar.g(readableMap.getString("projectId"));
        bVar.d(readableMap.getString("databaseURL"));
        if (readableMap.hasKey("gaTrackingId")) {
            bVar.e(readableMap.getString("gaTrackingId"));
        }
        bVar.h(readableMap.getString("storageBucket"));
        bVar.f(readableMap.getString("messagingSenderId"));
        h hVarS = string.equals("[DEFAULT]") ? h.s(context, bVar.a()) : h.t(context, bVar.a(), string);
        if (readableMap2.hasKey("automaticDataCollectionEnabled")) {
            hVarS.D(readableMap2.getBoolean("automaticDataCollectionEnabled"));
        }
        if (readableMap2.hasKey("automaticResourceManagement")) {
            hVarS.B(readableMap2.getBoolean("automaticResourceManagement"));
        }
        return hVarS;
    }

    public static WritableMap readableMapToWritableMap(ReadableMap readableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.merge(readableMap);
        return writableMapCreateMap;
    }

    public static List<Object> toArrayList(ReadableArray readableArray) {
        return readableArray.toArrayList();
    }

    public static Map<String, Object> toHashMap(ReadableMap readableMap) {
        return readableMap.toHashMap();
    }
}
