package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.gameskraft.fraudsdk.APP_CLONING_DETAILS_TYPE;
import com.gameskraft.fraudsdk.BOOL_STATUS;
import com.gameskraft.fraudsdk.DEVICE_DETAIL_TYPE;
import com.gameskraft.fraudsdk.DEVICE_FINGERPRINT_TYPE;
import com.gameskraft.fraudsdk.EMULATOR_PARAMETERS_TYPE;
import com.gameskraft.fraudsdk.FD_DATA_DETAIL_TYPE;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import com.gameskraft.fraudsdk.FraudDetectionBootup;
import com.gameskraft.fraudsdk.HMAC_DATA_TYPE;
import com.gameskraft.fraudsdk.NETWORK_DETAILS_TYPE;
import com.gameskraft.fraudsdk.USER_LOCATION_TYPE;
import com.gameskraft.fraudsdk.WORKER_MANAGER_STATUS;
import com.gameskraft.fraudsdk.WORKER_STATUS;
import com.gameskraft.fraudsdk.workmanager.configs.WorkManagerConstants;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.k;
import kotlin.o;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Catch.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class Catch extends Worker {
    private Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Catch(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.context = context;
    }

    public final BOOL_STATUS convertIntoBoolStatus(String str) {
        if (l.a(str, BOOL_STATUS.YES.toString())) {
            return BOOL_STATUS.YES;
        }
        return l.a(str, BOOL_STATUS.NO.toString()) ? BOOL_STATUS.NO : BOOL_STATUS.UNKNOWN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        try {
            System.out.println((Object) "FSDK caching started");
            FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.context);
            FD_DATA_TYPE dataFromLocalStorage = fraudDetectionBootup.getDataFromLocalStorage();
            Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
            FD_DATA_DETAIL_TYPE fd_data_detail_type = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM = getInputData().m(WorkManagerConstants.NETWORK_DETAILS);
            if (strM != null) {
                Object objFromJson = gsonCreate.fromJson(strM, (Class<Object>) NETWORK_DETAILS_TYPE.class);
                l.d(objFromJson, "gson.fromJson(detailStr,…DETAILS_TYPE::class.java)");
                NETWORK_DETAILS_TYPE network_details_type = (NETWORK_DETAILS_TYPE) objFromJson;
                fd_data_detail_type.setResult(new NETWORK_DETAILS_TYPE(convertIntoBoolStatus(String.valueOf(network_details_type.isFast())), network_details_type.getType(), network_details_type.getMacAddress()));
                fd_data_detail_type.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            } else {
                fd_data_detail_type.setError(getInputData().m(WorkManagerConstants.NETWORK_DETAILS_ERROR));
                fd_data_detail_type.setWorkerStatus(WORKER_STATUS.FAILED);
            }
            dataFromLocalStorage.setNetworkDetails(fd_data_detail_type);
            FD_DATA_DETAIL_TYPE fd_data_detail_type2 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM2 = getInputData().m(WorkManagerConstants.IS_EMULATOR);
            if (strM2 == null) {
                fd_data_detail_type2.setError(getInputData().m(WorkManagerConstants.IS_EMULATOR_ERROR));
                fd_data_detail_type2.setWorkerStatus(WORKER_STATUS.FAILED);
            } else {
                Object objFromJson2 = gsonCreate.fromJson(strM2, (Class<Object>) EMULATOR_PARAMETERS_TYPE.class);
                l.d(objFromJson2, "gson.fromJson(emuData, E…AMETERS_TYPE::class.java)");
                fd_data_detail_type2.setResult((EMULATOR_PARAMETERS_TYPE) objFromJson2);
                fd_data_detail_type2.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            }
            dataFromLocalStorage.setEmulatorParams(fd_data_detail_type2);
            FD_DATA_DETAIL_TYPE fd_data_detail_type3 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM3 = getInputData().m(WorkManagerConstants.IS_ROOTED);
            if (strM3 == null) {
                fd_data_detail_type3.setError(getInputData().m(WorkManagerConstants.IS_ROOTED_ERROR));
                fd_data_detail_type3.setWorkerStatus(WORKER_STATUS.FAILED);
            } else {
                fd_data_detail_type3.setResult(convertIntoBoolStatus(strM3));
                fd_data_detail_type3.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            }
            dataFromLocalStorage.setRooted(fd_data_detail_type3);
            FD_DATA_DETAIL_TYPE fd_data_detail_type4 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM4 = getInputData().m(WorkManagerConstants.DEVICE_DETAILS);
            if (strM4 == null) {
                fd_data_detail_type4.setError(getInputData().m(WorkManagerConstants.DEVICE_DETAILS_ERROR));
                fd_data_detail_type4.setWorkerStatus(WORKER_STATUS.FAILED);
            } else {
                Object objFromJson3 = gsonCreate.fromJson(strM4, (Class<Object>) DEVICE_DETAIL_TYPE.class);
                l.d(objFromJson3, "gson.fromJson(_deviceDet…_DETAIL_TYPE::class.java)");
                fd_data_detail_type4.setResult((DEVICE_DETAIL_TYPE) objFromJson3);
                fd_data_detail_type4.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            }
            dataFromLocalStorage.setDeviceDetails(fd_data_detail_type4);
            FD_DATA_DETAIL_TYPE fd_data_detail_type5 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM5 = getInputData().m(WorkManagerConstants.USER_LOCATION_DETAILS);
            if (strM5 == null) {
                fd_data_detail_type5.setError(getInputData().m(WorkManagerConstants.USER_LOCATION_DETAILS_ERROR));
                fd_data_detail_type5.setWorkerStatus(WORKER_STATUS.FAILED);
            } else {
                Object objFromJson4 = gsonCreate.fromJson(strM5, (Class<Object>) USER_LOCATION_TYPE.class);
                l.d(objFromJson4, "gson.fromJson(_userLocat…OCATION_TYPE::class.java)");
                fd_data_detail_type5.setResult((USER_LOCATION_TYPE) objFromJson4);
                fd_data_detail_type5.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            }
            dataFromLocalStorage.setUserLocation(fd_data_detail_type5);
            FD_DATA_DETAIL_TYPE fd_data_detail_type6 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM6 = getInputData().m(WorkManagerConstants.APK_SIGNATURE_NAME);
            if (strM6 == null) {
                fd_data_detail_type6.setError(getInputData().m(WorkManagerConstants.APK_SIGNATURE_NAME_ERROR));
                fd_data_detail_type6.setWorkerStatus(WORKER_STATUS.FAILED);
            } else {
                HMAC_DATA_TYPE hmac_data_type = (HMAC_DATA_TYPE) gsonCreate.fromJson(strM6, HMAC_DATA_TYPE.class);
                fd_data_detail_type6.setResult(hmac_data_type.getHmac());
                dataFromLocalStorage.setApkSignatureWithoutHM(hmac_data_type.getRaw());
                fd_data_detail_type6.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            }
            dataFromLocalStorage.setApkSignature(fd_data_detail_type6);
            FD_DATA_DETAIL_TYPE fd_data_detail_type7 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM7 = getInputData().m(WorkManagerConstants.DEVICE_FINGERPRINT);
            if (strM7 == null) {
                fd_data_detail_type7.setError(getInputData().m(WorkManagerConstants.DEVICE_FINGERPRINT_ERROR));
                fd_data_detail_type7.setWorkerStatus(WORKER_STATUS.FAILED);
            } else {
                fd_data_detail_type7.setResult(gsonCreate.fromJson(strM7, DEVICE_FINGERPRINT_TYPE.class));
                fd_data_detail_type7.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            }
            dataFromLocalStorage.setDeviceFingerprint(fd_data_detail_type7);
            FD_DATA_DETAIL_TYPE fd_data_detail_type8 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            String strM8 = getInputData().m(WorkManagerConstants.SDK_HASH_STRING);
            if (strM8 == null) {
                fd_data_detail_type8.setError(getInputData().m(WorkManagerConstants.SDK_HASH_STRING_ERROR));
                fd_data_detail_type8.setWorkerStatus(WORKER_STATUS.FAILED);
            } else {
                HMAC_DATA_TYPE hmac_data_type2 = (HMAC_DATA_TYPE) gsonCreate.fromJson(strM8, HMAC_DATA_TYPE.class);
                fd_data_detail_type8.setResult(hmac_data_type2.getHmac());
                dataFromLocalStorage.setSdkHashStringWithoutHM(hmac_data_type2.getRaw());
                fd_data_detail_type8.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            }
            dataFromLocalStorage.setSdkHashString(fd_data_detail_type8);
            FD_DATA_DETAIL_TYPE fd_data_detail_type9 = new FD_DATA_DETAIL_TYPE(null, null, null, 7, null);
            APP_CLONING_DETAILS_TYPE app_cloning_details_type = (APP_CLONING_DETAILS_TYPE) gsonCreate.fromJson(getInputData().m(WorkManagerConstants.APP_CLONING_DETAILS), APP_CLONING_DETAILS_TYPE.class);
            fd_data_detail_type9.setResult(app_cloning_details_type);
            fd_data_detail_type9.setWorkerStatus(WORKER_STATUS.SUCCEEDED);
            if (app_cloning_details_type == null) {
                fd_data_detail_type9.setError(getInputData().m(WorkManagerConstants.APP_CLONING_DETAILS_ERROR));
                fd_data_detail_type9.setWorkerStatus(WORKER_STATUS.FAILED);
            }
            dataFromLocalStorage.setAppCloningDetails(fd_data_detail_type9);
            dataFromLocalStorage.setWorkManagerStatus(WORKER_MANAGER_STATUS.SUCCESS);
            fraudDetectionBootup.storeDataToLocalStorage(dataFromLocalStorage);
            String strConvertFDdataToJSONstring = fraudDetectionBootup.convertFDdataToJSONstring(dataFromLocalStorage);
            System.out.println((Object) "FSDK caching done");
            if (dataFromLocalStorage.getPrint_logs()) {
                System.out.println((Object) l.l("FSDK Cached: ", strConvertFDdataToJSONstring));
            }
            int i = 0;
            k[] kVarArr = {o.a("requestString", strConvertFDdataToJSONstring)};
            d.a aVar = new d.a();
            while (i < 1) {
                k kVar = kVarArr[i];
                i++;
                aVar.b((String) kVar.c(), kVar.d());
            }
            d dVarA = aVar.a();
            l.d(dVarA, "dataBuilder.build()");
            ListenableWorker.a aVarD = ListenableWorker.a.d(dVarA);
            l.d(aVarD, "success(workDataOf(\"requestString\" to jsonStr))");
            return aVarD;
        } catch (Throwable th) {
            new FraudDetectionBootup(this.context).onFailed(th.toString());
            System.out.println((Object) "FSDK caching error");
            System.out.println((Object) l.l("FSDK caching ", th));
            ListenableWorker.a aVarA = ListenableWorker.a.a();
            l.d(aVarA, "{\n            FraudDetec…esult.failure()\n        }");
            return aVarA;
        }
    }
}
