package androidx.coordinatorlayout.widget;

import androidx.core.util.Pools$SimplePool;
import androidx.core.util.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import u.b.g;

/* JADX INFO: compiled from: DirectedAcyclicGraph.java */
/* JADX INFO: loaded from: classes.dex */
public final class a<T> {
    private final e<ArrayList<T>> a = new Pools$SimplePool(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<T, ArrayList<T>> f1137b = new g<>();
    private final ArrayList<T> c = new ArrayList<>();
    private final HashSet<T> d = new HashSet<>();

    private void e(T t2, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t2)) {
            return;
        }
        if (hashSet.contains(t2)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t2);
        ArrayList<T> arrayList2 = this.f1137b.get(t2);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                e(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t2);
        arrayList.add(t2);
    }

    private ArrayList<T> f() {
        ArrayList<T> arrayListB = this.a.b();
        return arrayListB == null ? new ArrayList<>() : arrayListB;
    }

    private void k(ArrayList<T> arrayList) {
        arrayList.clear();
        this.a.a(arrayList);
    }

    public void a(T t2, T t3) {
        if (!this.f1137b.containsKey(t2) || !this.f1137b.containsKey(t3)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListF = this.f1137b.get(t2);
        if (arrayListF == null) {
            arrayListF = f();
            this.f1137b.put(t2, arrayListF);
        }
        arrayListF.add(t3);
    }

    public void b(T t2) {
        if (this.f1137b.containsKey(t2)) {
            return;
        }
        this.f1137b.put(t2, null);
    }

    public void c() {
        int size = this.f1137b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM = this.f1137b.m(i);
            if (arrayListM != null) {
                k(arrayListM);
            }
        }
        this.f1137b.clear();
    }

    public boolean d(T t2) {
        return this.f1137b.containsKey(t2);
    }

    public List g(T t2) {
        return this.f1137b.get(t2);
    }

    public List<T> h(T t2) {
        int size = this.f1137b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM = this.f1137b.m(i);
            if (arrayListM != null && arrayListM.contains(t2)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f1137b.i(i));
            }
        }
        return arrayList;
    }

    public ArrayList<T> i() {
        this.c.clear();
        this.d.clear();
        int size = this.f1137b.size();
        for (int i = 0; i < size; i++) {
            e(this.f1137b.i(i), this.c, this.d);
        }
        return this.c;
    }

    public boolean j(T t2) {
        int size = this.f1137b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListM = this.f1137b.m(i);
            if (arrayListM != null && arrayListM.contains(t2)) {
                return true;
            }
        }
        return false;
    }
}
