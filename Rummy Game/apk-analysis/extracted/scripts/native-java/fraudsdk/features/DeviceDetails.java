package com.gameskraft.fraudsdk.features;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.gameskraft.fraudsdk.DEVICE_DETAIL_TYPE;
import com.gameskraft.fraudsdk.FD_SUB_DATA_DETAIL_TYPE;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DeviceDetails.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceDetails {
    private final Context appContext;

    public DeviceDetails(Context context) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        this.appContext = context;
    }

    @SuppressLint({"HardwareIds"})
    public final DEVICE_DETAIL_TYPE getDeviceDetails() throws Exception {
        String str;
        String str2 = null;
        FD_SUB_DATA_DETAIL_TYPE fd_sub_data_detail_type = new FD_SUB_DATA_DETAIL_TYPE(null, null, 3, null);
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.appContext.getSystemService("phone");
            if (Build.VERSION.SDK_INT > 27 && telephonyManager != null) {
                PackageManager packageManager = this.appContext.getPackageManager();
                l.d(packageManager, "appContext.packageManager");
                if (packageManager.checkPermission("android.permission.READ_PHONE_STATE", this.appContext.getPackageName()) != 0) {
                    fd_sub_data_detail_type.setError("Has no permission for READ_PHONE_STATE");
                } else if (Build.VERSION.SDK_INT >= 26) {
                    fd_sub_data_detail_type.setResult(telephonyManager.getImei());
                } else {
                    fd_sub_data_detail_type.setError("Can't access IMEI number");
                }
            }
        } catch (Exception e2) {
            fd_sub_data_detail_type.setError(e2.toString());
        }
        Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
        String json = gsonCreate.toJson(fd_sub_data_detail_type);
        FD_SUB_DATA_DETAIL_TYPE fd_sub_data_detail_type2 = new FD_SUB_DATA_DETAIL_TYPE(null, null, 3, null);
        try {
            fd_sub_data_detail_type2.setResult(Settings.Secure.getString(this.appContext.getContentResolver(), "android_id"));
        } catch (Exception e3) {
            fd_sub_data_detail_type2.setError(e3.toString());
        }
        String json2 = gsonCreate.toJson(fd_sub_data_detail_type2);
        try {
            str = Build.SERIAL;
            try {
                str2 = Build.VERSION.SDK;
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = null;
        }
        try {
            return new DEVICE_DETAIL_TYPE(str, Build.MODEL, Build.ID, Build.MANUFACTURER, Build.BRAND, Build.TYPE, Build.USER, 1, Build.VERSION.INCREMENTAL, str2, Build.BOARD, Build.HOST, Build.FINGERPRINT, Build.VERSION.CODENAME, json2, json);
        } catch (Exception e4) {
            throw new Exception(e4);
        }
    }
}
