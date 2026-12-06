package live.hms.video.utils;

import com.google.gson.JsonObject;

/* JADX INFO: compiled from: ExtensionUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final <T> String a(T t2) {
        String json = h.a.a().toJson(t2);
        kotlin.u.d.l.d(json, "GsonUtils.gson.toJson(this)");
        return json;
    }

    public static final <T> JsonObject b(T t2) {
        JsonObject asJsonObject = h.a.a().toJsonTree(t2).getAsJsonObject();
        kotlin.u.d.l.d(asJsonObject, "GsonUtils.gson.toJsonTree(this).asJsonObject");
        return asJsonObject;
    }
}
