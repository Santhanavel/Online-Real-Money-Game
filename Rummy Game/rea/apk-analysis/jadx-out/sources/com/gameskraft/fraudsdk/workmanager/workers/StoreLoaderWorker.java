package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import com.gameskraft.fraudsdk.FraudDetectionBootup;
import com.gameskraft.fraudsdk.LoadEnvironmentProperties;
import com.gameskraft.fraudsdk.StoreLoader.Store;
import com.gameskraft.fraudsdk.helpers.ErrorStringsContants;
import kotlin.k;
import kotlin.o;
import kotlin.u.d.l;

/* JADX INFO: compiled from: StoreLoaderWorker.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class StoreLoaderWorker extends Worker {
    private Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreLoaderWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.context = context;
    }

    /* JADX WARN: Not initialized variable reg: 18, insn: 0x01a6: MOVE (r3 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:46:0x01a6 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x01a8: MOVE (r2 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY]), block:B:46:0x01a6 */
    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() throws Throwable {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7 = "success(workDataOf(\"requ…tring\" to requestString))";
        String str8 = "dataBuilder.build()";
        String strM = getInputData().m("requestString");
        try {
            FraudDetectionBootup fraudDetectionBootup = new FraudDetectionBootup(this.context);
            System.out.println((Object) "FSDK CPP invocked");
            try {
                if (strM == null) {
                    str7 = "success(workDataOf(\"requ…tring\" to requestString))";
                    str8 = "dataBuilder.build()";
                } else {
                    FD_DATA_TYPE fd_data_typeConvertStringToFDdata = fraudDetectionBootup.convertStringToFDdata(strM);
                    if (fd_data_typeConvertStringToFDdata == null) {
                        throw new Exception(ErrorStringsContants.FD_DATA_NOT_FOUND);
                    }
                    String releaseVersion = fd_data_typeConvertStringToFDdata.getReleaseVersion();
                    String workerSessionId = fd_data_typeConvertStringToFDdata.getWorkerSessionId();
                    String brand = fd_data_typeConvertStringToFDdata.getBrand();
                    String props = new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("baseurl");
                    String props2 = new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("apkSigPath");
                    String props3 = new LoadEnvironmentProperties(this.context, fd_data_typeConvertStringToFDdata.getBuild_env()).getProps("sdkSigPath");
                    String hmacKey = fd_data_typeConvertStringToFDdata.getHmacKey();
                    String accessKey = fd_data_typeConvertStringToFDdata.getAccessKey();
                    if (releaseVersion == null || workerSessionId == null || brand == null || props == null || hmacKey == null || accessKey == null) {
                        str7 = "success(workDataOf(\"requ…tring\" to requestString))";
                        str8 = "dataBuilder.build()";
                        System.out.println((Object) ("FSDK CPP CONFIG ERROR: " + releaseVersion + ' ' + workerSessionId + ' ' + brand + ' ' + ((Object) props) + ' ' + ((Object) hmacKey) + ' ' + ((Object) accessKey)));
                        new FraudDetectionBootup(this.context).onCPFailed(ErrorStringsContants.FD_CONFIG_NOT_SET);
                    } else if (fd_data_typeConvertStringToFDdata.getSuccessCounter() <= 0 || fd_data_typeConvertStringToFDdata.isAnyNewAppInstalled()) {
                        Store store = new Store(this.context);
                        System.out.println((Object) "FSDK Store Loader invocked");
                        if (props3 != null) {
                            String strL = l.l(props, props3);
                            System.out.println((Object) "FSDK CPP SDK VALIDATION invocked");
                            str5 = accessKey;
                            str6 = hmacKey;
                            store.startSDKvalidation(releaseVersion, workerSessionId, brand, strL, str6, str5);
                        } else {
                            str5 = accessKey;
                            str6 = hmacKey;
                        }
                        if (props2 != 0) {
                            String strL2 = l.l(props, props2);
                            System.out.println((Object) "FSDK CPP APK VALIDATION invocked");
                            store.startAPKvalidation(releaseVersion, workerSessionId, brand, strL2, str6, str5);
                        }
                    } else {
                        System.out.println((Object) ("FSDK CPP Bypassed counter: " + fd_data_typeConvertStringToFDdata.getSuccessCounter() + " isAnyNewAppInstalled : " + fd_data_typeConvertStringToFDdata.isAnyNewAppInstalled()));
                        str7 = "success(workDataOf(\"requ…tring\" to requestString))";
                        str8 = "dataBuilder.build()";
                    }
                }
                k[] kVarArr = {o.a("requestString", strM)};
                d.a aVar = new d.a();
                int i = 0;
                while (i < 1) {
                    k kVar = kVarArr[i];
                    i++;
                    aVar.b((String) kVar.c(), kVar.d());
                }
                d dVarA = aVar.a();
                str2 = str8;
                try {
                    l.d(dVarA, str2);
                    ListenableWorker.a aVarD = ListenableWorker.a.d(dVarA);
                    str = str7;
                    try {
                        l.d(aVarD, str);
                        return aVarD;
                    } catch (Throwable th) {
                        th = th;
                        System.out.println((Object) l.l("FSDK Store Loader Error: ", th));
                        new FraudDetectionBootup(this.context).onCPFailed(th.toString());
                        k kVarA = o.a("requestString", strM);
                        int i2 = 0;
                        k[] kVarArr2 = {kVarA};
                        d.a aVar2 = new d.a();
                        while (i2 < 1) {
                            k kVar2 = kVarArr2[i2];
                            i2++;
                            aVar2.b((String) kVar2.c(), kVar2.d());
                        }
                        d dVarA2 = aVar2.a();
                        l.d(dVarA2, str2);
                        ListenableWorker.a aVarD2 = ListenableWorker.a.d(dVarA2);
                        l.d(aVarD2, str);
                        return aVarD2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str = str7;
                }
            } catch (Throwable th3) {
                th = th3;
                str = str3;
                str2 = str4;
            }
        } catch (Throwable th4) {
            th = th4;
            str = "success(workDataOf(\"requ…tring\" to requestString))";
            str2 = "dataBuilder.build()";
        }
    }
}
