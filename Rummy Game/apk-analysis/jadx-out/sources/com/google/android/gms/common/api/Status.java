package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.reactnativecommunity.webview.RNCWebViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class Status extends com.google.android.gms.common.internal.safeparcel.a implements i, ReflectedParcelable {
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3456b;
    private final String c;
    private final PendingIntent d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.gms.common.b f3457e;
    public static final Status f = new Status(0);
    public static final Status g = new Status(14);
    public static final Status h = new Status(8);
    public static final Status i = new Status(15);
    public static final Status j = new Status(16);
    public static final Parcelable.Creator<Status> CREATOR = new r();

    public Status(int i2) {
        this(i2, (String) null);
    }

    Status(int i2, int i3, String str, PendingIntent pendingIntent, com.google.android.gms.common.b bVar) {
        this.a = i2;
        this.f3456b = i3;
        this.c = str;
        this.d = pendingIntent;
        this.f3457e = bVar;
    }

    public com.google.android.gms.common.b G() {
        return this.f3457e;
    }

    public int H() {
        return this.f3456b;
    }

    public String L() {
        return this.c;
    }

    public boolean T() {
        return this.d != null;
    }

    public boolean a0() {
        return this.f3456b <= 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.a == status.a && this.f3456b == status.f3456b && com.google.android.gms.common.internal.p.b(this.c, status.c) && com.google.android.gms.common.internal.p.b(this.d, status.d) && com.google.android.gms.common.internal.p.b(this.f3457e, status.f3457e);
    }

    @Override // com.google.android.gms.common.api.i
    public Status getStatus() {
        return this;
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.p.c(Integer.valueOf(this.a), Integer.valueOf(this.f3456b), this.c, this.d, this.f3457e);
    }

    public void i0(Activity activity, int i2) throws IntentSender.SendIntentException {
        if (T()) {
            PendingIntent pendingIntent = this.d;
            com.google.android.gms.common.internal.r.k(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i2, null, 0, 0, 0);
        }
    }

    public final String j0() {
        String str = this.c;
        return str != null ? str : b.a(this.f3456b);
    }

    public String toString() {
        com.google.android.gms.common.internal.p.a aVarD = com.google.android.gms.common.internal.p.d(this);
        aVarD.a("statusCode", j0());
        aVarD.a("resolution", this.d);
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, H());
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 2, L(), false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, this.d, i2, false);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 4, G(), i2, false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, RNCWebViewManager.COMMAND_CLEAR_FORM_DATA, this.a);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    Status(int i2, int i3, String str, PendingIntent pendingIntent) {
        this(i2, i3, str, pendingIntent, null);
    }

    public Status(int i2, String str) {
        this(1, i2, str, null);
    }

    public Status(int i2, String str, PendingIntent pendingIntent) {
        this(1, i2, str, pendingIntent);
    }

    public Status(com.google.android.gms.common.b bVar, String str) {
        this(bVar, str, 17);
    }

    @Deprecated
    public Status(com.google.android.gms.common.b bVar, String str, int i2) {
        this(1, i2, str, bVar.L(), bVar);
    }
}
