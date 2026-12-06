package com.bumptech.glide.load.j;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LazyHeaders.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<i>> f2320b;
    private volatile Map<String, String> c;

    /* JADX INFO: compiled from: LazyHeaders.java */
    public static final class a {
        private static final String d = g();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Map<String, List<i>> f2321e;
        private boolean a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, List<i>> f2322b = f2321e;
        private boolean c = true;

        static {
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(d)) {
                map.put("User-Agent", Collections.singletonList(new b(d)));
            }
            f2321e = Collections.unmodifiableMap(map);
        }

        private Map<String, List<i>> d() {
            HashMap map = new HashMap(this.f2322b.size());
            for (Map.Entry<String, List<i>> entry : this.f2322b.entrySet()) {
                map.put(entry.getKey(), new ArrayList(entry.getValue()));
            }
            return map;
        }

        private void e() {
            if (this.a) {
                this.a = false;
                this.f2322b = d();
            }
        }

        private List<i> f(String str) {
            List<i> list = this.f2322b.get(str);
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            this.f2322b.put(str, arrayList);
            return arrayList;
        }

        static String g() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }

        public a a(String str, i iVar) {
            if (this.c && "User-Agent".equalsIgnoreCase(str)) {
                h(str, iVar);
                return this;
            }
            e();
            f(str).add(iVar);
            return this;
        }

        public a b(String str, String str2) {
            a(str, new b(str2));
            return this;
        }

        public j c() {
            this.a = true;
            return new j(this.f2322b);
        }

        public a h(String str, i iVar) {
            e();
            if (iVar == null) {
                this.f2322b.remove(str);
            } else {
                List<i> listF = f(str);
                listF.clear();
                listF.add(iVar);
            }
            if (this.c && "User-Agent".equalsIgnoreCase(str)) {
                this.c = false;
            }
            return this;
        }
    }

    /* JADX INFO: compiled from: LazyHeaders.java */
    static final class b implements i {
        private final String a;

        b(String str) {
            this.a = str;
        }

        @Override // com.bumptech.glide.load.j.i
        public String a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.a.equals(((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.a + "'}";
        }
    }

    j(Map<String, List<i>> map) {
        this.f2320b = Collections.unmodifiableMap(map);
    }

    private String b(List<i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strA = list.get(i).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    private Map<String, String> c() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f2320b.entrySet()) {
            String strB = b(entry.getValue());
            if (!TextUtils.isEmpty(strB)) {
                map.put(entry.getKey(), strB);
            }
        }
        return map;
    }

    @Override // com.bumptech.glide.load.j.h
    public Map<String, String> a() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.c = Collections.unmodifiableMap(c());
                }
            }
        }
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f2320b.equals(((j) obj).f2320b);
        }
        return false;
    }

    public int hashCode() {
        return this.f2320b.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f2320b + '}';
    }
}
