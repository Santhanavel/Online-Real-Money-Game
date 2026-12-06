package com.bumptech.glide;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: GlideExperiments.java */
/* JADX INFO: loaded from: classes.dex */
public class f {
    private final Map<Class<?>, Object> a;

    /* JADX INFO: compiled from: GlideExperiments.java */
    static final class a {
        private final Map<Class<?>, Object> a = new HashMap();

        a() {
        }

        f b() {
            return new f(this);
        }
    }

    f(a aVar) {
        this.a = Collections.unmodifiableMap(new HashMap(aVar.a));
    }

    public boolean a(Class<? extends Object> cls) {
        return this.a.containsKey(cls);
    }
}
