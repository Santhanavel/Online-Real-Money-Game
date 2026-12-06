package d2.a.a;

import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: BeansAccess.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d<T> {
    private static ConcurrentHashMap<Class<?>, d<?>> c = new ConcurrentHashMap<>();
    private HashMap<String, b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b[] f5584b;

    private static void a(d<?> dVar, HashMap<String, String> map) {
        if (map == null) {
            return;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            b bVar = ((d) dVar).a.get(entry.getValue());
            if (bVar != null) {
                map2.put(entry.getValue(), bVar);
            }
        }
        ((d) dVar).a.putAll(map2);
    }

    public static <P> d<P> c(Class<P> cls, j jVar) {
        String strConcat;
        d<P> dVar = (d) c.get(cls);
        if (dVar != null) {
            return dVar;
        }
        b[] bVarArrB = a.b(cls, jVar);
        String name = cls.getName();
        if (name.startsWith("java.util.")) {
            strConcat = "net.minidev.asm." + name + "AccAccess";
        } else {
            strConcat = name.concat("AccAccess");
        }
        i iVar = new i(cls.getClassLoader());
        Class<?> clsC = null;
        try {
            clsC = iVar.loadClass(strConcat);
        } catch (ClassNotFoundException unused) {
        }
        LinkedList<Class<?>> linkedListE = e(cls);
        if (clsC == null) {
            e eVar = new e(cls, bVarArrB, iVar);
            Iterator<Class<?>> it = linkedListE.iterator();
            while (it.hasNext()) {
                eVar.b(f.a.get(it.next()));
            }
            clsC = eVar.c();
        }
        try {
            d<P> dVar2 = (d) clsC.newInstance();
            dVar2.f(bVarArrB);
            c.putIfAbsent(cls, dVar2);
            Iterator<Class<?>> it2 = linkedListE.iterator();
            while (it2.hasNext()) {
                a(dVar2, f.f5587b.get(it2.next()));
            }
            return dVar2;
        } catch (Exception e2) {
            throw new RuntimeException("Error constructing accessor class: " + strConcat, e2);
        }
    }

    private static LinkedList<Class<?>> e(Class<?> cls) {
        LinkedList<Class<?>> linkedList = new LinkedList<>();
        while (cls != null && !cls.equals(Object.class)) {
            linkedList.addLast(cls);
            for (Class<?> cls2 : cls.getInterfaces()) {
                linkedList.addLast(cls2);
            }
            cls = cls.getSuperclass();
        }
        linkedList.addLast(Object.class);
        return linkedList;
    }

    public abstract Object b(T t2, int i);

    public b[] d() {
        return this.f5584b;
    }

    protected void f(b[] bVarArr) {
        this.f5584b = bVarArr;
        this.a = new HashMap<>();
        int length = bVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            b bVar = bVarArr[i];
            bVar.d = i2;
            this.a.put(bVar.b(), bVar);
            i++;
            i2++;
        }
    }
}
