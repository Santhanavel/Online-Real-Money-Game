package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;
import com.reactnativecommunity.webview.RNCWebViewManager;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class HintRequest extends com.google.android.gms.common.internal.safeparcel.a implements ReflectedParcelable {
    public static final Parcelable.Creator<HintRequest> CREATOR = new d();
    final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CredentialPickerConfig f3417b;
    private final boolean c;
    private final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f3418e;
    private final boolean f;
    private final String g;
    private final String h;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
    public static final class a {
        private boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3419b;
        private String[] c;
        private CredentialPickerConfig d = new CredentialPickerConfig.a().a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f3420e = false;
        private String f;
        private String g;

        public HintRequest a() {
            if (this.c == null) {
                this.c = new String[0];
            }
            if (this.a || this.f3419b || this.c.length != 0) {
                return new HintRequest(2, this.d, this.a, this.f3419b, this.c, this.f3420e, this.f, this.g);
            }
            throw new IllegalStateException("At least one authentication method must be specified");
        }

        public a b(boolean z) {
            this.f3419b = z;
            return this;
        }
    }

    HintRequest(int i, CredentialPickerConfig credentialPickerConfig, boolean z, boolean z2, String[] strArr, boolean z3, String str, String str2) {
        this.a = i;
        r.k(credentialPickerConfig);
        this.f3417b = credentialPickerConfig;
        this.c = z;
        this.d = z2;
        r.k(strArr);
        this.f3418e = strArr;
        if (this.a < 2) {
            this.f = true;
            this.g = null;
            this.h = null;
        } else {
            this.f = z3;
            this.g = str;
            this.h = str2;
        }
    }

    public String[] G() {
        return this.f3418e;
    }

    public CredentialPickerConfig H() {
        return this.f3417b;
    }

    public String L() {
        return this.h;
    }

    public String T() {
        return this.g;
    }

    public boolean a0() {
        return this.c;
    }

    public boolean i0() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.safeparcel.b.a(parcel);
        com.google.android.gms.common.internal.safeparcel.b.o(parcel, 1, H(), i, false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 2, a0());
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 3, this.d);
        com.google.android.gms.common.internal.safeparcel.b.q(parcel, 4, G(), false);
        com.google.android.gms.common.internal.safeparcel.b.c(parcel, 5, i0());
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 6, T(), false);
        com.google.android.gms.common.internal.safeparcel.b.p(parcel, 7, L(), false);
        com.google.android.gms.common.internal.safeparcel.b.k(parcel, RNCWebViewManager.COMMAND_CLEAR_FORM_DATA, this.a);
        com.google.android.gms.common.internal.safeparcel.b.b(parcel, iA);
    }
}
