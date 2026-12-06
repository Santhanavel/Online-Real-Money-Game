package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.gameskraft.fraudsdk.BOOL_STATUS;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import com.gameskraft.fraudsdk.FraudDetectionBootup;
import com.gameskraft.fraudsdk.FraudDetectionBootupKt;
import com.gameskraft.fraudsdk.LoadEnvironmentProperties;
import com.gameskraft.fraudsdk.MEM_DUMP_DATA;
import com.gameskraft.fraudsdk.Profiling.AppProfiler;
import com.gameskraft.fraudsdk.Profiling.MEM_DUMP_OUTPUT;
import com.gameskraft.fraudsdk.helpers.EncryptMessageAes;
import com.gameskraft.fraudsdk.helpers.ErrorStringsContants;
import com.gameskraft.fraudsdk.helpers.HttpRequestHandler;
import com.google.gson.GsonBuilder;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Upload.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class Upload extends Worker {
    private Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Upload(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.context = context;
    }

    private final void incrementCounter(String str) {
        FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.context);
        FD_DATA_TYPE fd_data_typeConvertStringToFDdata = fraudDetectionBootup.convertStringToFDdata(str);
        if (fd_data_typeConvertStringToFDdata != null) {
            fd_data_typeConvertStringToFDdata.setSuccessCounter(3);
            System.out.println((Object) l.l("FSDK (fun incrementCounter) successCounter incremented : ", Integer.valueOf(fd_data_typeConvertStringToFDdata.getSuccessCounter())));
            fraudDetectionBootup.storeDataToLocalStorage(fd_data_typeConvertStringToFDdata);
        }
    }

    private final String refactorUploadData(String str) {
        FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.context);
        FD_DATA_TYPE fd_data_typeConvertStringToFDdata = fraudDetectionBootup.convertStringToFDdata(str);
        String strConvertFDdataToJSONstring = null;
        if (fd_data_typeConvertStringToFDdata != null) {
            fd_data_typeConvertStringToFDdata.setAccessKey(null);
            fd_data_typeConvertStringToFDdata.setAllDataHash(null);
            fd_data_typeConvertStringToFDdata.setAllPackagesHash(null);
            fd_data_typeConvertStringToFDdata.setApkSignatureWithoutHM(null);
            fd_data_typeConvertStringToFDdata.setHmacKey(null);
            fd_data_typeConvertStringToFDdata.setSdkHashStringWithoutHM(null);
            fd_data_typeConvertStringToFDdata.setMKey(null);
            if (l.a(fd_data_typeConvertStringToFDdata.getUserId(), FraudDetectionBootupKt.getSESSION_ID_NOT_SET()) || l.a(fd_data_typeConvertStringToFDdata.getUserId(), BOOL_STATUS.UNKNOWN.toString())) {
                fd_data_typeConvertStringToFDdata.setUserId(null);
            }
            if (l.a(fd_data_typeConvertStringToFDdata.getAppSessionId(), FraudDetectionBootupKt.getSESSION_ID_NOT_SET())) {
                fd_data_typeConvertStringToFDdata.setAppSessionId(null);
            }
            strConvertFDdataToJSONstring = fraudDetectionBootup.convertFDdataToJSONstring(fd_data_typeConvertStringToFDdata);
            if (fd_data_typeConvertStringToFDdata.getPrint_logs()) {
                System.out.println((Object) l.l("FSDK Upload: ", strConvertFDdataToJSONstring));
            }
        }
        return strConvertFDdataToJSONstring;
    }

    private final void stopMemDump(String str) {
        try {
            FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.context);
            FD_DATA_TYPE fd_data_typeConvertStringToFDdata = fraudDetectionBootup.convertStringToFDdata(str);
            if (fd_data_typeConvertStringToFDdata != null) {
                int successCounter = fd_data_typeConvertStringToFDdata.getSuccessCounter();
                MEM_DUMP_DATA mem_dump_data = new MEM_DUMP_DATA(null, null, null, null, 15, null);
                MEM_DUMP_OUTPUT mem_dump_outputStop = AppProfiler.Companion.stop();
                mem_dump_data.setInstallationId(mem_dump_outputStop.getInstallationId());
                if (successCounter == 0) {
                    mem_dump_data.setAll_workers(mem_dump_outputStop);
                    fd_data_typeConvertStringToFDdata.setMemDumpDuration(mem_dump_outputStop.getMaxDuration());
                } else if (successCounter == 1) {
                    mem_dump_data.setLess_cpu_intense_workers(mem_dump_outputStop);
                }
                if (successCounter == 0 || successCounter == 1) {
                    String workerSessionId = fd_data_typeConvertStringToFDdata.getWorkerSessionId();
                    String accessKey = fd_data_typeConvertStringToFDdata.getAccessKey();
                    String strL = l.l(new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("baseurl"), new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("memDumpPath"));
                    if (accessKey != null) {
                        new HttpRequestHandler().postMemDump(strL, mem_dump_data, workerSessionId, accessKey);
                    }
                }
                fd_data_typeConvertStringToFDdata.setSuccessCounter(fd_data_typeConvertStringToFDdata.getSuccessCounter() + 1);
                System.out.println((Object) l.l("FSDK (fun stopMemDump) successCounter incremented : ", Integer.valueOf(fd_data_typeConvertStringToFDdata.getSuccessCounter())));
                fraudDetectionBootup.storeDataToLocalStorage(fd_data_typeConvertStringToFDdata);
            }
        } catch (Exception e2) {
            System.out.println(e2.getStackTrace());
        }
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        try {
            System.out.println((Object) "FSDK upload started");
            String strM = getInputData().m("requestString");
            if (strM == null) {
                throw new Exception(ErrorStringsContants.FD_DATA_NOT_FOUND);
            }
            FD_DATA_TYPE fd_data_typeConvertStringToFDdata = new FraudDetectionBootup(this.context).convertStringToFDdata(strM);
            if (fd_data_typeConvertStringToFDdata == null) {
                throw new Exception(ErrorStringsContants.FD_DATA_NOT_FOUND);
            }
            String workerSessionId = fd_data_typeConvertStringToFDdata.getWorkerSessionId();
            if (workerSessionId == null) {
                throw new Exception(ErrorStringsContants.FD_DATA_NOT_FOUND);
            }
            HttpRequestHandler httpRequestHandler = new HttpRequestHandler();
            String accessKey = fd_data_typeConvertStringToFDdata.getAccessKey();
            if (accessKey == null) {
                new FraudDetectionBootup(this.context).onFailed("accessKeyFD system properties not set properly");
                ListenableWorker.a aVarA = ListenableWorker.a.a();
                l.d(aVarA, "failure()");
                return aVarA;
            }
            String strRefactorUploadData = refactorUploadData(strM);
            if (strRefactorUploadData == null || fd_data_typeConvertStringToFDdata.getMKey() == null) {
                System.out.println((Object) "FSDK upload error: requestDataString is empty");
            } else {
                EncryptMessageAes.Companion companion = EncryptMessageAes.Companion;
                String mKey = fd_data_typeConvertStringToFDdata.getMKey();
                l.c(mKey);
                String strEncrypt = companion.encrypt(strRefactorUploadData, mKey);
                String props = new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("baseurl");
                String props2 = new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("datapath");
                l.l(props, props2);
                fd_data_typeConvertStringToFDdata.getServerApiVerssion();
                String str = ((Object) props) + "/v" + fd_data_typeConvertStringToFDdata.getServerApiVerssion() + ((Object) props2);
                String json = new GsonBuilder().disableHtmlEscaping().create().toJson(new REUQEST_DATA_STRING_V2(strEncrypt, fd_data_typeConvertStringToFDdata.getReleaseVersion(), fd_data_typeConvertStringToFDdata.getSdkVersion()));
                l.d(json, "requestDataString_v2");
                httpRequestHandler.post(str, json, workerSessionId, accessKey);
            }
            if (l.a(new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("memDump"), "ON") && fd_data_typeConvertStringToFDdata.getSuccessCounter() < 3) {
                stopMemDump(strM);
            } else if (fd_data_typeConvertStringToFDdata.getSuccessCounter() < 3) {
                incrementCounter(strM);
            }
            ListenableWorker.a aVarC = ListenableWorker.a.c();
            l.d(aVarC, "success()");
            return aVarC;
        } catch (Throwable th) {
            new FraudDetectionBootup(this.context).onFailed(th.toString());
            System.out.println((Object) "FSDK upload error");
            System.out.println((Object) l.l("FSDK upload ", th));
            ListenableWorker.a aVarA2 = ListenableWorker.a.a();
            l.d(aVarA2, "{\n            FraudDetec…esult.failure()\n        }");
            return aVarA2;
        }
    }
}
