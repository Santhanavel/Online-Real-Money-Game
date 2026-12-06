package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
final class l extends k<ParcelFileDescriptor> {
    l(p pVar, com.google.android.play.core.tasks.p<ParcelFileDescriptor> pVar2) {
        super(pVar, pVar2);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.play.core.assetpacks.k, com.google.android.play.core.internal.s1
    public final void y1(Bundle bundle, Bundle bundle2) throws RemoteException {
        super.y1(bundle, bundle2);
        this.a.e((T) ((ParcelFileDescriptor) bundle.getParcelable("chunk_file_descriptor")));
    }
}
