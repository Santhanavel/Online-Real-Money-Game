package com.gameskraft.fraudsdk.features;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.gameskraft.fraudsdk.FD_SUB_DATA_DETAIL_TYPE;
import com.google.gson.GsonBuilder;
import in.juspay.hypersdk.core.PaymentConstants;
import java.net.NetPermission;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import kotlin.text.p;
import kotlin.u.d.l;

/* JADX INFO: compiled from: NetworkDetails.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkDetails {
    private ConnectivityManager cm;

    public NetworkDetails(Context context) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        Object systemService = context.getSystemService("connectivity");
        if (systemService == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
        }
        this.cm = (ConnectivityManager) systemService;
    }

    public final Boolean checkNetworkPermissions() {
        SecurityManager securityManager = System.getSecurityManager();
        new NetPermission("getNetworkInformation");
        if (securityManager == null) {
            return null;
        }
        try {
            securityManager.checkPermission(new NetPermission("getNetworkInformation"));
            return Boolean.TRUE;
        } catch (SecurityException unused) {
            return Boolean.FALSE;
        }
    }

    public final String getMacAddress() throws Exception {
        try {
            ArrayList<NetworkInterface> list = Collections.list(NetworkInterface.getNetworkInterfaces());
            l.d(list, "list(NetworkInterface.getNetworkInterfaces())");
            FD_SUB_DATA_DETAIL_TYPE fd_sub_data_detail_type = new FD_SUB_DATA_DETAIL_TYPE(null, null, 3, null);
            fd_sub_data_detail_type.setResult("");
            Boolean boolCheckNetworkPermissions = checkNetworkPermissions();
            for (NetworkInterface networkInterface : list) {
                if (p.o(networkInterface.getName(), "wlan0", true) && networkInterface.getHardwareAddress() != null) {
                    int i = 0;
                    int length = networkInterface.getHardwareAddress().length;
                    while (i < length) {
                        int i2 = i + 1;
                        String hexString = Integer.toHexString(networkInterface.getHardwareAddress()[i] & 255);
                        if (hexString.length() == 1) {
                            hexString = l.l("0", hexString);
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(fd_sub_data_detail_type.getResult());
                        l.d(hexString, "stringMacByte");
                        Locale locale = Locale.getDefault();
                        l.d(locale, "getDefault()");
                        String upperCase = hexString.toUpperCase(locale);
                        l.d(upperCase, "this as java.lang.String).toUpperCase(locale)");
                        sb.append(upperCase);
                        sb.append(':');
                        fd_sub_data_detail_type.setResult(sb.toString());
                        i = i2;
                    }
                    break;
                }
                if (networkInterface.getHardwareAddress() == null) {
                    fd_sub_data_detail_type.setError("Does not have rights to access hardware");
                } else if (l.a(boolCheckNetworkPermissions, Boolean.FALSE)) {
                    fd_sub_data_detail_type.setError("Does not have sufficient permissions");
                } else if (boolCheckNetworkPermissions == null) {
                    fd_sub_data_detail_type.setError("Does not set security manager");
                }
            }
            return new GsonBuilder().disableHtmlEscaping().create().toJson(fd_sub_data_detail_type);
        } catch (Exception e2) {
            throw new Exception(e2);
        }
    }

    public final NetworkInfo getNetworkInfo() {
        ConnectivityManager connectivityManager = this.cm;
        if (connectivityManager != null) {
            return connectivityManager.getActiveNetworkInfo();
        }
        l.q("cm");
        throw null;
    }

    public final boolean isConnected() {
        NetworkInfo networkInfo = getNetworkInfo();
        return networkInfo != null && networkInfo.isConnected();
    }

    public final boolean isConnectedFast() {
        NetworkInfo networkInfo = getNetworkInfo();
        return networkInfo != null && networkInfo.isConnected() && isConnectionFast(networkInfo.getType(), networkInfo.getSubtype());
    }

    public final boolean isConnectedMobile() {
        NetworkInfo networkInfo = getNetworkInfo();
        return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 0;
    }

    public final boolean isConnectedWifi() {
        NetworkInfo networkInfo = getNetworkInfo();
        return networkInfo != null && networkInfo.isConnected() && networkInfo.getType() == 1;
    }

    public final boolean isConnectionFast(int i, int i2) {
        if (i != 0) {
            return i == 1;
        }
        switch (i2) {
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 4:
            case 7:
            case 11:
            default:
                return false;
        }
    }
}
