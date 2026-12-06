package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.google.android.gms.common.internal.safeparcel.a implements com.google.android.gms.common.api.i {

    @RecentlyNonNull
    public static final Parcelable.Creator<g> CREATOR = new g0();
    private final Status a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f3824b;

    public g(@RecentlyNonNull Status status, h hVar) {
        this.a = status;
        this.f3824b = hVar;
    }

    @RecentlyNullable
    public h G() {
        return this.f3824b;
    }

    @Override // com.google.android.gms.common.api.i
    @RecentlyNonNull
    public Status getStatus() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 1, getStatus(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 2, G(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
