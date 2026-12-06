package com.gameskraft.fraudsdk.Logger;

import android.content.Context;
import android.content.SharedPreferences;
import com.gameskraft.fraudsdk.BOOL_STATUS;
import com.gameskraft.fraudsdk.LoadEnvironmentProperties;
import com.gameskraft.fraudsdk.helpers.ErrorStringsContants;
import com.gameskraft.fraudsdk.helpers.HelperFuntions;
import com.gameskraft.fraudsdk.helpers.HttpRequestHandler;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: ErrorLogger.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class ErrorLogger {
    private final String FD_ERROR_PREFERENCE_DATA;
    private final String FD_ERROR_PRERENCE_KEY;
    private Context context;
    private String error;
    private String lastCalculatedData;
    private String requestId;
    private SharedPreferences sharedPreference;
    private String timestamp;

    public ErrorLogger(Context context, String str, String str2, String str3) {
        l.e(context, "appContext");
        this.context = context;
        this.error = str2;
        this.lastCalculatedData = str;
        this.FD_ERROR_PRERENCE_KEY = "FD_ERROR_PRERENCE_KEY";
        this.FD_ERROR_PREFERENCE_DATA = "FD_ERROR_PREFERENCE_DATA";
        SharedPreferences sharedPreferences = context.getSharedPreferences("FD_ERROR_PRERENCE_KEY", 0);
        l.d(sharedPreferences, "context.getSharedPrefere…EY, Context.MODE_PRIVATE)");
        this.sharedPreference = sharedPreferences;
        this.timestamp = String.valueOf(System.currentTimeMillis());
        if (str3 == null || l.a(str3, BOOL_STATUS.UNKNOWN.toString())) {
            this.requestId = HelperFuntions.Companion.randomID();
        } else {
            this.requestId = str3;
        }
    }

    private final String convertFDErrordataToJSONstring(WORKER_FAILED_DATA_TYPE worker_failed_data_type) {
        if (worker_failed_data_type == null) {
            return "No Data";
        }
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(worker_failed_data_type);
        l.d(json, "gson.toJson(data)");
        return json;
    }

    private final WORKER_FAILED_DATA_TYPE convertStringToFDErrordata(String str) {
        if (str == null) {
            return null;
        }
        Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
        new WORKER_FAILED_DATA_TYPE(null, null, null, null, 15, null);
        Object objFromJson = gsonCreate.fromJson(str, (Class<Object>) WORKER_FAILED_DATA_TYPE.class);
        l.d(objFromJson, "gson.fromJson(str, WORKE…_DATA_TYPE()::class.java)");
        return (WORKER_FAILED_DATA_TYPE) objFromJson;
    }

    private final WORKER_FAILED_DATA_TYPE getErrorDataFromLocalStorage() {
        WORKER_FAILED_DATA_TYPE worker_failed_data_typeConvertStringToFDErrordata;
        SharedPreferences sharedPreferences = this.sharedPreference;
        if (sharedPreferences == null) {
            l.q("sharedPreference");
            throw null;
        }
        String string = sharedPreferences.getString(this.FD_ERROR_PREFERENCE_DATA, null);
        if (l.a(string, "null") || string == null || (worker_failed_data_typeConvertStringToFDErrordata = convertStringToFDErrordata(string)) == null) {
            return null;
        }
        return worker_failed_data_typeConvertStringToFDErrordata;
    }

    public static /* synthetic */ void send$default(ErrorLogger errorLogger, Boolean bool, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = Boolean.FALSE;
        }
        errorLogger.send(bool, str);
    }

    private final void storeErrorDataToLocalStorage(WORKER_FAILED_DATA_TYPE worker_failed_data_type) {
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(worker_failed_data_type);
        SharedPreferences sharedPreferences = this.sharedPreference;
        if (sharedPreferences == null) {
            l.q("sharedPreference");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(this.FD_ERROR_PREFERENCE_DATA, json);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: catch, reason: not valid java name */
    public final void m20catch() {
        String str = this.lastCalculatedData;
        String str2 = this.error;
        String str3 = this.requestId;
        if (str3 == null) {
            l.q("requestId");
            throw null;
        }
        String str4 = this.timestamp;
        if (str4 != null) {
            storeErrorDataToLocalStorage(new WORKER_FAILED_DATA_TYPE(str, str2, str3, str4));
        } else {
            l.q(PaymentConstants.TIMESTAMP);
            throw null;
        }
    }

    public final void checkAndSend(String str) {
        l.e(str, "build_env");
        WORKER_FAILED_DATA_TYPE errorDataFromLocalStorage = getErrorDataFromLocalStorage();
        if (errorDataFromLocalStorage != null) {
            this.lastCalculatedData = errorDataFromLocalStorage.getLastCalculatedData();
            this.error = errorDataFromLocalStorage.getError();
            this.requestId = String.valueOf(errorDataFromLocalStorage.getRequestId());
            send(Boolean.FALSE, str);
        }
    }

    public final void onSuccess() {
        storeErrorDataToLocalStorage(null);
    }

    public final void send(Boolean bool, String str) {
        l.e(str, "build_env");
        try {
            String props = new LoadEnvironmentProperties(this.context, str).getProps("baseurl");
            String props2 = new LoadEnvironmentProperties(this.context, str).getProps("errorpath");
            String props3 = new LoadEnvironmentProperties(this.context, str).getProps("accessKey");
            if (props == null || props2 == null || props3 == null) {
                throw new Exception(ErrorStringsContants.FD_CONFIG_NOT_SET);
            }
            String strL = l.l(props, props2);
            String str2 = this.lastCalculatedData;
            String str3 = this.error;
            String str4 = this.requestId;
            if (str4 == null) {
                l.q("requestId");
                throw null;
            }
            String str5 = this.timestamp;
            if (str5 == null) {
                l.q(PaymentConstants.TIMESTAMP);
                throw null;
            }
            WORKER_FAILED_DATA_TYPE worker_failed_data_type = new WORKER_FAILED_DATA_TYPE(str2, str3, str4, str5);
            HttpRequestHandler httpRequestHandler = new HttpRequestHandler();
            String strConvertFDErrordataToJSONstring = convertFDErrordataToJSONstring(worker_failed_data_type);
            String str6 = this.requestId;
            if (str6 == null) {
                l.q("requestId");
                throw null;
            }
            httpRequestHandler.post(strL, strConvertFDErrordataToJSONstring, str6, props3);
            if (l.a(bool, Boolean.TRUE)) {
                return;
            }
            onSuccess();
        } catch (Exception unused) {
            m20catch();
        }
    }
}
