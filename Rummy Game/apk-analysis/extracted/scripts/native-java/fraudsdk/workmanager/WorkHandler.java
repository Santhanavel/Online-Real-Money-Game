package com.gameskraft.fraudsdk.workmanager;

import android.content.Context;
import androidx.work.OverwritingInputMerger;
import androidx.work.b;
import androidx.work.n;
import androidx.work.t;
import com.gameskraft.fraudsdk.workmanager.workers.ApkSignatureWorker;
import com.gameskraft.fraudsdk.workmanager.workers.AppCloningWorker;
import com.gameskraft.fraudsdk.workmanager.workers.Catch;
import com.gameskraft.fraudsdk.workmanager.workers.DebugCheckWorker;
import com.gameskraft.fraudsdk.workmanager.workers.DeviceDetailWorker;
import com.gameskraft.fraudsdk.workmanager.workers.DeviceFingerprintWorker;
import com.gameskraft.fraudsdk.workmanager.workers.EmulatorDetectionWorker;
import com.gameskraft.fraudsdk.workmanager.workers.FetchInstallerWorker;
import com.gameskraft.fraudsdk.workmanager.workers.InitWorker;
import com.gameskraft.fraudsdk.workmanager.workers.LocationHandlerWorker;
import com.gameskraft.fraudsdk.workmanager.workers.NetworkDetailWorker;
import com.gameskraft.fraudsdk.workmanager.workers.RootDetectionWorker;
import com.gameskraft.fraudsdk.workmanager.workers.SdkSignatureWorker;
import com.gameskraft.fraudsdk.workmanager.workers.StoreLoaderWorker;
import com.gameskraft.fraudsdk.workmanager.workers.Success;
import com.gameskraft.fraudsdk.workmanager.workers.Upload;
import java.util.concurrent.TimeUnit;
import kotlin.collections.o;
import kotlin.u.d.l;

/* JADX INFO: compiled from: WorkHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class WorkHandler {
    private Context context;
    private final long delayForExecution;

    public WorkHandler(Context context) {
        l.e(context, "appContext");
        this.context = context;
    }

    public final void taskExecuter() {
        b bVarA = new b.a().a();
        l.d(bVarA, "Builder()\n//            …TED)\n            .build()");
        n nVarB = new n.a(InitWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("WORKER STARTED").b();
        l.d(nVarB, "OneTimeWorkRequestBuilde…\n                .build()");
        l.d(new n.a(DebugCheckWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("DebugCheck").b(), "OneTimeWorkRequestBuilde…\n                .build()");
        n nVarB2 = new n.a(NetworkDetailWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("NetworkDetail").b();
        l.d(nVarB2, "OneTimeWorkRequestBuilde…\n                .build()");
        n nVarB3 = new n.a(EmulatorDetectionWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("EmulatorDetection").b();
        l.d(nVarB3, "OneTimeWorkRequestBuilde…\n                .build()");
        l.d(new n.a(FetchInstallerWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("FetchInstaller").b(), "OneTimeWorkRequestBuilde…er\")\n            .build()");
        n nVarB4 = new n.a(RootDetectionWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("RootedWorkerTag").b();
        l.d(nVarB4, "OneTimeWorkRequestBuilde…ag\")\n            .build()");
        n nVarB5 = new n.a(DeviceDetailWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("DeviceDetailWorkerTag").b();
        l.d(nVarB5, "OneTimeWorkRequestBuilde…ag\")\n            .build()");
        n nVarB6 = new n.a(ApkSignatureWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("ApkSignatureWorkerTag").b();
        l.d(nVarB6, "OneTimeWorkRequestBuilde…ag\")\n            .build()");
        n nVarB7 = new n.a(SdkSignatureWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("SdkSignatureWorkerTag").b();
        l.d(nVarB7, "OneTimeWorkRequestBuilde…ag\")\n            .build()");
        n nVar = nVarB7;
        n nVarB8 = new n.a(AppCloningWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("AppCloningWorkerTag").b();
        l.d(nVarB8, "OneTimeWorkRequestBuilde…ag\")\n            .build()");
        n nVar2 = nVarB8;
        n nVarB9 = new n.a(LocationHandlerWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("LocationHandlerWorkerTag").b();
        l.d(nVarB9, "OneTimeWorkRequestBuilde…ag\")\n            .build()");
        n nVarB10 = new n.a(DeviceFingerprintWorker.class).f(this.delayForExecution, TimeUnit.SECONDS).e(bVarA).a("DeviceFingerprintWorkerTag").b();
        l.d(nVarB10, "OneTimeWorkRequestBuilde…ag\")\n            .build()");
        n.a aVarE = new n.a(Catch.class).e(bVarA);
        l.d(aVarE, "OneTimeWorkRequestBuilde…tConstraints(constraints)");
        n.a aVar = aVarE;
        aVar.j(OverwritingInputMerger.class);
        l.d(aVar, "setInputMerger(inputMerger.java)");
        n nVarB11 = aVar.a("catchFD").b();
        l.d(nVarB11, "OneTimeWorkRequestBuilde…\n                .build()");
        n nVar3 = nVarB11;
        n.a aVarE2 = new n.a(StoreLoaderWorker.class).e(bVarA);
        l.d(aVarE2, "OneTimeWorkRequestBuilde…tConstraints(constraints)");
        n.a aVar2 = aVarE2;
        aVar2.j(OverwritingInputMerger.class);
        l.d(aVar2, "setInputMerger(inputMerger.java)");
        l.d(aVar2.a("StoreLoaderWorkerTag").b(), "OneTimeWorkRequestBuilde…\n                .build()");
        n.a aVarE3 = new n.a(Upload.class).e(bVarA);
        l.d(aVarE3, "OneTimeWorkRequestBuilde…tConstraints(constraints)");
        n.a aVar3 = aVarE3;
        aVar3.j(OverwritingInputMerger.class);
        l.d(aVar3, "setInputMerger(inputMerger.java)");
        n nVarB12 = aVar3.a("uploadFD").b();
        l.d(nVarB12, "OneTimeWorkRequestBuilde…\n                .build()");
        n.a aVarE4 = new n.a(Success.class).e(bVarA);
        l.d(aVarE4, "OneTimeWorkRequestBuilde…tConstraints(constraints)");
        n.a aVar4 = aVarE4;
        aVar4.j(OverwritingInputMerger.class);
        l.d(aVar4, "setInputMerger(inputMerger.java)");
        n nVarB13 = aVar4.a("uploadFD").b();
        l.d(nVarB13, "OneTimeWorkRequestBuilde…\n                .build()");
        t tVarJ = t.j(this.context);
        l.d(tVarJ, "getInstance(context)");
        tVarJ.a(nVarB).c(o.k(nVarB2, nVarB3, nVarB4, nVarB5, nVarB6, nVarB9, nVarB10, nVar, nVar2)).b(nVar3).b(nVarB12).b(nVarB13).a();
    }
}
