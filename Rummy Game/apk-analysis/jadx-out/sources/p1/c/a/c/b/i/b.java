package p1.c.a.c.b.i;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.google.android.gms.common.internal.safeparcel.a implements com.google.android.gms.common.api.i {
    public static final Parcelable.Creator<b> CREATOR;
    private final Status a;

    static {
        Status status = Status.f;
        CREATOR = new c();
    }

    public b(Status status) {
        this.a = status;
    }

    @Override // com.google.android.gms.common.api.i
    public final Status getStatus() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 1, this.a, i, false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
