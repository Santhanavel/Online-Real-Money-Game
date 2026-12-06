.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/Catch;
.super Landroidx/work/Worker;
.source "Catch.kt"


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
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Catch;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final convertIntoBoolStatus(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/BOOL_STATUS;
    .locals 1

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->YES:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v0}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->YES:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    goto :goto_0

    .line 2
    :cond_0
    sget-object v0, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->NO:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v0}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->NO:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    goto :goto_0

    .line 3
    :cond_1
    sget-object p1, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    :goto_0
    return-object p1
.end method

.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 18

    move-object/from16 v1, p0

    .line 1
    const-class v0, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;

    :try_start_0
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "FSDK caching started"

    .line 2
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 3
    new-instance v2, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v3, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/Catch;->context:Landroid/content/Context;

    invoke-direct {v2, v3}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 4
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v3

    .line 5
    new-instance v4, Lcom/google/gson/GsonBuilder;

    invoke-direct {v4}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v4}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v4

    .line 6
    new-instance v11, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x7

    const/4 v10, 0x0

    move-object v5, v11

    invoke-direct/range {v5 .. v10}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 7
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v5

    const-string v6, "networkDetails"

    invoke-virtual {v5, v6}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_0

    .line 8
    const-class v6, Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;

    invoke-virtual {v4, v5, v6}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    const-string v6, "gson.fromJson(detailStr,\u2026DETAILS_TYPE::class.java)"

    invoke-static {v5, v6}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;

    .line 9
    new-instance v6, Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;

    .line 10
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;->isFast()Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1, v7}, Lcom/gameskraft/fraudsdk/workmanager/workers/Catch;->convertIntoBoolStatus(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    move-result-object v7

    .line 11
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;->getType()Ljava/lang/String;

    move-result-object v8

    .line 12
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;->getMacAddress()Ljava/lang/String;

    move-result-object v5

    .line 13
    invoke-direct {v6, v7, v8, v5}, Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;-><init>(Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 14
    sget-object v5, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v11, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v5

    const-string v6, "networkDetailsError"

    invoke-virtual {v5, v6}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v11, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 16
    sget-object v5, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v11, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 17
    :goto_0
    invoke-virtual {v3, v11}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setNetworkDetails(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 18
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x7

    const/16 v17, 0x0

    move-object v12, v5

    invoke-direct/range {v12 .. v17}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 19
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "isEmulator"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_1

    .line 20
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "isEmulatorError"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 21
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_1

    .line 22
    :cond_1
    const-class v7, Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;

    invoke-virtual {v4, v6, v7}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "gson.fromJson(emuData, E\u2026AMETERS_TYPE::class.java)"

    invoke-static {v6, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;

    .line 23
    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 24
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 25
    :goto_1
    invoke-virtual {v3, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setEmulatorParams(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 26
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x7

    const/4 v12, 0x0

    move-object v7, v5

    invoke-direct/range {v7 .. v12}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 27
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "isRooted"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_2

    .line 28
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "isRootedError"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 29
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_2

    .line 30
    :cond_2
    invoke-virtual {v1, v6}, Lcom/gameskraft/fraudsdk/workmanager/workers/Catch;->convertIntoBoolStatus(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 31
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 32
    :goto_2
    invoke-virtual {v3, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setRooted(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 33
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x7

    const/4 v12, 0x0

    move-object v7, v5

    invoke-direct/range {v7 .. v12}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 34
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "deviceDetails"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_3

    .line 35
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "deviceDetailsError"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 36
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_3

    .line 37
    :cond_3
    const-class v7, Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;

    invoke-virtual {v4, v6, v7}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "gson.fromJson(_deviceDet\u2026_DETAIL_TYPE::class.java)"

    invoke-static {v6, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;

    .line 38
    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 39
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 40
    :goto_3
    invoke-virtual {v3, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setDeviceDetails(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 41
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x7

    const/4 v12, 0x0

    move-object v7, v5

    invoke-direct/range {v7 .. v12}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 42
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "userLocationDetails"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_4

    .line 43
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "userLocationDetailsError"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 44
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_4

    .line 45
    :cond_4
    const-class v7, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;

    invoke-virtual {v4, v6, v7}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    const-string v7, "gson.fromJson(_userLocat\u2026OCATION_TYPE::class.java)"

    invoke-static {v6, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;

    .line 46
    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 47
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 48
    :goto_4
    invoke-virtual {v3, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setUserLocation(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 49
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x7

    const/4 v12, 0x0

    move-object v7, v5

    invoke-direct/range {v7 .. v12}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 50
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "apkSignature"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_5

    .line 51
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "apkSignatureError"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 52
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_5

    .line 53
    :cond_5
    invoke-virtual {v4, v6, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;

    .line 54
    invoke-virtual {v6}, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;->getHmac()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 55
    invoke-virtual {v6}, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;->getRaw()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setApkSignatureWithoutHM(Ljava/lang/String;)V

    .line 56
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 57
    :goto_5
    invoke-virtual {v3, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setApkSignature(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 58
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x7

    const/4 v12, 0x0

    move-object v7, v5

    invoke-direct/range {v7 .. v12}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 59
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "deviceFingerprint"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_6

    .line 60
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "deviceFingerprintError"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 61
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_6

    .line 62
    :cond_6
    const-class v7, Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;

    invoke-virtual {v4, v6, v7}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 63
    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 64
    :goto_6
    invoke-virtual {v3, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setDeviceFingerprint(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 65
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x7

    const/4 v12, 0x0

    move-object v7, v5

    invoke-direct/range {v7 .. v12}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 66
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v6

    const-string v7, "sdkHashString"

    invoke-virtual {v6, v7}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-nez v6, :cond_7

    .line 67
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v0

    const-string v6, "sdkHashStringError"

    invoke-virtual {v0, v6}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 68
    sget-object v0, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    goto :goto_7

    .line 69
    :cond_7
    invoke-virtual {v4, v6, v0}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;

    .line 70
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;->getHmac()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 71
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;->getRaw()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setSdkHashStringWithoutHM(Ljava/lang/String;)V

    .line 72
    sget-object v0, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v5, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 73
    :goto_7
    invoke-virtual {v3, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setSdkHashString(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 74
    new-instance v0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x7

    const/4 v11, 0x0

    move-object v6, v0

    invoke-direct/range {v6 .. v11}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 75
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v5

    const-string v6, "appCloningDetails"

    invoke-virtual {v5, v6}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-class v6, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    .line 76
    invoke-virtual {v4, v5, v6}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    .line 77
    invoke-virtual {v0, v4}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 78
    sget-object v5, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v0, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    if-nez v4, :cond_8

    .line 79
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v4

    const-string v5, "appCloningDetailsError"

    invoke-virtual {v4, v5}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 80
    sget-object v4, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v0, v4}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V

    .line 81
    :cond_8
    invoke-virtual {v3, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAppCloningDetails(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V

    .line 82
    sget-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->SUCCESS:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v3, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkManagerStatus(Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;)V

    .line 83
    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    .line 84
    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertFDdataToJSONstring(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Ljava/lang/String;

    move-result-object v0

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v4, "FSDK caching done"

    .line 85
    invoke-virtual {v2, v4}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 86
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getPrint_logs()Z

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_9

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v4, "FSDK Cached: "

    .line 87
    invoke-static {v4, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    :cond_9
    new-array v2, v3, [Lkotlin/k;

    const-string v4, "requestString"

    .line 88
    invoke-static {v4, v0}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v0

    const/4 v4, 0x0

    aput-object v0, v2, v4

    .line 89
    new-instance v0, Landroidx/work/d$a;

    invoke-direct {v0}, Landroidx/work/d$a;-><init>()V

    :goto_8
    if-ge v4, v3, :cond_a

    .line 90
    aget-object v5, v2, v4

    add-int/lit8 v4, v4, 0x1

    .line 91
    invoke-virtual {v5}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v0, v6, v5}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_8

    .line 92
    :cond_a
    invoke-virtual {v0}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v0

    const-string v2, "dataBuilder.build()"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 93
    invoke-static {v0}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v2, "success(workDataOf(\"requestString\" to jsonStr))"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    .line 94
    new-instance v2, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v3, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/Catch;->context:Landroid/content/Context;

    invoke-direct {v2, v3}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onFailed(Ljava/lang/String;)V

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "FSDK caching error"

    .line 95
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "FSDK caching "

    .line 96
    invoke-static {v3, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 97
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v2, "{\n            FraudDetec\u2026esult.failure()\n        }"

    .line 98
    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
