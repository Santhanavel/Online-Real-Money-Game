package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.google.android.gms.common.internal.safeparcel.a {

    @RecentlyNonNull
    public static final Parcelable.Creator<e> CREATOR = new f0();
    private final List<LocationRequest> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3822b;
    private final boolean c;
    private d0 d;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
    public static final class a {
        private final ArrayList<LocationRequest> a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3823b = false;
        private boolean c = false;

        @RecentlyNonNull
        public a a(@RecentlyNonNull LocationRequest locationRequest) {
            if (locationRequest != null) {
                this.a.add(locationRequest);
            }
            return this;
        }

        @RecentlyNonNull
        public e b() {
            return new e(this.a, this.f3823b, this.c, null);
        }
    }

    e(List<LocationRequest> list, boolean z, boolean z2, d0 d0Var) {
        this.a = list;
        this.f3822b = z;
        this.c = z2;
        this.d = d0Var;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@RecentlyNonNull Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 1, Collections.unmodifiableList(this.a), false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 2, this.f3822b);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 3, this.c);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 5, this.d, i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
