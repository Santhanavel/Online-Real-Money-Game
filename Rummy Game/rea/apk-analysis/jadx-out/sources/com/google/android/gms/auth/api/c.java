package com.google.android.gms.auth.api;

import android.os.Bundle;
import com.google.android.gms.common.internal.p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.google.android.gms.common.api.a.d {
    private final Bundle a;

    static {
        new Bundle();
    }

    public final Bundle c() {
        return new Bundle(this.a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return p.a(this.a, ((c) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return p.c(this.a);
    }
}
