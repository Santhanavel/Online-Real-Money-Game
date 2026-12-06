package com.google.android.play.core.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends m1 implements e {
    public d() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // com.google.android.play.core.internal.m1
    protected final boolean j(int i, Parcel parcel) throws RemoteException {
        if (i != 2) {
            return false;
        }
        v0((Bundle) n1.a(parcel, Bundle.CREATOR));
        return true;
    }
}
