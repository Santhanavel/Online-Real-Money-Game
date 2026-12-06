package live.hms.video.database.b;

import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import kotlin.u.d.g;
import kotlin.u.d.l;
import live.hms.video.utils.h;

/* JADX INFO: compiled from: TypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final C0364a a = new C0364a(null);

    /* JADX INFO: renamed from: live.hms.video.database.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TypeConverter.kt */
    public static final class C0364a {

        /* JADX INFO: renamed from: live.hms.video.database.b.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TypeConverter.kt */
        public static final class C0365a extends TypeToken<HashMap<String, Object>> {
            C0365a() {
            }
        }

        private C0364a() {
        }

        public /* synthetic */ C0364a(g gVar) {
            this();
        }

        public final String a(HashMap<String, Object> map) {
            l.e(map, "value");
            String json = h.a.a().toJson(map);
            l.d(json, "GsonUtils.gson.toJson(value)");
            return json;
        }

        public final HashMap<String, Object> b(String str) {
            l.e(str, "value");
            Object objFromJson = h.a.a().fromJson(str, new C0365a().getType());
            l.d(objFromJson, "GsonUtils.gson.fromJson(value, object : TypeToken<HashMap<String, Any>>() {}.type)");
            return (HashMap) objFromJson;
        }
    }

    public static final String a(HashMap<String, Object> map) {
        return a.a(map);
    }

    public static final HashMap<String, Object> b(String str) {
        return a.b(str);
    }
}
