package com.gameskraft.fraudsdk.workmanager.workers;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.d;
import com.gameskraft.fraudsdk.BOOL_STATUS;
import com.gameskraft.fraudsdk.features.DebugCheck;
import com.gameskraft.fraudsdk.workmanager.configs.WorkManagerConstants;
import kotlin.k;
import kotlin.o;
import kotlin.u.d.l;

/* JADX INFO: compiled from: DebugCheckWorker.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class DebugCheckWorker extends Worker {
    private final Context appContext;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DebugCheckWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        l.e(context, "appContext");
        l.e(workerParameters, "workerParams");
        this.appContext = context;
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a doWork() throws Throwable {
        int i = 0;
        try {
            Boolean boolCheckDebugableStatus = new DebugCheck(this.appContext).checkDebugableStatus();
            BOOL_STATUS bool_status = BOOL_STATUS.UNKNOWN;
            if (l.a(boolCheckDebugableStatus, Boolean.TRUE)) {
                bool_status = BOOL_STATUS.YES;
            } else if (l.a(boolCheckDebugableStatus, Boolean.FALSE)) {
                bool_status = BOOL_STATUS.NO;
            }
            k[] kVarArr = {o.a(WorkManagerConstants.IS_DEBUGGABLE, bool_status.toString())};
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
        } catch (Throwable th) {
            k[] kVarArr2 = {o.a(WorkManagerConstants.IS_DEBUGGABLE_ERROR, th.toString())};
            d.a aVar2 = new d.a();
            while (i < 1) {
                k kVar2 = kVarArr2[i];
                i++;
                aVar2.b((String) kVar2.c(), kVar2.d());
            }
            d dVarA2 = aVar2.a();
            l.d(dVarA2, "dataBuilder.build()");
            ListenableWorker.a aVarD2 = ListenableWorker.a.d(dVarA2);
            l.d(aVarD2, "{\n            Result.suc…le.toString()))\n        }");
            return aVarD2;
        }
    }
}
