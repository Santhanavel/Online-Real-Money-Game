package com.fingerprintjs.android.fingerprint.i;

import android.media.MediaDrm;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import kotlin.u.d.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: MediaDrmIdProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: compiled from: MediaDrmIdProvider.kt */
    static final class a extends m implements kotlin.u.c.a<String> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            return c.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String c() throws NoSuchAlgorithmException {
        MediaDrm mediaDrm = new MediaDrm(new UUID(-1301668207276963122L, -6645017420763422227L));
        byte[] propertyByteArray = mediaDrm.getPropertyByteArray("deviceUniqueId");
        l.d(propertyByteArray, "wvDrm.getPropertyByteArray(MediaDrm.PROPERTY_DEVICE_UNIQUE_ID)");
        d(mediaDrm);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        l.d(messageDigest, "getInstance(\"SHA-256\")");
        messageDigest.update(propertyByteArray);
        byte[] bArrDigest = messageDigest.digest();
        l.d(bArrDigest, "md.digest()");
        return d.b(bArrDigest);
    }

    private final void d(MediaDrm mediaDrm) {
        if (Build.VERSION.SDK_INT >= 28) {
            mediaDrm.close();
        } else {
            mediaDrm.release();
        }
    }

    public final String b() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new a(), null);
    }
}
