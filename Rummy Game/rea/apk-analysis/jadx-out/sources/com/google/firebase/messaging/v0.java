package com.google.firebase.messaging;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;

/* JADX INFO: compiled from: RemoteMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class v0 extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<v0> CREATOR = new w0();
    Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f4791b;
    private c c;

    /* JADX INFO: compiled from: RemoteMessage.java */
    public static class b {
        private final Bundle a = new Bundle();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<String, String> f4792b = new u.b.a();

        public b(String str) {
            if (!TextUtils.isEmpty(str)) {
                this.a.putString("google.to", str);
                return;
            }
            throw new IllegalArgumentException("Invalid to: " + str);
        }

        public b a(String str, String str2) {
            this.f4792b.put(str, str2);
            return this;
        }

        public v0 b() {
            Bundle bundle = new Bundle();
            for (Map.Entry<String, String> entry : this.f4792b.entrySet()) {
                bundle.putString(entry.getKey(), entry.getValue());
            }
            bundle.putAll(this.a);
            this.a.remove("from");
            return new v0(bundle);
        }

        public b c(String str) {
            this.a.putString("collapse_key", str);
            return this;
        }

        public b d(Map<String, String> map) {
            this.f4792b.clear();
            this.f4792b.putAll(map);
            return this;
        }

        public b e(String str) {
            this.a.putString("google.message_id", str);
            return this;
        }

        public b f(String str) {
            this.a.putString(PushMessageHelper.MESSAGE_TYPE, str);
            return this;
        }

        public b g(int i) {
            this.a.putString("google.ttl", String.valueOf(i));
            return this;
        }
    }

    /* JADX INFO: compiled from: RemoteMessage.java */
    public static class c {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f4793b;
        private final String[] c;
        private final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f4794e;
        private final String[] f;
        private final String g;
        private final String h;
        private final String i;
        private final String j;
        private final String k;
        private final String l;
        private final Uri m;
        private final String n;
        private final Integer o;
        private final Integer p;
        private final Integer q;

        private static String[] j(r0 r0Var, String str) {
            Object[] objArrG = r0Var.g(str);
            if (objArrG == null) {
                return null;
            }
            String[] strArr = new String[objArrG.length];
            for (int i = 0; i < objArrG.length; i++) {
                strArr[i] = String.valueOf(objArrG[i]);
            }
            return strArr;
        }

        public String a() {
            return this.d;
        }

        public String[] b() {
            return this.f;
        }

        public String c() {
            return this.f4794e;
        }

        public String d() {
            return this.l;
        }

        public String e() {
            return this.k;
        }

        public String f() {
            return this.j;
        }

        public String g() {
            return this.g;
        }

        public Uri h() {
            String str = this.h;
            if (str != null) {
                return Uri.parse(str);
            }
            return null;
        }

        public Uri i() {
            return this.m;
        }

        public Integer k() {
            return this.q;
        }

        public Integer l() {
            return this.o;
        }

        public String m() {
            return this.i;
        }

        public String n() {
            return this.n;
        }

        public String o() {
            return this.a;
        }

        public String[] p() {
            return this.c;
        }

        public String q() {
            return this.f4793b;
        }

        public Integer r() {
            return this.p;
        }

        private c(r0 r0Var) {
            this.a = r0Var.p("gcm.n.title");
            this.f4793b = r0Var.h("gcm.n.title");
            this.c = j(r0Var, "gcm.n.title");
            this.d = r0Var.p("gcm.n.body");
            this.f4794e = r0Var.h("gcm.n.body");
            this.f = j(r0Var, "gcm.n.body");
            this.g = r0Var.p("gcm.n.icon");
            this.i = r0Var.o();
            r0Var.p("gcm.n.tag");
            this.j = r0Var.p("gcm.n.color");
            this.k = r0Var.p("gcm.n.click_action");
            this.l = r0Var.p("gcm.n.android_channel_id");
            this.m = r0Var.f();
            this.h = r0Var.p("gcm.n.image");
            this.n = r0Var.p("gcm.n.ticker");
            this.o = r0Var.b("gcm.n.notification_priority");
            this.p = r0Var.b("gcm.n.visibility");
            this.q = r0Var.b("gcm.n.notification_count");
            r0Var.a("gcm.n.sticky");
            r0Var.a("gcm.n.local_only");
            r0Var.a("gcm.n.default_sound");
            r0Var.a("gcm.n.default_vibrate_timings");
            r0Var.a("gcm.n.default_light_settings");
            r0Var.j("gcm.n.event_time");
            r0Var.e();
            r0Var.q();
        }
    }

    public v0(Bundle bundle) {
        this.a = bundle;
    }

    public String G() {
        return this.a.getString("collapse_key");
    }

    public Map<String, String> H() {
        if (this.f4791b == null) {
            this.f4791b = i0.a.a(this.a);
        }
        return this.f4791b;
    }

    void J0(Intent intent) {
        intent.putExtras(this.a);
    }

    public String L() {
        return this.a.getString("from");
    }

    public String T() {
        String string = this.a.getString("google.message_id");
        return string == null ? this.a.getString("message_id") : string;
    }

    public String a0() {
        return this.a.getString(PushMessageHelper.MESSAGE_TYPE);
    }

    public c i0() {
        if (this.c == null && r0.t(this.a)) {
            this.c = new c(new r0(this.a));
        }
        return this.c;
    }

    public long j0() {
        Object obj = this.a.get("google.sent_time");
        if (obj instanceof Long) {
            return ((Long) obj).longValue();
        }
        if (!(obj instanceof String)) {
            return 0L;
        }
        try {
            return Long.parseLong((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid sent time: " + obj);
            return 0L;
        }
    }

    public String m0() {
        return this.a.getString("google.to");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        w0.c(this, parcel, i);
    }

    public int y0() {
        Object obj = this.a.get("google.ttl");
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        if (!(obj instanceof String)) {
            return 0;
        }
        try {
            return Integer.parseInt((String) obj);
        } catch (NumberFormatException unused) {
            Log.w("FirebaseMessaging", "Invalid TTL: " + obj);
            return 0;
        }
    }
}
