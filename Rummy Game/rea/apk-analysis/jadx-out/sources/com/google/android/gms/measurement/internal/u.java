package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends com.google.android.gms.common.internal.safeparcel.a implements Iterable<String> {
    public static final Parcelable.Creator<u> CREATOR = new v();
    private final Bundle a;

    u(Bundle bundle) {
        this.a = bundle;
    }

    public final int G() {
        return this.a.size();
    }

    public final Bundle L() {
        return new Bundle(this.a);
    }

    final Double T(String str) {
        return Double.valueOf(this.a.getDouble("value"));
    }

    final Long a0(String str) {
        return Long.valueOf(this.a.getLong("value"));
    }

    final Object i0(String str) {
        return this.a.get(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new t(this);
    }

    final String j0(String str) {
        return this.a.getString(str);
    }

    public final String toString() {
        return this.a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.e(parcel, 2, L(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
