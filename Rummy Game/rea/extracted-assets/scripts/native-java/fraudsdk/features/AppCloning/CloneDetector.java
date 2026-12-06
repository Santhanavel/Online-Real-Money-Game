package com.gameskraft.fraudsdk.features.AppCloning;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.u.d.l;

/* JADX INFO: compiled from: CloneDetector.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class CloneDetector {
    private final String TAG;
    private boolean failFirst;

    public CloneDetector(boolean z) {
        this.failFirst = z;
        String name = CloneDetector.class.getName();
        l.d(name, "CloneDetector::class.java.getName()");
        this.TAG = name;
    }

    private final boolean checkIfAppclonerSpoofedSignature(Context context, List<String> list) {
        boolean z = false;
        int i = 0;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            l.d(applicationInfo, "pkm.getApplicationInfo(p…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            String[] strArr = {StringDecoder.Companion.decodePassword(StringDecoder.Companion.BuildString3(context), "1235")};
            boolean z2 = false;
            while (i < 1) {
                try {
                    String str = strArr[i];
                    i++;
                    if (str == null) {
                        return true;
                    }
                    String string = bundle.getString(str);
                    if (string != null && !l.a("", string)) {
                        try {
                            list.add(str);
                            if (this.failFirst) {
                                return true;
                            }
                            z2 = true;
                        } catch (Exception unused) {
                            z = true;
                        }
                    }
                } catch (Exception unused2) {
                    z = z2;
                }
                Log.e(this.TAG, "Error in getting metadata");
                return z;
            }
            return z2;
        } catch (Exception unused3) {
        }
    }

    private final boolean isAppClonerPresent(List<String> list, Context context) {
        String[] strArr = new String[2];
        StringDecoder.Companion companion = StringDecoder.Companion;
        String strDecodePassword = companion.decodePassword(companion.BuildString1(context), "1234");
        if (strDecodePassword == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        int i = 0;
        strArr[0] = strDecodePassword;
        StringDecoder.Companion companion2 = StringDecoder.Companion;
        String strDecodePassword2 = companion2.decodePassword(companion2.BuildString2(context), "1234");
        if (strDecodePassword2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        strArr[1] = strDecodePassword2;
        boolean z = false;
        while (i < 2) {
            String str = strArr[i];
            i++;
            if (isClassPresent(str)) {
                list.add(str);
                if (this.failFirst) {
                    return true;
                }
                z = true;
            }
        }
        return z;
    }

    private final boolean isClassPresent(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final CloneDetectReport detect(Context context) {
        l.e(context, "ctx");
        CloneDetectReport cloneDetectReport = new CloneDetectReport();
        ArrayList arrayList = new ArrayList();
        if (isAppClonerPresent(arrayList, context)) {
            cloneDetectReport.addReason(l.l("RougeClasses :", arrayList));
            cloneDetectReport.setDetected(true);
            if (this.failFirst) {
                return cloneDetectReport;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (checkIfAppclonerSpoofedSignature(context, arrayList2)) {
            cloneDetectReport.setDetected(true);
            cloneDetectReport.addReason(l.l("RougeElements :", arrayList2));
        }
        if (!l.a(cloneDetectReport.isDetected(), Boolean.TRUE)) {
            cloneDetectReport.setDetected(false);
        }
        return cloneDetectReport;
    }
}
