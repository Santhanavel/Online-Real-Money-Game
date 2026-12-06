package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import in.juspay.hypersdk.core.Labels;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class u extends t<Bundle> {
    u(int i, int i2, Bundle bundle) {
        super(i, 1, bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.t
    final void a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(Labels.Device.DATA);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        d(bundle2);
    }

    @Override // com.google.android.gms.cloudmessaging.t
    final boolean b() {
        return false;
    }
}
