package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.gameskraft.fraudsdk.DEVICE_FINGERPRINT_TYPE;
import com.gameskraft.fraudsdk.FD_DATA_TYPE;
import com.gameskraft.fraudsdk.FraudDetectionBootup;
import com.gameskraft.fraudsdk.WORKER_STATUS;
import com.gameskraft.fraudsdk.features.DeviceFingerprint;
import com.gameskraft.fraudsdk.workmanager.configs.WorkManagerConstants;
import com.google.gson.GsonBuilder;
import kotlin.coroutines.intrinsics.c;
import kotlin.k;
import kotlin.m;
import kotlin.o;
import kotlin.t.j.a.d;
import kotlin.t.j.a.f;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DeviceFingerprintWorker.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class DeviceFingerprintWorker extends CoroutineWorker {
    private Context context;

    /* JADX INFO: renamed from: com.gameskraft.fraudsdk.workmanager.workers.DeviceFingerprintWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: DeviceFingerprintWorker.kt */
    @f(c = "com.gameskraft.fraudsdk.workmanager.workers.DeviceFingerprintWorker", f = "DeviceFingerprintWorker.kt", l = {31}, m = "doWork")
    static final class AnonymousClass1 extends d {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(kotlin.t.d<? super AnonymousClass1> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= RecyclerView.UNDEFINED_DURATION;
            return DeviceFingerprintWorker.this.doWork(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceFingerprintWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.context = context;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a7 A[Catch: all -> 0x002c, LOOP:0: B:32:0x00a5->B:33:0x00a7, LOOP_END, TryCatch #0 {all -> 0x002c, blocks: (B:11:0x0028, B:30:0x0082, B:31:0x0084, B:33:0x00a7, B:34:0x00b9, B:18:0x003a, B:20:0x004b, B:22:0x0057, B:24:0x0061, B:26:0x0067, B:27:0x0072), top: B:41:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public Object doWork(kotlin.t.d<? super ListenableWorker.a> dVar) throws Throwable {
        AnonymousClass1 anonymousClass1;
        DEVICE_FINGERPRINT_TYPE result;
        k[] kVarArr;
        androidx.work.d.a aVar;
        int i;
        if (dVar instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) dVar;
            int i2 = anonymousClass1.label;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                anonymousClass1.label = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                anonymousClass1 = new AnonymousClass1(dVar);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(dVar);
        }
        Object fingerprint = anonymousClass1.result;
        Object objD = c.d();
        int i3 = anonymousClass1.label;
        int i4 = 0;
        try {
            if (i3 == 0) {
                m.b(fingerprint);
                FD_DATA_TYPE dataFromLocalStorage = new FraudDetectionBootup(this.context).getDataFromLocalStorage();
                if (dataFromLocalStorage.getSuccessCounter() <= 0 || dataFromLocalStorage.getDeviceFingerprint().getWorkerStatus() != WORKER_STATUS.SUCCEEDED || dataFromLocalStorage.getDeviceFingerprint().getResult() == null || dataFromLocalStorage.isAnyNewAppInstalled()) {
                    DeviceFingerprint deviceFingerprint = new DeviceFingerprint(this.context);
                    anonymousClass1.label = 1;
                    fingerprint = deviceFingerprint.getFingerprint(anonymousClass1);
                    if (fingerprint == objD) {
                        return objD;
                    }
                } else {
                    result = dataFromLocalStorage.getDeviceFingerprint().getResult();
                }
                kVarArr = new k[]{o.a(WorkManagerConstants.DEVICE_FINGERPRINT, new GsonBuilder().disableHtmlEscaping().create().toJson(result))};
                aVar = new androidx.work.d.a();
                i = 0;
                while (i < 1) {
                    k kVar = kVarArr[i];
                    i++;
                    aVar.b((String) kVar.c(), kVar.d());
                }
                androidx.work.d dVarA = aVar.a();
                l.d(dVarA, "dataBuilder.build()");
                ListenableWorker.a aVarD = ListenableWorker.a.d(dVarA);
                l.d(aVarD, "success(output)");
                return aVarD;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            m.b(fingerprint);
            result = (DEVICE_FINGERPRINT_TYPE) fingerprint;
            kVarArr = new k[]{o.a(WorkManagerConstants.DEVICE_FINGERPRINT, new GsonBuilder().disableHtmlEscaping().create().toJson(result))};
            aVar = new androidx.work.d.a();
            i = 0;
            while (i < 1) {
                k kVar2 = kVarArr[i];
                i++;
                aVar.b((String) kVar2.c(), kVar2.d());
            }
            androidx.work.d dVarA2 = aVar.a();
            l.d(dVarA2, "dataBuilder.build()");
            ListenableWorker.a aVarD2 = ListenableWorker.a.d(dVarA2);
            l.d(aVarD2, "success(output)");
            return aVarD2;
        } catch (Throwable th) {
            k[] kVarArr2 = {o.a(WorkManagerConstants.DEVICE_FINGERPRINT_ERROR, th.toString())};
            androidx.work.d.a aVar2 = new androidx.work.d.a();
            while (i4 < 1) {
                k kVar3 = kVarArr2[i4];
                i4++;
                aVar2.b((String) kVar3.c(), kVar3.d());
            }
            androidx.work.d dVarA3 = aVar2.a();
            l.d(dVarA3, "dataBuilder.build()");
            ListenableWorker.a aVarD3 = ListenableWorker.a.d(dVarA3);
            l.d(aVarD3, "{\n            Result.suc…le.toString()))\n        }");
            return aVarD3;
        }
    }
}
