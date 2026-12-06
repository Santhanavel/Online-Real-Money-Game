package com.xiaomi.push;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class cy {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f290a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private List<cr> f291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5412b;
    private String c;
    private String d;

    public static class a {
        public static final a a = new a("internal-server-error");

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f5413b = new a("forbidden");
        public static final a c = new a("bad-request");
        public static final a d = new a("conflict");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f5414e = new a("feature-not-implemented");
        public static final a f = new a("gone");
        public static final a g = new a("item-not-found");
        public static final a h = new a("jid-malformed");
        public static final a i = new a("not-acceptable");
        public static final a j = new a("not-allowed");
        public static final a k = new a("not-authorized");
        public static final a l = new a("payment-required");
        public static final a m = new a("recipient-unavailable");
        public static final a n = new a("redirect");
        public static final a o = new a("registration-required");
        public static final a p = new a("remote-server-error");
        public static final a q = new a("remote-server-not-found");
        public static final a r = new a("remote-server-timeout");
        public static final a s = new a("resource-constraint");

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public static final a f5415t = new a("service-unavailable");

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final a f5416u = new a("subscription-required");
        public static final a v = new a("undefined-condition");
        public static final a w = new a("unexpected-request");
        public static final a x = new a("request-timeout");

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f292a;

        public a(String str) {
            this.f292a = str;
        }

        public String toString() {
            return this.f292a;
        }
    }

    public cy(int i, String str, String str2, String str3, String str4, List<cr> list) {
        this.f291a = null;
        this.a = i;
        this.f290a = str;
        this.c = str2;
        this.f5412b = str3;
        this.d = str4;
        this.f291a = list;
    }

    public cy(Bundle bundle) {
        this.f291a = null;
        this.a = bundle.getInt("ext_err_code");
        if (bundle.containsKey("ext_err_type")) {
            this.f290a = bundle.getString("ext_err_type");
        }
        this.f5412b = bundle.getString("ext_err_cond");
        this.c = bundle.getString("ext_err_reason");
        this.d = bundle.getString("ext_err_msg");
        Parcelable[] parcelableArray = bundle.getParcelableArray("ext_exts");
        if (parcelableArray != null) {
            this.f291a = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                cr crVarA = cr.a((Bundle) parcelable);
                if (crVarA != null) {
                    this.f291a.add(crVarA);
                }
            }
        }
    }

    public cy(a aVar) {
        this.f291a = null;
        a(aVar);
        this.d = null;
    }

    private void a(a aVar) {
        this.f5412b = aVar.f292a;
    }

    public Bundle a() {
        Bundle bundle = new Bundle();
        String str = this.f290a;
        if (str != null) {
            bundle.putString("ext_err_type", str);
        }
        bundle.putInt("ext_err_code", this.a);
        String str2 = this.c;
        if (str2 != null) {
            bundle.putString("ext_err_reason", str2);
        }
        String str3 = this.f5412b;
        if (str3 != null) {
            bundle.putString("ext_err_cond", str3);
        }
        String str4 = this.d;
        if (str4 != null) {
            bundle.putString("ext_err_msg", str4);
        }
        List<cr> list = this.f291a;
        if (list != null) {
            Bundle[] bundleArr = new Bundle[list.size()];
            int i = 0;
            Iterator<cr> it = this.f291a.iterator();
            while (it.hasNext()) {
                Bundle bundleA = it.next().a();
                if (bundleA != null) {
                    bundleArr[i] = bundleA;
                    i++;
                }
            }
            bundle.putParcelableArray("ext_exts", bundleArr);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m276a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<error code=\"");
        sb.append(this.a);
        sb.append("\"");
        if (this.f290a != null) {
            sb.append(" type=\"");
            sb.append(this.f290a);
            sb.append("\"");
        }
        if (this.c != null) {
            sb.append(" reason=\"");
            sb.append(this.c);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f5412b != null) {
            sb.append("<");
            sb.append(this.f5412b);
            sb.append(" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\"/>");
        }
        if (this.d != null) {
            sb.append("<text xml:lang=\"en\" xmlns=\"urn:ietf:params:xml:ns:xmpp-stanzas\">");
            sb.append(this.d);
            sb.append("</text>");
        }
        Iterator<cr> it = m277a().iterator();
        while (it.hasNext()) {
            sb.append(it.next().d());
        }
        sb.append("</error>");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized List<cr> m277a() {
        if (this.f291a == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(this.f291a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f5412b;
        if (str != null) {
            sb.append(str);
        }
        sb.append("(");
        sb.append(this.a);
        sb.append(")");
        if (this.d != null) {
            sb.append(" ");
            sb.append(this.d);
        }
        return sb.toString();
    }
}
