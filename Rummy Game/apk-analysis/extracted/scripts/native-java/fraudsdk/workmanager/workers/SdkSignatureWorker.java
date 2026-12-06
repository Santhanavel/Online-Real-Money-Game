package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.gameskraft.fraudsdk.BOOL_STATUS;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import com.gameskraft.fraudsdk.FraudDetectionBootup;
import com.gameskraft.fraudsdk.HMAC_DATA_TYPE;
import com.gameskraft.fraudsdk.WORKER_STATUS;
import com.gameskraft.fraudsdk.features.SdkSignatureValidation;
import com.gameskraft.fraudsdk.helpers.Encrypt;
import com.gameskraft.fraudsdk.helpers.ErrorStringsContants;
import com.gameskraft.fraudsdk.workmanager.configs.WorkManagerConstants;
import com.google.gson.GsonBuilder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.k;
import kotlin.o;
import kotlin.u.d.l;

/* JADX INFO: compiled from: SdkSignatureWorker.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class SdkSignatureWorker extends Worker {
    private Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SdkSignatureWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.context = context;
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() throws Throwable {
        int i = 0;
        try {
            FD_DATA_TYPE dataFromLocalStorage = new FraudDetectionBootup(this.context).getDataFromLocalStorage();
            String sdkSignature = (dataFromLocalStorage.getSuccessCounter() <= 0 || dataFromLocalStorage.getSdkHashString().getWorkerStatus() != WORKER_STATUS.SUCCEEDED || dataFromLocalStorage.getSdkHashStringWithoutHM() == null || dataFromLocalStorage.isAnyNewAppInstalled()) ? new SdkSignatureValidation(this.context).getSdkSignature() : dataFromLocalStorage.getSdkHashStringWithoutHM();
            String hmacKey = dataFromLocalStorage.getHmacKey();
            if (!l.a(hmacKey, BOOL_STATUS.UNKNOWN.toString()) && hmacKey != null) {
                Encrypt.Companion companion = Encrypt.Companion;
                l.c(sdkSignature);
                Charset charset = StandardCharsets.UTF_8;
                l.d(charset, "UTF_8");
                byte[] bytes = sdkSignature.getBytes(charset);
                l.d(bytes, "this as java.lang.String).getBytes(charset)");
                k[] kVarArr = {o.a(WorkManagerConstants.SDK_HASH_STRING, new GsonBuilder().disableHtmlEscaping().create().toJson(new HMAC_DATA_TYPE(companion.createHmacSha256(bytes, hmacKey), sdkSignature)))};
                d.a aVar = new d.a();
                int i2 = 0;
                while (i2 < 1) {
                    k kVar = kVarArr[i2];
                    i2++;
                    aVar.b((String) kVar.c(), kVar.d());
                }
                d dVarA = aVar.a();
                l.d(dVarA, "dataBuilder.build()");
                ListenableWorker.a aVarD = ListenableWorker.a.d(dVarA);
                l.d(aVarD, "success(output)");
                return aVarD;
            }
            k[] kVarArr2 = {o.a(WorkManagerConstants.APK_SIGNATURE_NAME_ERROR, ErrorStringsContants.HMAC_KEY_GENERATION_FAILED)};
            d.a aVar2 = new d.a();
            int i3 = 0;
            while (i3 < 1) {
                k kVar2 = kVarArr2[i3];
                i3++;
                aVar2.b((String) kVar2.c(), kVar2.d());
            }
            d dVarA2 = aVar2.a();
            l.d(dVarA2, "dataBuilder.build()");
            ListenableWorker.a aVarD2 = ListenableWorker.a.d(dVarA2);
            l.d(aVarD2, "success(workDataOf(WorkM…C_KEY_GENERATION_FAILED))");
            return aVarD2;
        } catch (Throwable th) {
            k[] kVarArr3 = {o.a(WorkManagerConstants.SDK_HASH_STRING_ERROR, th.toString())};
            d.a aVar3 = new d.a();
            while (i < 1) {
                k kVar3 = kVarArr3[i];
                i++;
                aVar3.b((String) kVar3.c(), kVar3.d());
            }
            d dVarA3 = aVar3.a();
            l.d(dVarA3, "dataBuilder.build()");
            ListenableWorker.a aVarD3 = ListenableWorker.a.d(dVarA3);
            l.d(aVarD3, "{\n            Result.suc…le.toString()))\n        }");
            return aVarD3;
        }
    }
}
