package com.xiaomi.push;

import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends cu {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f286a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private b f287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5407b;

    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public cw(Bundle bundle) {
        super(bundle);
        this.f287a = b.available;
        this.f5407b = null;
        this.a = RecyclerView.UNDEFINED_DURATION;
        this.f286a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f287a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.f5407b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f286a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    public cw(b bVar) {
        this.f287a = b.available;
        this.f5407b = null;
        this.a = RecyclerView.UNDEFINED_DURATION;
        this.f286a = null;
        a(bVar);
    }

    @Override // com.xiaomi.push.cu
    public Bundle a() {
        Bundle bundleA = super.a();
        b bVar = this.f287a;
        if (bVar != null) {
            bundleA.putString("ext_pres_type", bVar.toString());
        }
        String str = this.f5407b;
        if (str != null) {
            bundleA.putString("ext_pres_status", str);
        }
        int i = this.a;
        if (i != Integer.MIN_VALUE) {
            bundleA.putInt("ext_pres_prio", i);
        }
        a aVar = this.f286a;
        if (aVar != null && aVar != a.available) {
            bundleA.putString("ext_pres_mode", aVar.toString());
        }
        return bundleA;
    }

    @Override // com.xiaomi.push.cu
    /* JADX INFO: renamed from: a */
    public String mo272a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (j() != null) {
            sb.append(" id=\"");
            sb.append(j());
            sb.append("\"");
        }
        if (l() != null) {
            sb.append(" to=\"");
            sb.append(df.a(l()));
            sb.append("\"");
        }
        if (m() != null) {
            sb.append(" from=\"");
            sb.append(df.a(m()));
            sb.append("\"");
        }
        if (k() != null) {
            sb.append(" chid=\"");
            sb.append(df.a(k()));
            sb.append("\"");
        }
        if (this.f287a != null) {
            sb.append(" type=\"");
            sb.append(this.f287a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.f5407b != null) {
            sb.append("<status>");
            sb.append(df.a(this.f5407b));
            sb.append("</status>");
        }
        if (this.a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.a);
            sb.append("</priority>");
        }
        a aVar = this.f286a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f286a);
            sb.append("</show>");
        }
        sb.append(o());
        cy cyVarM273a = m273a();
        if (cyVarM273a != null) {
            sb.append(cyVarM273a.m276a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    public void a(int i) {
        if (i >= -128 && i <= 128) {
            this.a = i;
            return;
        }
        throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
    }

    public void a(a aVar) {
        this.f286a = aVar;
    }

    public void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException("Type cannot be null");
        }
        this.f287a = bVar;
    }

    public void a(String str) {
        this.f5407b = str;
    }
}
