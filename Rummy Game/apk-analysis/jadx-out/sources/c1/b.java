package c1;

import androidx.work.t;
import org.json.JSONArray;
import org.json.JSONException;
import timber.log.Timber;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f1925b;
    public static t c;

    public static void a(String str) {
        try {
            JSONArray jSONArray = new JSONArray(f1925b.a("events"));
            jSONArray.put(str);
            f1925b.c("events", jSONArray.toString());
        } catch (JSONException e2) {
            Timber.e(e2, "RecordManager:addEvent failed for event: %s", new Object[]{str});
            f1925b.d("events");
        }
    }

    public static void b(String str, String str2) {
        f1925b.c(str, str2);
    }

    public static String c(String str) {
        return f1925b.a(str);
    }
}
