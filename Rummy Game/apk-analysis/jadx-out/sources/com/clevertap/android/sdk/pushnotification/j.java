package com.clevertap.android.sdk.pushnotification;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: PushNotificationUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class j {
    public static String a(Bundle bundle) {
        return bundle != null ? bundle.getString("wzrk_acct_id", "") : "";
    }

    public static ArrayList<String> b() {
        ArrayList<String> arrayList = new ArrayList<>();
        for (PushConstants.PushType pushType : PushConstants.PushType.values()) {
            arrayList.add(pushType.name());
        }
        return arrayList;
    }

    public static PushConstants.PushType[] c(ArrayList<String> arrayList) {
        PushConstants.PushType[] pushTypeArr = new PushConstants.PushType[0];
        if (arrayList != null && !arrayList.isEmpty()) {
            pushTypeArr = new PushConstants.PushType[arrayList.size()];
            for (int i = 0; i < arrayList.size(); i++) {
                pushTypeArr[i] = PushConstants.PushType.valueOf(arrayList.get(i));
            }
        }
        return pushTypeArr;
    }
}
