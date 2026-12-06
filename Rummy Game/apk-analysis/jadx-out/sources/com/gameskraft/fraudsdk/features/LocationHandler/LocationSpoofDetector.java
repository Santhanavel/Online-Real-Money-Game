package com.gameskraft.fraudsdk.features.LocationHandler;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.u.d.l;

/* JADX INFO: compiled from: LocationSpoofDetector.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class LocationSpoofDetector {
    private final Context context;

    public LocationSpoofDetector(Context context) {
        l.e(context, "appContext");
        this.context = context;
    }

    public final MOCK_PERMISSION_APPS_TYPE areThereMockPermissionApps() throws Exception {
        PackageManager packageManager = this.context.getPackageManager();
        List<ApplicationInfo> installedApplications = packageManager.getInstalledApplications(128);
        l.d(installedApplications, "pm.getInstalledApplicati…ageManager.GET_META_DATA)");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<ApplicationInfo> it = installedApplications.iterator();
        int i = 0;
        while (it.hasNext()) {
            ApplicationInfo next = it.next();
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(next.packageName, 4096);
                String[] strArr = packageInfo.requestedPermissions;
                if (strArr != null) {
                    int length = strArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        int i3 = i2 + 1;
                        if (l.a(strArr[i2], "android.permission.ACCESS_MOCK_LOCATION") && !l.a(next.packageName, this.context.getPackageName())) {
                            i++;
                            CharSequence applicationLabel = next != null ? packageManager.getApplicationLabel(next) : "(unknown)";
                            String string = packageInfo.toString();
                            l.d(string, "packageInfo.toString()");
                            arrayList.add(string);
                            arrayList2.add((String) applicationLabel);
                        }
                        i2 = i3;
                    }
                }
            } catch (PackageManager.NameNotFoundException e2) {
                throw new Exception(e2);
            }
        }
        return new MOCK_PERMISSION_APPS_TYPE(i > 0, arrayList, arrayList2);
    }

    public final boolean isMockSettingsON() {
        return !Settings.Secure.getString(this.context.getContentResolver(), "mock_location").equals("0");
    }
}
