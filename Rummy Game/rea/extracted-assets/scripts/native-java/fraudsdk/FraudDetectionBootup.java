package com.gameskraft.fraudsdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.gameskraft.fraudsdk.Logger.ErrorLogger;
import com.gameskraft.fraudsdk.Profiling.AppProfiler;
import com.gameskraft.fraudsdk.Profiling.MEM_DUMP_OUTPUT;
import com.gameskraft.fraudsdk.features.LocationHandler.CurrentLocation;
import com.gameskraft.fraudsdk.helpers.HelperFuntions;
import com.gameskraft.fraudsdk.helpers.HttpRequestHandler;
import com.gameskraft.fraudsdk.workmanager.WorkHandler;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.q;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FraudDetectionBootup.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class FraudDetectionBootup {
    private FD_DATA_TYPE FD_DATA;
    private final String FD_EXECUTED_SUCCESSFULLY_KEY;
    private final String FD_PREFERENCE_DATA;
    private final String FD_PRERENCE_KEY;
    private Context appContext;
    private SharedPreferences sharedPreference;

    public FraudDetectionBootup(Context context) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        this.FD_PRERENCE_KEY = "FD_PRERENCE_KEY";
        this.FD_EXECUTED_SUCCESSFULLY_KEY = "FD_EXECUTED_SUCCESSFULLY_KEY";
        this.FD_PREFERENCE_DATA = "FD_PREFERENCE_DATA";
        this.appContext = context;
        SharedPreferences sharedPreferences = context.getSharedPreferences("FD_PRERENCE_KEY", 0);
        l.d(sharedPreferences, "context.getSharedPrefere…KEY,Context.MODE_PRIVATE)");
        this.sharedPreference = sharedPreferences;
    }

    private final FD_DATA_RETURN_TYPE getReturnData(FD_DATA_TYPE fd_data_type) {
        return new FD_DATA_RETURN_TYPE(fd_data_type.getUserId(), fd_data_type.getInstallationId(), fd_data_type.getAppSessionId(), fd_data_type.getWorkManagerStatus(), fd_data_type.getWorkManagerError());
    }

    public static /* synthetic */ FD_DATA_RETURN_TYPE start$default(FraudDetectionBootup fraudDetectionBootup, String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = FraudDetectionBootupKt.getSESSION_ID_NOT_SET();
        }
        if ((i & 2) != 0) {
            str2 = FraudDetectionBootupKt.getSESSION_ID_NOT_SET();
        }
        return fraudDetectionBootup.start(str, str2, str3, z);
    }

    private final FD_DATA_TYPE startAnalytics(final FD_DATA_TYPE fd_data_type) {
        if (fd_data_type.getSuccessCounter() < 3) {
            AppProfiler.Companion companion = AppProfiler.Companion;
            Context context = this.appContext;
            if (context == null) {
                l.q("appContext");
                throw null;
            }
            companion.start(context, fd_data_type.getInstallationId());
        }
        if (fd_data_type.getSuccessCounter() != 2) {
            return null;
        }
        long memDumpDuration = fd_data_type.getMemDumpDuration();
        Looper looperMyLooper = Looper.myLooper();
        l.c(looperMyLooper);
        new Handler(looperMyLooper).postDelayed(new Runnable() { // from class: com.gameskraft.fraudsdk.a
            @Override // java.lang.Runnable
            public final void run() {
                FraudDetectionBootup.m19startAnalytics$lambda0(fd_data_type, this);
            }
        }, memDumpDuration);
        fd_data_type.setSuccessCounter(fd_data_type.getSuccessCounter() + 1);
        System.out.println((Object) l.l("FSDK (fun startAnalytics) successCounter incremented counter: ", Integer.valueOf(fd_data_type.getSuccessCounter())));
        storeDataToLocalStorage(fd_data_type);
        return fd_data_type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: startAnalytics$lambda-0, reason: not valid java name */
    public static final void m19startAnalytics$lambda0(FD_DATA_TYPE fd_data_type, FraudDetectionBootup fraudDetectionBootup) {
        l.e(fd_data_type, "$fdDataLocal");
        l.e(fraudDetectionBootup, "this$0");
        MEM_DUMP_OUTPUT mem_dump_outputStop = AppProfiler.Companion.stop();
        MEM_DUMP_DATA mem_dump_data = new MEM_DUMP_DATA(null, null, null, null, 15, null);
        mem_dump_data.setNo_workers(mem_dump_outputStop);
        mem_dump_data.setInstallationId(mem_dump_outputStop.getInstallationId());
        HttpRequestHandler httpRequestHandler = new HttpRequestHandler();
        String workerSessionId = fd_data_type.getWorkerSessionId();
        String accessKey = fd_data_type.getAccessKey();
        Context context = fraudDetectionBootup.appContext;
        if (context == null) {
            l.q("appContext");
            throw null;
        }
        String props = new LoadEnvironmentProperties(context, fd_data_type.getBuild_env()).getProps("baseurl");
        Context context2 = fraudDetectionBootup.appContext;
        if (context2 == null) {
            l.q("appContext");
            throw null;
        }
        String strL = l.l(props, new LoadEnvironmentProperties(context2, fd_data_type.getBuild_env()).getProps("memDumpPath"));
        if (accessKey != null) {
            httpRequestHandler.postMemDump(strL, mem_dump_data, workerSessionId, accessKey);
        }
    }

    public final String convertFDdataToJSONstring(FD_DATA_TYPE fd_data_type) {
        if (fd_data_type != null) {
            return new GsonBuilder().disableHtmlEscaping().create().toJson(fd_data_type);
        }
        return null;
    }

    public final FD_DATA_TYPE convertStringToFDdata(String str) {
        l.e(str, "str");
        Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
        new FD_DATA_TYPE(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, null, false, null, null, null, null, null, null, false, null, 0, -1, null);
        Object objFromJson = gsonCreate.fromJson(str, (Class<Object>) FD_DATA_TYPE.class);
        l.d(objFromJson, "gson.fromJson(str, FD_DATA_TYPE()::class.java)");
        return (FD_DATA_TYPE) objFromJson;
    }

    public final FD_DATA_TYPE getDataFromLocalStorage() {
        FD_DATA_TYPE fd_data_typeConvertStringToFDdata;
        SharedPreferences sharedPreferences = this.sharedPreference;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(this.FD_PREFERENCE_DATA, null);
            return (string == null || (fd_data_typeConvertStringToFDdata = convertStringToFDdata(string)) == null) ? new FD_DATA_TYPE(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, null, false, null, null, null, null, null, null, false, null, 0, -1, null) : fd_data_typeConvertStringToFDdata;
        }
        l.q("sharedPreference");
        throw null;
    }

    public final void onCPFailed(String str) {
        System.out.println((Object) l.l("FSDK onCPFailed called with error: ", str));
        FD_DATA_TYPE dataFromLocalStorage = getDataFromLocalStorage();
        String workerSessionId = dataFromLocalStorage.getWorkerSessionId();
        Context context = this.appContext;
        if (context != null) {
            new ErrorLogger(context, convertFDdataToJSONstring(dataFromLocalStorage), str, workerSessionId).send(Boolean.TRUE, dataFromLocalStorage.getBuild_env());
        } else {
            l.q("appContext");
            throw null;
        }
    }

    public final void onFailed(String str) {
        System.out.println((Object) l.l("FSDK onFailed called with error: ", str));
        FD_DATA_TYPE dataFromLocalStorage = getDataFromLocalStorage();
        dataFromLocalStorage.setWorkManagerStatus(WORKER_MANAGER_STATUS.FAILED);
        storeDataToLocalStorage(dataFromLocalStorage);
        String workerSessionId = dataFromLocalStorage.getWorkerSessionId();
        Context context = this.appContext;
        if (context != null) {
            new ErrorLogger(context, convertFDdataToJSONstring(dataFromLocalStorage), str, workerSessionId).send(Boolean.FALSE, dataFromLocalStorage.getBuild_env());
        } else {
            l.q("appContext");
            throw null;
        }
    }

    public final void onSuccess() {
        SharedPreferences sharedPreferences = this.sharedPreference;
        if (sharedPreferences == null) {
            l.q("sharedPreference");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean(this.FD_EXECUTED_SUCCESSFULLY_KEY, true);
        editorEdit.commit();
        Context context = this.appContext;
        if (context != null) {
            new ErrorLogger(context, null, null, null).onSuccess();
        } else {
            l.q("appContext");
            throw null;
        }
    }

    public final void setWorkManagerError(String str) {
        l.e(str, "error");
        System.out.println((Object) l.l("FSDK setWorkManagerError called with error: ", str));
        FD_DATA_TYPE dataFromLocalStorage = getDataFromLocalStorage();
        dataFromLocalStorage.setWorkManagerError(str);
        dataFromLocalStorage.setWorkManagerStatus(WORKER_MANAGER_STATUS.FAILED);
        storeDataToLocalStorage(dataFromLocalStorage);
    }

    public final FD_DATA_RETURN_TYPE start(String str, String str2, String str3, boolean z) {
        l.e(str3, "build_env");
        try {
            System.out.println((Object) "FSDK invocked");
            SharedPreferences sharedPreferences = this.sharedPreference;
            try {
                if (sharedPreferences == null) {
                    l.q("sharedPreference");
                    throw null;
                }
                boolean z2 = sharedPreferences.getBoolean(this.FD_EXECUTED_SUCCESSFULLY_KEY, false);
                FD_DATA_TYPE dataFromLocalStorage = getDataFromLocalStorage();
                if (dataFromLocalStorage.getInstallationId() == null) {
                    dataFromLocalStorage.setInstallationId(HelperFuntions.Companion.randomID());
                }
                if (l.a(dataFromLocalStorage.getBuild_env(), ENVIRONMENT_MODE.UNKNOWN.toString()) || !l.a(dataFromLocalStorage.getBuild_env(), str3)) {
                    dataFromLocalStorage.setBuild_env((l.a(str3, ENVIRONMENT_MODE.dev.toString()) ? ENVIRONMENT_MODE.dev : ENVIRONMENT_MODE.prod).toString());
                }
                System.out.println((Object) l.l("FSDK build env:- ", dataFromLocalStorage.getBuild_env()));
                if (z != dataFromLocalStorage.getPrint_logs()) {
                    dataFromLocalStorage.setPrint_logs(z);
                }
                System.out.println((Object) l.l("FSDK print logs:- ", Boolean.valueOf(dataFromLocalStorage.getPrint_logs())));
                WORKER_MANAGER_STATUS workManagerStatus = dataFromLocalStorage.getWorkManagerStatus();
                if (workManagerStatus == WORKER_MANAGER_STATUS.FAILED) {
                    Context context = this.appContext;
                    if (context == null) {
                        l.q("appContext");
                        throw null;
                    }
                    new ErrorLogger(context, null, null, null).checkAndSend(dataFromLocalStorage.getBuild_env());
                } else if (!z2) {
                    if (workManagerStatus != WORKER_MANAGER_STATUS.SUCCESS) {
                        if (workManagerStatus != WORKER_MANAGER_STATUS.CALLED) {
                            if (workManagerStatus != WORKER_MANAGER_STATUS.RUNNING) {
                                if (workManagerStatus == WORKER_MANAGER_STATUS.PAUSED) {
                                }
                            }
                        }
                        Context context2 = this.appContext;
                        if (context2 != null) {
                            new ErrorLogger(context2, null, null, null).checkAndSend(dataFromLocalStorage.getBuild_env());
                            return getReturnData(dataFromLocalStorage);
                        }
                        l.q("appContext");
                        throw null;
                    }
                    Context context3 = this.appContext;
                    if (context3 == null) {
                        l.q("appContext");
                        throw null;
                    }
                    new ErrorLogger(context3, null, null, null).checkAndSend(dataFromLocalStorage.getBuild_env());
                }
                Context context4 = this.appContext;
                if (context4 == null) {
                    l.q("appContext");
                    throw null;
                }
                if (l.a(new LoadEnvironmentProperties(context4, dataFromLocalStorage.getBuild_env()).getProps("memDump"), "ON") && dataFromLocalStorage.getSuccessCounter() < 3) {
                    FD_DATA_TYPE fd_data_typeStartAnalytics = startAnalytics(dataFromLocalStorage);
                    System.out.println((Object) l.l("FSDK analytics started on counter: ", Integer.valueOf(dataFromLocalStorage.getSuccessCounter())));
                    if (fd_data_typeStartAnalytics != null) {
                        return getReturnData(fd_data_typeStartAnalytics);
                    }
                }
                System.out.println((Object) "FSDK called");
                dataFromLocalStorage.setWorkManagerStatus(WORKER_MANAGER_STATUS.CALLED);
                try {
                    dataFromLocalStorage.setUserId(str);
                    dataFromLocalStorage.setAppSessionId(str2);
                    storeDataToLocalStorage(dataFromLocalStorage);
                    try {
                        Context context5 = this.appContext;
                        if (context5 == null) {
                            l.q("appContext");
                            throw null;
                        }
                        new CurrentLocation(context5).getLocation(Boolean.TRUE);
                        q qVar = q.a;
                        Context context6 = this.appContext;
                        if (context6 != null) {
                            new WorkHandler(context6).taskExecuter();
                            return getReturnData(dataFromLocalStorage);
                        }
                        l.q("appContext");
                        throw null;
                    } catch (Exception e2) {
                        System.out.println((Object) l.l("FSDK location update error: ", e2));
                    }
                } catch (Throwable th) {
                    th = th;
                    onFailed(th.toString());
                    return getReturnData(new FD_DATA_TYPE(null, null, null, null, null, null, WORKER_MANAGER_STATUS.FAILED, null, null, str, null, null, null, null, null, null, null, null, th.toString(), 0, 0L, null, false, null, null, null, null, str2, null, false, null, 0, -201589313, null));
                }
            } catch (Throwable th2) {
                th = th2;
                onFailed(th.toString());
                return getReturnData(new FD_DATA_TYPE(null, null, null, null, null, null, WORKER_MANAGER_STATUS.FAILED, null, null, str, null, null, null, null, null, null, null, null, th.toString(), 0, 0L, null, false, null, null, null, null, str2, null, false, null, 0, -201589313, null));
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final void storeDataToLocalStorage(FD_DATA_TYPE fd_data_type) {
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(fd_data_type);
        if (json != null) {
            SharedPreferences sharedPreferences = this.sharedPreference;
            if (sharedPreferences == null) {
                l.q("sharedPreference");
                throw null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString(this.FD_PREFERENCE_DATA, json);
            editorEdit.commit();
        }
    }
}
