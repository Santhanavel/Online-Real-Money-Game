package com.google.android.play.core.assetpacks.z2;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static final Map<Integer, String> a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Integer, String> f4378b = new HashMap();

    static {
        a.put(-1, "The requesting app is unavailable (e.g. unpublished, nonexistent version code).");
        a.put(-2, "The requested pack is not available.");
        a.put(-3, "The request is invalid.");
        a.put(-4, "The requested download is not found.");
        a.put(-5, "The Asset Delivery API is not available.");
        a.put(-6, "Network error. Unable to obtain the asset pack details.");
        a.put(-7, "Download not permitted under current device circumstances (e.g. in background).");
        a.put(-10, "Asset pack download failed due to insufficient storage.");
        a.put(-11, "The Play Store app is either not installed or not the official version.");
        a.put(-12, "Tried to show the cellular data confirmation but no asset packs are waiting for Wi-Fi.");
        a.put(-13, "The app is not owned by any user on this device. An app is \"owned\" if it has been acquired from Play.");
        a.put(-100, "Unknown error downloading an asset pack.");
        f4378b.put(-1, "APP_UNAVAILABLE");
        f4378b.put(-2, "PACK_UNAVAILABLE");
        f4378b.put(-3, "INVALID_REQUEST");
        f4378b.put(-4, "DOWNLOAD_NOT_FOUND");
        f4378b.put(-5, "API_NOT_AVAILABLE");
        f4378b.put(-6, "NETWORK_ERROR");
        f4378b.put(-7, "ACCESS_DENIED");
        f4378b.put(-10, "INSUFFICIENT_STORAGE");
        f4378b.put(-11, "PLAY_STORE_NOT_FOUND");
        f4378b.put(-12, "NETWORK_UNRESTRICTED");
        f4378b.put(-13, "APP_NOT_OWNED");
        f4378b.put(-100, "INTERNAL_ERROR");
    }

    public static String a(int i) {
        Map<Integer, String> map = a;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        String str = a.get(numValueOf);
        String str2 = f4378b.get(numValueOf);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 113 + String.valueOf(str2).length());
        sb.append(str);
        sb.append(" (");
        sb.append("https://developer.android.com/reference/com/google/android/play/core/assetpacks/model/AssetPackErrorCode.html");
        sb.append("#");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }
}
