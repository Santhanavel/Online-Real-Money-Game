package kotlin.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Maps.kt */
/* JADX INFO: loaded from: classes3.dex */
public class g0 extends f0 {
    public static <K, V> Map<K, V> d() {
        return z.a;
    }

    public static <K, V> HashMap<K, V> e(kotlin.k<? extends K, ? extends V>... kVarArr) {
        kotlin.u.d.l.e(kVarArr, "pairs");
        HashMap<K, V> map = new HashMap<>(f0.a(kVarArr.length));
        j(map, kVarArr);
        return map;
    }

    public static <K, V> Map<K, V> f(kotlin.k<? extends K, ? extends V>... kVarArr) {
        kotlin.u.d.l.e(kVarArr, "pairs");
        if (kVarArr.length <= 0) {
            return d();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(f0.a(kVarArr.length));
        o(kVarArr, linkedHashMap);
        return linkedHashMap;
    }

    public static <K, V> Map<K, V> g(kotlin.k<? extends K, ? extends V>... kVarArr) {
        kotlin.u.d.l.e(kVarArr, "pairs");
        LinkedHashMap linkedHashMap = new LinkedHashMap(f0.a(kVarArr.length));
        j(linkedHashMap, kVarArr);
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> h(Map<K, ? extends V> map) {
        kotlin.u.d.l.e(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : f0.c(map);
        }
        return d();
    }

    public static final <K, V> void i(Map<? super K, ? super V> map, Iterable<? extends kotlin.k<? extends K, ? extends V>> iterable) {
        kotlin.u.d.l.e(map, "<this>");
        kotlin.u.d.l.e(iterable, "pairs");
        for (kotlin.k<? extends K, ? extends V> kVar : iterable) {
            map.put(kVar.a(), kVar.b());
        }
    }

    public static final <K, V> void j(Map<? super K, ? super V> map, kotlin.k<? extends K, ? extends V>[] kVarArr) {
        kotlin.u.d.l.e(map, "<this>");
        kotlin.u.d.l.e(kVarArr, "pairs");
        int length = kVarArr.length;
        int i = 0;
        while (i < length) {
            kotlin.k<? extends K, ? extends V> kVar = kVarArr[i];
            i++;
            map.put(kVar.a(), kVar.b());
        }
    }

    public static <K, V> Map<K, V> k(Iterable<? extends kotlin.k<? extends K, ? extends V>> iterable) {
        kotlin.u.d.l.e(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            l(iterable, linkedHashMap);
            return h(linkedHashMap);
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return d();
        }
        if (size == 1) {
            return f0.b(iterable instanceof List ? (kotlin.k<? extends K, ? extends V>) ((List) iterable).get(0) : iterable.iterator().next());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(f0.a(collection.size()));
        l(iterable, linkedHashMap2);
        return linkedHashMap2;
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M l(Iterable<? extends kotlin.k<? extends K, ? extends V>> iterable, M m) {
        kotlin.u.d.l.e(iterable, "<this>");
        kotlin.u.d.l.e(m, "destination");
        i(m, iterable);
        return m;
    }

    public static <K, V> Map<K, V> m(Map<? extends K, ? extends V> map) {
        kotlin.u.d.l.e(map, "<this>");
        int size = map.size();
        if (size != 0) {
            return size != 1 ? p(map) : f0.c(map);
        }
        return d();
    }

    public static <K, V, M extends Map<? super K, ? super V>> M n(Map<? extends K, ? extends V> map, M m) {
        kotlin.u.d.l.e(map, "<this>");
        kotlin.u.d.l.e(m, "destination");
        m.putAll(map);
        return m;
    }

    public static final <K, V, M extends Map<? super K, ? super V>> M o(kotlin.k<? extends K, ? extends V>[] kVarArr, M m) {
        kotlin.u.d.l.e(kVarArr, "<this>");
        kotlin.u.d.l.e(m, "destination");
        j(m, kVarArr);
        return m;
    }

    public static <K, V> Map<K, V> p(Map<? extends K, ? extends V> map) {
        kotlin.u.d.l.e(map, "<this>");
        return new LinkedHashMap(map);
    }
}
