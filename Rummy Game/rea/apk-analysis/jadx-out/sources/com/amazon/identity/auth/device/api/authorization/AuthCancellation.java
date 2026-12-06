package com.amazon.identity.auth.device.api.authorization;

import android.os.Bundle;
import defpackage.ch$b;

/* JADX INFO: loaded from: classes.dex */
public final class AuthCancellation {
    private final Cause a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2157b;

    public enum Cause {
        FAILED_AUTHENTICATION;

        static Cause a(int i) {
            return FAILED_AUTHENTICATION;
        }
    }

    AuthCancellation(Bundle bundle) {
        this(Cause.a(bundle.getInt(ch$b.CAUSE_ID.f19a)), bundle.getString(ch$b.ON_CANCEL_DESCRIPTION.f19a));
    }

    public AuthCancellation(Cause cause, String str) {
        this.a = cause;
        this.f2157b = str;
    }

    public Cause a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AuthCancellation.class != obj.getClass()) {
            return false;
        }
        AuthCancellation authCancellation = (AuthCancellation) obj;
        if (this.a != authCancellation.a) {
            return false;
        }
        String str = this.f2157b;
        String str2 = authCancellation.f2157b;
        if (str == null) {
            if (str2 != null) {
                return false;
            }
        } else if (!str.equals(str2)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Cause cause = this.a;
        int iHashCode = ((cause == null ? 0 : cause.hashCode()) + 31) * 31;
        String str = this.f2157b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return String.format("%s {cause='%s', description='%s'}", super.toString(), this.a.toString(), this.f2157b);
    }
}
