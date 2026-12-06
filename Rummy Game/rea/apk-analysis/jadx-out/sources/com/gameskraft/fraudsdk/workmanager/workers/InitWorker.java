package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import android.os.Build;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.gameskraft.fraudsdk.BOOL_STATUS;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import com.gameskraft.fraudsdk.FraudDetectionBootup;
import com.gameskraft.fraudsdk.LoadEnvironmentProperties;
import com.gameskraft.fraudsdk.WORKER_MANAGER_STATUS;
import com.gameskraft.fraudsdk.helpers.HelperFuntions;
import com.gameskraft.fraudsdk.helpers.HttpRequestHandler;
import com.gameskraft.fraudsdk.helpers.LastInstalledAppHash;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.u.d.l;

/* JADX INFO: compiled from: InitWorker.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class InitWorker extends Worker {
    private Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InitWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.context = context;
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() {
        try {
            FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.context);
            FD_DATA_TYPE dataFromLocalStorage = fraudDetectionBootup.getDataFromLocalStorage();
            dataFromLocalStorage.setWorkManagerStatus(WORKER_MANAGER_STATUS.RUNNING);
            String string = this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName;
            Number numberValueOf = Build.VERSION.SDK_INT > 27 ? Long.valueOf(this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).getLongVersionCode()) : Integer.valueOf(this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionCode);
            if (string == null) {
                string = BOOL_STATUS.UNKNOWN.toString();
            }
            dataFromLocalStorage.setReleaseName(string);
            dataFromLocalStorage.setReleaseVersion(numberValueOf.toString());
            dataFromLocalStorage.setWorkerSessionId(HelperFuntions.Companion.randomID());
            String props = new LoadEnvironmentProperties(this.context, dataFromLocalStorage.getBuild_env()).getProps("baseurl");
            String props2 = new LoadEnvironmentProperties(this.context, dataFromLocalStorage.getBuild_env()).getProps("hMacPath");
            String props3 = new LoadEnvironmentProperties(this.context, dataFromLocalStorage.getBuild_env()).getProps("accessKey");
            String props4 = new LoadEnvironmentProperties(this.context, dataFromLocalStorage.getBuild_env()).getProps(Constants.PHONE_BRAND);
            if (props == null) {
                fraudDetectionBootup.setWorkManagerError("baseurlFD system properties not set properly");
                ListenableWorker.a aVarA = ListenableWorker.a.a();
                l.d(aVarA, "failure()");
                return aVarA;
            }
            if (props2 == null) {
                fraudDetectionBootup.setWorkManagerError("hMacPathFD system properties not set properly");
                ListenableWorker.a aVarA2 = ListenableWorker.a.a();
                l.d(aVarA2, "failure()");
                return aVarA2;
            }
            if (props4 == null) {
                fraudDetectionBootup.setWorkManagerError("brandFD system properties not set properly");
                ListenableWorker.a aVarA3 = ListenableWorker.a.a();
                l.d(aVarA3, "failure()");
                return aVarA3;
            }
            if (props3 == null) {
                fraudDetectionBootup.setWorkManagerError("accessKeyFD system properties not set properly");
                ListenableWorker.a aVarA4 = ListenableWorker.a.a();
                l.d(aVarA4, "failure()");
                return aVarA4;
            }
            dataFromLocalStorage.setBrand(props4);
            dataFromLocalStorage.setAccessKey(props3);
            HttpRequestHandler.CRYPTO_KEY_TYPE crypto_key_type = new HttpRequestHandler().gethmacKey(dataFromLocalStorage.getReleaseVersion(), dataFromLocalStorage.getWorkerSessionId(), dataFromLocalStorage.getBrand(), props, props2, props3, Integer.valueOf(dataFromLocalStorage.getServerApiVerssion()));
            dataFromLocalStorage.setHmacKey(crypto_key_type.getHmacKey());
            dataFromLocalStorage.setMKey(crypto_key_type.getMKey());
            dataFromLocalStorage.setAnyNewAppInstalled(LastInstalledAppHash.Companion.isDifferent(this.context, dataFromLocalStorage));
            fraudDetectionBootup.storeDataToLocalStorage(dataFromLocalStorage);
            ListenableWorker.a aVarC = ListenableWorker.a.c();
            l.d(aVarC, "success()");
            return aVarC;
        } catch (Throwable th) {
            new FraudDetectionBootup(this.context).onFailed(th.toString());
            ListenableWorker.a aVarA5 = ListenableWorker.a.a();
            l.d(aVarA5, "{\n            FraudDetec…esult.failure()\n        }");
            return aVarA5;
        }
    }
}
