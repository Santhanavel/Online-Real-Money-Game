package p1.d.a;

import com.nimbusds.jose.util.e;
import d2.a.b.d;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: JWTClaimsSet.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Serializable {
    private final Map<String, Object> a;

    /* JADX INFO: renamed from: p1.d.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JWTClaimsSet.java */
    public static class C0423a {
        private final Map<String, Object> a = new LinkedHashMap();

        public C0423a a(List<String> list) {
            this.a.put("aud", list);
            return this;
        }

        public a b() {
            return new a(this.a, null);
        }

        public C0423a c(String str, Object obj) {
            this.a.put(str, obj);
            return this;
        }

        public C0423a d(Date date) {
            this.a.put("exp", date);
            return this;
        }

        public C0423a e(Date date) {
            this.a.put("iat", date);
            return this;
        }

        public C0423a f(String str) {
            this.a.put("iss", str);
            return this;
        }

        public C0423a g(String str) {
            this.a.put("jti", str);
            return this;
        }

        public C0423a h(Date date) {
            this.a.put("nbf", date);
            return this;
        }

        public C0423a i(String str) {
            this.a.put("sub", str);
            return this;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("iss");
        hashSet.add("sub");
        hashSet.add("aud");
        hashSet.add("exp");
        hashSet.add("nbf");
        hashSet.add("iat");
        hashSet.add("jti");
        Collections.unmodifiableSet(hashSet);
    }

    private a(Map<String, Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        linkedHashMap.putAll(map);
    }

    public static a f(d dVar) throws ParseException {
        C0423a c0423a = new C0423a();
        for (String str : dVar.keySet()) {
            if (str.equals("iss")) {
                c0423a.f(e.e(dVar, "iss"));
            } else if (str.equals("sub")) {
                c0423a.i(e.e(dVar, "sub"));
            } else if (str.equals("aud")) {
                Object obj = dVar.get("aud");
                if (obj instanceof String) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(e.e(dVar, "aud"));
                    c0423a.a(arrayList);
                } else if (obj instanceof List) {
                    c0423a.a(e.g(dVar, "aud"));
                }
            } else if (str.equals("exp")) {
                c0423a.d(new Date(e.d(dVar, "exp") * 1000));
            } else if (str.equals("nbf")) {
                c0423a.h(new Date(e.d(dVar, "nbf") * 1000));
            } else if (str.equals("iat")) {
                c0423a.e(new Date(e.d(dVar, "iat") * 1000));
            } else if (str.equals("jti")) {
                c0423a.g(e.e(dVar, "jti"));
            } else {
                c0423a.c(str, dVar.get(str));
            }
        }
        return c0423a.b();
    }

    public List<String> a() {
        Object objB = b("aud");
        if (objB instanceof String) {
            return Collections.singletonList((String) objB);
        }
        try {
            List<String> listE = e("aud");
            return listE != null ? Collections.unmodifiableList(listE) : Collections.emptyList();
        } catch (ParseException unused) {
            return Collections.emptyList();
        }
    }

    public Object b(String str) {
        return this.a.get(str);
    }

    public Map<String, Object> c() {
        return Collections.unmodifiableMap(this.a);
    }

    public String[] d(String str) throws ParseException {
        if (b(str) == null) {
            return null;
        }
        try {
            List list = (List) b(str);
            int size = list.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                try {
                    strArr[i] = (String) list.get(i);
                } catch (ClassCastException unused) {
                    throw new ParseException("The \"" + str + "\" claim is not a list / JSON array of strings", 0);
                }
            }
            return strArr;
        } catch (ClassCastException unused2) {
            throw new ParseException("The \"" + str + "\" claim is not a list / JSON array", 0);
        }
    }

    public List<String> e(String str) throws ParseException {
        String[] strArrD = d(str);
        if (strArrD == null) {
            return null;
        }
        return Collections.unmodifiableList(Arrays.asList(strArrD));
    }

    public d g() {
        d dVar = new d();
        for (Map.Entry<String, Object> entry : this.a.entrySet()) {
            if (entry.getValue() instanceof Date) {
                dVar.put(entry.getKey(), Long.valueOf(com.nimbusds.jose.util.d.a((Date) entry.getValue())));
            } else if ("aud".equals(entry.getKey())) {
                List<String> listA = a();
                if (listA != null && !listA.isEmpty()) {
                    if (listA.size() == 1) {
                        dVar.put("aud", listA.get(0));
                    } else {
                        d2.a.b.a aVar = new d2.a.b.a();
                        aVar.addAll(listA);
                        dVar.put("aud", aVar);
                    }
                }
            } else if (entry.getValue() != null) {
                dVar.put(entry.getKey(), entry.getValue());
            }
        }
        return dVar;
    }

    public String toString() {
        return g().d();
    }

    /* synthetic */ a(Map map, a aVar) {
        this(map);
    }
}
