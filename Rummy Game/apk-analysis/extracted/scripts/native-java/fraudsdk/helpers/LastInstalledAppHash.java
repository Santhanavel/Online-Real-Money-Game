package com.gameskraft.fraudsdk.helpers;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.d;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: LastInstalledAppHash.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class LastInstalledAppHash {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: LastInstalledAppHash.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final String getCurrentHash(Context context) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            List<ApplicationInfo> installedApplications = context.getPackageManager().getInstalledApplications(128);
            l.d(installedApplications, "pm.getInstalledApplicati…ageManager.GET_META_DATA)");
            ArrayList arrayList = new ArrayList();
            Iterator<ApplicationInfo> it = installedApplications.iterator();
            while (it.hasNext()) {
                String str = it.next().packageName;
                l.d(str, "packageInfo.packageName");
                arrayList.add(str);
            }
            String string = arrayList.toString();
            HelperFuntions.Companion companion = HelperFuntions.Companion;
            byte[] bytes = string.getBytes(d.f5844b);
            l.d(bytes, "this as java.lang.String).getBytes(charset)");
            return companion.hash(bytes);
        }

        public final boolean isDifferent(Context context, FD_DATA_TYPE fd_data_type) {
            l.e(context, PaymentConstants.LogCategory.CONTEXT);
            l.e(fd_data_type, "currentFdData");
            String currentHash = getCurrentHash(context);
            return (currentHash == null || fd_data_type.getAllPackagesHash() == null || l.a(fd_data_type.getAllPackagesHash(), currentHash)) ? false : true;
        }
    }
}
