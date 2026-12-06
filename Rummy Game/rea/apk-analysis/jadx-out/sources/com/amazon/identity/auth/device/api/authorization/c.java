package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import defpackage.ch$b;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2167b;
    private User c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2168e;

    c(Bundle bundle) {
        this(bundle, null);
    }

    c(Bundle bundle, User user) {
        this.a = bundle.getString(ch$b.TOKEN.f19a);
        this.f2167b = bundle.getString(ch$b.AUTHORIZATION_CODE.f19a);
        this.d = bundle.getString(ch$b.CLIENT_ID.f19a);
        this.f2168e = bundle.getString(ch$b.REDIRECT_URI.f19a);
        this.c = user;
    }

    public String a() {
        return this.f2167b;
    }

    public String b() {
        return this.d;
    }

    public String c() {
        return this.f2168e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        String str = this.a;
        if (str == null) {
            if (cVar.a != null) {
                return false;
            }
        } else if (!str.equals(cVar.a)) {
            return false;
        }
        String str2 = this.f2167b;
        if (str2 == null) {
            if (cVar.f2167b != null) {
                return false;
            }
        } else if (!str2.equals(cVar.f2167b)) {
            return false;
        }
        User user = this.c;
        if (user == null) {
            if (cVar.c != null) {
                return false;
            }
        } else if (!user.equals(cVar.c)) {
            return false;
        }
        String str3 = this.d;
        if (str3 == null) {
            if (cVar.d != null) {
                return false;
            }
        } else if (!str3.equals(cVar.d)) {
            return false;
        }
        String str4 = this.f2168e;
        String str5 = cVar.f2168e;
        if (str4 == null) {
            if (str5 != null) {
                return false;
            }
        } else if (!str4.equals(str5)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f2167b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        User user = this.c;
        int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f2168e;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }
}
