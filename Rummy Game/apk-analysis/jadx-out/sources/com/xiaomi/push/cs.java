package com.xiaomi.push;

import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cs extends cu {
    private a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Map<String, String> f278a;

    public static class a {
        public static final a a = new a("get");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5401b = new a("set");
        public static final a c = new a("result");
        public static final a d = new a("error");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f5402e = new a("command");

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f279a;

        private a(String str) {
            this.f279a = str;
        }

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            if (a.toString().equals(lowerCase)) {
                return a;
            }
            if (f5401b.toString().equals(lowerCase)) {
                return f5401b;
            }
            if (d.toString().equals(lowerCase)) {
                return d;
            }
            if (c.toString().equals(lowerCase)) {
                return c;
            }
            if (f5402e.toString().equals(lowerCase)) {
                return f5402e;
            }
            return null;
        }

        public String toString() {
            return this.f279a;
        }
    }

    public cs() {
        this.a = a.a;
        this.f278a = new HashMap();
    }

    public cs(Bundle bundle) {
        super(bundle);
        this.a = a.a;
        this.f278a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.a = a.a(bundle.getString("ext_iq_type"));
        }
    }

    @Override // com.xiaomi.push.cu
    public Bundle a() {
        Bundle bundleA = super.a();
        a aVar = this.a;
        if (aVar != null) {
            bundleA.putString("ext_iq_type", aVar.toString());
        }
        return bundleA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public a m271a() {
        return this.a;
    }

    @Override // com.xiaomi.push.cu
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String mo272a() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (j() != null) {
            sb.append("id=\"" + j() + "\" ");
        }
        if (l() != null) {
            sb.append("to=\"");
            sb.append(df.a(l()));
            sb.append("\" ");
        }
        if (m() != null) {
            sb.append("from=\"");
            sb.append(df.a(m()));
            sb.append("\" ");
        }
        if (k() != null) {
            sb.append("chid=\"");
            sb.append(df.a(k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f278a.entrySet()) {
            sb.append(df.a(entry.getKey()));
            sb.append("=\"");
            sb.append(df.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.a == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(m271a());
            str = "\">";
        }
        sb.append(str);
        String strB = b();
        if (strB != null) {
            sb.append(strB);
        }
        sb.append(o());
        cy cyVarM273a = m273a();
        if (cyVarM273a != null) {
            sb.append(cyVarM273a.m276a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    public void a(a aVar) {
        if (aVar == null) {
            aVar = a.a;
        }
        this.a = aVar;
    }

    public synchronized void a(Map<String, String> map) {
        this.f278a.putAll(map);
    }

    public String b() {
        return null;
    }
}
