.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;
.super Landroidx/work/CoroutineWorker;
.source "DeviceFingerprintWorker.kt"


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workerParams"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/CoroutineWorker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public doWork(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Landroidx/work/ListenableWorker$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;

    iget v1, v0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;

    invoke-direct {v0, p0, p1}, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;-><init>(Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->result:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->label:I

    const-string v3, "dataBuilder.build()"

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v5, :cond_1

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_1
    new-instance p1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;->context:Landroid/content/Context;

    invoke-direct {p1, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 5
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object p1

    .line 6
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v2

    if-lez v2, :cond_3

    .line 7
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getDeviceFingerprint()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v2

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getWorkerStatus()Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    move-result-object v2

    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    if-ne v2, v6, :cond_3

    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getDeviceFingerprint()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v2

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getResult()Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 8
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled()Z

    move-result v2

    if-nez v2, :cond_3

    .line 9
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getDeviceFingerprint()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object p1

    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getResult()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;

    goto :goto_2

    .line 10
    :cond_3
    new-instance p1, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;->context:Landroid/content/Context;

    invoke-direct {p1, v2}, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;-><init>(Landroid/content/Context;)V

    .line 11
    iput v5, v0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->label:I

    invoke-virtual {p1, v0}, Lcom/gameskraft/fraudsdk/features/DeviceFingerprint;->getFingerprint(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    .line 12
    :cond_4
    :goto_1
    check-cast p1, Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;

    .line 13
    :goto_2
    new-instance v0, Lcom/google/gson/GsonBuilder;

    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v0

    new-array v1, v5, [Lkotlin/k;

    const-string v2, "deviceFingerprint"

    .line 14
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    aput-object p1, v1, v4

    .line 15
    new-instance p1, Landroidx/work/d$a;

    invoke-direct {p1}, Landroidx/work/d$a;-><init>()V

    const/4 v0, 0x0

    :goto_3
    if-ge v0, v5, :cond_5

    .line 16
    aget-object v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    .line 17
    invoke-virtual {v2}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v2}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p1, v6, v2}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_3

    .line 18
    :cond_5
    invoke-virtual {p1}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object p1

    invoke-static {p1, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    invoke-static {p1}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object p1

    const-string v0, "success(output)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p1

    :goto_4
    new-array v0, v5, [Lkotlin/k;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "deviceFingerprintError"

    invoke-static {v1, p1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p1

    aput-object p1, v0, v4

    .line 21
    new-instance p1, Landroidx/work/d$a;

    invoke-direct {p1}, Landroidx/work/d$a;-><init>()V

    :goto_5
    if-ge v4, v5, :cond_6

    .line 22
    aget-object v1, v0, v4

    add-int/lit8 v4, v4, 0x1

    .line 23
    invoke-virtual {v1}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v2, v1}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_5

    .line 24
    :cond_6
    invoke-virtual {p1}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object p1

    invoke-static {p1, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    invoke-static {p1}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object p1

    const-string v0, "{\n            Result.suc\u2026le.toString()))\n        }"

    .line 26
    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method
