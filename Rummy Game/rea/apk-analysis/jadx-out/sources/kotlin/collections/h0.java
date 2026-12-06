package kotlin.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: _Maps.kt */
/* JADX INFO: loaded from: classes3.dex */
public class h0 extends g0 {
    public static <K, V> List<kotlin.k<K, V>> q(Map<? extends K, ? extends V> map) {
        kotlin.u.d.l.e(map, "<this>");
        if (map.size() == 0) {
            return o.i();
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return o.i();
        }
        Map.Entry<? extends K, ? extends V> next = it.next();
        if (!it.hasNext()) {
            return n.d(new kotlin.k(next.getKey(), next.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new kotlin.k(next.getKey(), next.getValue()));
        do {
            Map.Entry<? extends K, ? extends V> next2 = it.next();
            arrayList.add(new kotlin.k(next2.getKey(), next2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }
}
