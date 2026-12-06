package com.google.android.gms.common;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.google.android.gms.common.internal.safeparcel.a {
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3551b;
    private final PendingIntent c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f3550e = new b(0);
    public static final Parcelable.Creator<b> CREATOR = new n();

    public b(int i) {
        this(i, null, null);
    }

    b(int i, int i2, PendingIntent pendingIntent, String str) {
        this.a = i;
        this.f3551b = i2;
        this.c = pendingIntent;
        this.d = str;
    }

    static String j0(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        StringBuilder sb = new StringBuilder(31);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public int G() {
        return this.f3551b;
    }

    public String H() {
        return this.d;
    }

    public PendingIntent L() {
        return this.c;
    }

    public boolean T() {
        return (this.f3551b == 0 || this.c == null) ? false : true;
    }

    public boolean a0() {
        return this.f3551b == 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f3551b == bVar.f3551b && com.google.android.gms.common.internal.p.b(this.c, bVar.c) && com.google.android.gms.common.internal.p.b(this.d, bVar.d);
    }

    public int hashCode() {
        return com.google.android.gms.common.internal.p.c(Integer.valueOf(this.f3551b), this.c, this.d);
    }

    public void i0(Activity activity, int i) throws IntentSender.SendIntentException {
        if (T()) {
            PendingIntent pendingIntent = this.c;
            com.google.android.gms.common.internal.r.k(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i, null, 0, 0, 0);
        }
    }

    public String toString() {
        com.google.android.gms.common.internal.p.a aVarD = com.google.android.gms.common.internal.p.d(this);
        aVarD.a("statusCode", j0(this.f3551b));
        aVarD.a("resolution", this.c);
        aVarD.a("message", this.d);
        return aVarD.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 1, this.a);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, 2, G());
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 3, L(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 4, H(), false);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }

    public b(int i, PendingIntent pendingIntent) {
        this(i, pendingIntent, null);
    }

    public b(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str);
    }
}
