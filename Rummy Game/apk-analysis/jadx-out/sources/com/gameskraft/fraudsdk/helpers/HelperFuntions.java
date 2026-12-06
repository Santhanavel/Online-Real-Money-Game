package com.gameskraft.fraudsdk.helpers;

import android.util.Base64;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import in.juspay.hypersdk.core.Labels;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import kotlin.collections.m;
import kotlin.collections.w;
import kotlin.u.d.g;
import kotlin.u.d.l;
import kotlin.x.c;

/* JADX INFO: compiled from: HelperFuntions.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class HelperFuntions {
    public static final Companion Companion = new Companion(null);
    private static final String HASH_TYPE = "SHA-256";

    /* JADX INFO: compiled from: HelperFuntions.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final void getFDdataHash(FD_DATA_TYPE fd_data_type) {
            l.e(fd_data_type, "currentData");
        }

        public final String hash(byte[] bArr) throws Exception {
            l.e(bArr, Labels.Device.DATA);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(HelperFuntions.HASH_TYPE);
                messageDigest.update(bArr);
                return Base64.encodeToString(messageDigest.digest(), 3);
            } catch (NoSuchAlgorithmException e2) {
                throw new Exception(e2);
            }
        }

        public final String randomID() {
            ArrayList arrayList = new ArrayList(16);
            int i = 0;
            while (i < 16) {
                i++;
                arrayList.add(Character.valueOf(((Character) m.T(w.R(w.Q(new c('a', 'z'), new c('A', 'Z')), new c('0', '9')), kotlin.w.c.a)).charValue()));
            }
            return w.M(arrayList, "", null, null, 0, null, null, 62, null);
        }
    }
}
