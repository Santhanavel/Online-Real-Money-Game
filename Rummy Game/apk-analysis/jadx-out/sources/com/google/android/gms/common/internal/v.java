package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class v extends com.google.android.gms.common.internal.safeparcel.a {
    public static final Parcelable.Creator<v> CREATOR = new b0();
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<o> f3602b;

    public v(int i, List<o> list) {
        this.a = i;
        this.f3602b = list;
    }

    public final int G() {
        return this.a;
    }

    public final List<o> H() {
        return this.f3602b;
    }

    public final void L(o oVar) {
        if (this.f3602b == null) {
            this.f3602b = new ArrayList();
        }
        this.f3602b.add(oVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.t(parcel, 2, this.f3602b, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
