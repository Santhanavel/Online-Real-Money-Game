package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.gameskraft.fraudsdk.BOOL_STATUS;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import com.gameskraft.fraudsdk.FraudDetectionBootup;
import com.gameskraft.fraudsdk.helpers.HelperFuntions;
import com.gameskraft.fraudsdk.helpers.LastInstalledAppHash;
import kotlin.text.d;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Success.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class Success extends Worker {
    private Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Success(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.context = context;
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        FD_DATA_TYPE fd_data_typeConvertStringToFDdata;
        try {
            FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.context);
            FD_DATA_TYPE dataFromLocalStorage = fraudDetectionBootup.getDataFromLocalStorage();
            if (dataFromLocalStorage != null && (dataFromLocalStorage.isAnyNewAppInstalled() || dataFromLocalStorage.getAllPackagesHash() == null)) {
                dataFromLocalStorage.setAllPackagesHash(LastInstalledAppHash.Companion.getCurrentHash(this.context));
                fraudDetectionBootup.storeDataToLocalStorage(dataFromLocalStorage);
            }
            if (dataFromLocalStorage != null) {
                String strConvertFDdataToJSONstring = fraudDetectionBootup.convertFDdataToJSONstring(dataFromLocalStorage);
                String strHash = null;
                if (strConvertFDdataToJSONstring != null && (fd_data_typeConvertStringToFDdata = fraudDetectionBootup.convertStringToFDdata(strConvertFDdataToJSONstring)) != null) {
                    fd_data_typeConvertStringToFDdata.getSdkHashString().setResult(null);
                    fd_data_typeConvertStringToFDdata.getApkSignature().setResult(null);
                    fd_data_typeConvertStringToFDdata.setHmacKey(null);
                    fd_data_typeConvertStringToFDdata.setWorkerSessionId(BOOL_STATUS.UNKNOWN.toString());
                    fd_data_typeConvertStringToFDdata.setAllDataHash(null);
                    fd_data_typeConvertStringToFDdata.setAppSessionId(null);
                    HelperFuntions.Companion companion = HelperFuntions.Companion;
                    byte[] bytes = fd_data_typeConvertStringToFDdata.toString().getBytes(d.f5844b);
                    l.d(bytes, "this as java.lang.String).getBytes(charset)");
                    strHash = companion.hash(bytes);
                }
                if (strHash != null) {
                    dataFromLocalStorage.setAllDataHash(strHash);
                    fraudDetectionBootup.storeDataToLocalStorage(dataFromLocalStorage);
                }
            }
            fraudDetectionBootup.onSuccess();
            System.out.println((Object) "FSDK Success done");
            ListenableWorker.a aVarC = ListenableWorker.a.c();
            l.d(aVarC, "success()");
            return aVarC;
        } catch (Throwable th) {
            new FraudDetectionBootup(this.context).onFailed(th.toString());
            ListenableWorker.a aVarA = ListenableWorker.a.a();
            l.d(aVarA, "{\n            FraudDetec…esult.failure()\n        }");
            return aVarA;
        }
    }
}
