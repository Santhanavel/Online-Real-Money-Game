package p1.b.g.a;

import android.graphics.PointF;
import android.graphics.Rect;
import android.net.Uri;
import com.facebook.fresco.ui.common.b;
import java.util.Map;

/* JADX INFO: compiled from: MiddlewareUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static b.a a(Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Rect rect, String str, PointF pointF, Map<String, Object> map4, Object obj, Uri uri) {
        b.a aVar = new b.a();
        if (rect != null) {
            rect.width();
            rect.height();
        }
        if (pointF != null) {
            float f = pointF.x;
            float f3 = pointF.y;
        }
        aVar.a = obj;
        aVar.f2768b = uri;
        return aVar;
    }
}
