package com.google.firebase.components;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ComponentRuntime.java */
/* JADX INFO: loaded from: classes2.dex */
public class s extends m implements com.google.firebase.k.a {
    private static final com.google.firebase.m.b<Set<Object>> g = new com.google.firebase.m.b() { // from class: com.google.firebase.components.l
        @Override // com.google.firebase.m.b
        public final Object get() {
            return Collections.emptySet();
        }
    };
    private final Map<n<?>, com.google.firebase.m.b<?>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.m.b<?>> f4455b;
    private final Map<Class<?>, x<?>> c;
    private final List<com.google.firebase.m.b<r>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f4456e;
    private final AtomicReference<Boolean> f;

    /* JADX INFO: compiled from: ComponentRuntime.java */
    public static final class b {
        private final Executor a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<com.google.firebase.m.b<r>> f4457b = new ArrayList();
        private final List<n<?>> c = new ArrayList();

        b(Executor executor) {
            this.a = executor;
        }

        static /* synthetic */ r e(r rVar) {
            return rVar;
        }

        public b a(n<?> nVar) {
            this.c.add(nVar);
            return this;
        }

        public b b(final r rVar) {
            this.f4457b.add(new com.google.firebase.m.b() { // from class: com.google.firebase.components.d
                @Override // com.google.firebase.m.b
                public final Object get() {
                    return s.b.e(rVar);
                }
            });
            return this;
        }

        public b c(Collection<com.google.firebase.m.b<r>> collection) {
            this.f4457b.addAll(collection);
            return this;
        }

        public s d() {
            return new s(this.a, this.f4457b, this.c);
        }
    }

    public static b f(Executor executor) {
        return new b(executor);
    }

    private void g(List<n<?>> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<com.google.firebase.m.b<r>> it = this.d.iterator();
            while (it.hasNext()) {
                try {
                    r rVar = it.next().get();
                    if (rVar != null) {
                        list.addAll(rVar.getComponents());
                        it.remove();
                    }
                } catch (InvalidRegistrarException e2) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e2);
                }
            }
            if (this.a.isEmpty()) {
                t.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.a.keySet());
                arrayList2.addAll(list);
                t.a(arrayList2);
            }
            for (final n<?> nVar : list) {
                this.a.put(nVar, new w(new com.google.firebase.m.b() { // from class: com.google.firebase.components.e
                    @Override // com.google.firebase.m.b
                    public final Object get() {
                        return this.a.k(nVar);
                    }
                }));
            }
            arrayList.addAll(p(list));
            arrayList.addAll(q());
            o();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Runnable) it2.next()).run();
        }
        n();
    }

    private void h(Map<n<?>, com.google.firebase.m.b<?>> map, boolean z) {
        for (Map.Entry<n<?>, com.google.firebase.m.b<?>> entry : map.entrySet()) {
            n<?> key = entry.getKey();
            com.google.firebase.m.b<?> value = entry.getValue();
            if (key.i() || (key.j() && z)) {
                value.get();
            }
        }
        this.f4456e.e();
    }

    private static <T> List<T> j(Iterable<T> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void n() {
        Boolean bool = this.f.get();
        if (bool != null) {
            h(this.a, bool.booleanValue());
        }
    }

    private void o() {
        for (n<?> nVar : this.a.keySet()) {
            for (u uVar : nVar.c()) {
                if (uVar.g() && !this.c.containsKey(uVar.c())) {
                    this.c.put(uVar.c(), x.b(Collections.emptySet()));
                } else if (this.f4455b.containsKey(uVar.c())) {
                    continue;
                } else {
                    if (uVar.f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", nVar, uVar.c()));
                    }
                    if (!uVar.g()) {
                        this.f4455b.put(uVar.c(), y.b());
                    }
                }
            }
        }
    }

    private List<Runnable> p(List<n<?>> list) {
        ArrayList arrayList = new ArrayList();
        for (n<?> nVar : list) {
            if (nVar.k()) {
                final com.google.firebase.m.b<?> bVar = this.a.get(nVar);
                for (Class<? super Object> cls : nVar.e()) {
                    if (this.f4455b.containsKey(cls)) {
                        final y yVar = (y) this.f4455b.get(cls);
                        arrayList.add(new Runnable() { // from class: com.google.firebase.components.f
                            @Override // java.lang.Runnable
                            public final void run() {
                                yVar.g(bVar);
                            }
                        });
                    } else {
                        this.f4455b.put(cls, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List<Runnable> q() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry<n<?>, com.google.firebase.m.b<?>> entry : this.a.entrySet()) {
            n<?> key = entry.getKey();
            if (!key.k()) {
                com.google.firebase.m.b<?> value = entry.getValue();
                for (Class<? super Object> cls : key.e()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(value);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.c.containsKey(entry2.getKey())) {
                final x<?> xVar = this.c.get(entry2.getKey());
                for (final com.google.firebase.m.b bVar : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: com.google.firebase.components.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            xVar.a(bVar);
                        }
                    });
                }
            } else {
                this.c.put((Class) entry2.getKey(), x.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // com.google.firebase.components.o
    public synchronized <T> com.google.firebase.m.b<T> b(Class<T> cls) {
        z.c(cls, "Null interface requested.");
        return (com.google.firebase.m.b) this.f4455b.get(cls);
    }

    @Override // com.google.firebase.components.o
    public synchronized <T> com.google.firebase.m.b<Set<T>> c(Class<T> cls) {
        x<?> xVar = this.c.get(cls);
        if (xVar != null) {
            return xVar;
        }
        return (com.google.firebase.m.b<Set<T>>) g;
    }

    @Override // com.google.firebase.components.o
    public <T> com.google.firebase.m.a<T> e(Class<T> cls) {
        com.google.firebase.m.b<T> bVarB = b(cls);
        if (bVarB == null) {
            return y.b();
        }
        return bVarB instanceof y ? (y) bVarB : y.f(bVarB);
    }

    public void i(boolean z) {
        HashMap map;
        if (this.f.compareAndSet(null, Boolean.valueOf(z))) {
            synchronized (this) {
                map = new HashMap(this.a);
            }
            h(map, z);
        }
    }

    public /* synthetic */ Object k(n nVar) {
        return nVar.d().a(new a0(nVar, this));
    }

    private s(Executor executor, Iterable<com.google.firebase.m.b<r>> iterable, Collection<n<?>> collection) {
        this.a = new HashMap();
        this.f4455b = new HashMap();
        this.c = new HashMap();
        this.f = new AtomicReference<>();
        this.f4456e = new v(executor);
        ArrayList arrayList = new ArrayList();
        arrayList.add(n.n(this.f4456e, v.class, com.google.firebase.l.d.class, com.google.firebase.l.c.class));
        arrayList.add(n.n(this, com.google.firebase.k.a.class, new Class[0]));
        for (n<?> nVar : collection) {
            if (nVar != null) {
                arrayList.add(nVar);
            }
        }
        this.d = j(iterable);
        g(arrayList);
    }
}
