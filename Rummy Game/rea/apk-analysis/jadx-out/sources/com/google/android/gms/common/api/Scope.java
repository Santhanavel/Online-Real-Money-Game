package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class Scope extends com.google.android.gms.common.internal.safeparcel.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new q();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3455b;

    Scope(int i, String str) {
        com.google.android.gms.common.internal.r.h(str, "scopeUri must not be null or empty");
        this.a = i;
        this.f3455b = str;
    }

    public String G() {
        return this.f3455b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f3455b.equals(((Scope) obj).f3455b);
        }
        return false;
    }

    public int hashCode() {
        return this.f3455b.hashCode();
    }

    public String toString() {
        return this.f3455b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, G(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
