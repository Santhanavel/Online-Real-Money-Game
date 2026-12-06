package com.nimbusds.jose;

import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Header.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements Serializable {
    private static final Map<String, Object> f = Collections.unmodifiableMap(new HashMap());
    private final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f5075b;
    private final String c;
    private final Set<String> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Object> f5076e;

    protected c(a aVar, e eVar, String str, Set<String> set, Map<String, Object> map, com.nimbusds.jose.util.c cVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("The algorithm \"alg\" header parameter must not be null");
        }
        this.a = aVar;
        this.f5075b = eVar;
        this.c = str;
        if (set != null) {
            this.d = Collections.unmodifiableSet(new HashSet(set));
        } else {
            this.d = null;
        }
        if (map != null) {
            this.f5076e = Collections.unmodifiableMap(new HashMap(map));
        } else {
            this.f5076e = f;
        }
    }

    public static a c(d2.a.b.d dVar) throws ParseException {
        String strE = com.nimbusds.jose.util.e.e(dVar, "alg");
        if (strE.equals(a.f5074b.a())) {
            return a.f5074b;
        }
        return dVar.containsKey("enc") ? f.b(strE) : g.b(strE);
    }

    public a a() {
        return this.a;
    }

    public Set<String> b() {
        return this.d;
    }

    public d2.a.b.d d() {
        d2.a.b.d dVar = new d2.a.b.d(this.f5076e);
        dVar.put("alg", this.a.toString());
        e eVar = this.f5075b;
        if (eVar != null) {
            dVar.put("typ", eVar.toString());
        }
        String str = this.c;
        if (str != null) {
            dVar.put("cty", str);
        }
        Set<String> set = this.d;
        if (set != null && !set.isEmpty()) {
            dVar.put("crit", new ArrayList(this.d));
        }
        return dVar;
    }

    public String toString() {
        return d().toString();
    }
}
