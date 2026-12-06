.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;
.super Landroidx/work/Worker;
.source "Upload.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    return-void
.end method

.method private final incrementCounter(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 v1, 0x3

    .line 3
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setSuccessCounter(I)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 4
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v3, "FSDK (fun incrementCounter) successCounter incremented : "

    invoke-static {v3, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 5
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    :cond_0
    return-void
.end method

.method private final refactorUploadData(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object p1

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    .line 3
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAccessKey(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAllDataHash(Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAllPackagesHash(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setApkSignatureWithoutHM(Ljava/lang/String;)V

    .line 7
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setHmacKey(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setSdkHashStringWithoutHM(Ljava/lang/String;)V

    .line 9
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setMKey(Ljava/lang/String;)V

    .line 10
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getUserId()Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getUserId()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v3}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 11
    :cond_0
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setUserId(Ljava/lang/String;)V

    .line 12
    :cond_1
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getAppSessionId()Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    .line 13
    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAppSessionId(Ljava/lang/String;)V

    .line 14
    :cond_2
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertFDdataToJSONstring(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getPrint_logs()Z

    move-result p1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_3

    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v0, "FSDK Upload: "

    .line 16
    invoke-static {v0, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    :cond_3
    return-object v1
.end method

.method private final stopMemDump(Ljava/lang/String;)V
    .locals 10

    .line 1
    :try_start_0
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 3
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v1

    .line 4
    new-instance v9, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xf

    const/4 v8, 0x0

    move-object v2, v9

    invoke-direct/range {v2 .. v8}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;-><init>(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 5
    sget-object v2, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->Companion:Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->stop()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v2

    .line 6
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->getInstallationId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v9, v3}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->setInstallationId(Ljava/lang/String;)V

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v3, :cond_0

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v9, v2}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->setLess_cpu_intense_workers(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V

    goto :goto_0

    .line 8
    :cond_1
    invoke-virtual {v9, v2}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->setAll_workers(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V

    .line 9
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->getMaxDuration()J

    move-result-wide v4

    invoke-virtual {p1, v4, v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setMemDumpDuration(J)V

    :goto_0
    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_2

    goto :goto_1

    .line 10
    :cond_2
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkerSessionId()Ljava/lang/String;

    move-result-object v1

    .line 11
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getAccessKey()Ljava/lang/String;

    move-result-object v2

    .line 12
    new-instance v4, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v5, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v5, "baseurl"

    invoke-virtual {v4, v5}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v6, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v5, v6, v7}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v6, "memDumpPath"

    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    if-eqz v2, :cond_3

    .line 13
    new-instance v5, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;

    invoke-direct {v5}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;-><init>()V

    .line 14
    invoke-virtual {v5, v4, v9, v1, v2}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->postMemDump(Ljava/lang/String;Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    :cond_3
    :goto_1
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v1

    add-int/2addr v1, v3

    invoke-virtual {p1, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setSuccessCounter(I)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK (fun stopMemDump) successCounter incremented : "

    .line 16
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 17
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    .line 18
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 19
    invoke-virtual {p1}, Ljava/lang/Exception;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    :cond_4
    :goto_2
    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 10

    .line 1
    :try_start_0
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "FSDK upload started"

    .line 2
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v0

    const-string v1, "requestString"

    invoke-virtual {v0, v1}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "fd data not found"

    if-eqz v0, :cond_6

    .line 4
    :try_start_1
    new-instance v2, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-direct {v2, v3}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 5
    invoke-virtual {v2, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v2

    if-eqz v2, :cond_5

    .line 6
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkerSessionId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    .line 7
    new-instance v1, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;

    invoke-direct {v1}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;-><init>()V

    .line 8
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getAccessKey()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_0

    .line 9
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    const-string v1, "accessKeyFD system properties not set properly"

    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onFailed(Ljava/lang/String;)V

    .line 10
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "failure()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    .line 11
    :cond_0
    invoke-direct {p0, v0}, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->refactorUploadData(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1

    .line 12
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getMKey()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_1

    .line 13
    sget-object v6, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes;->Companion:Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes$Companion;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getMKey()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v6, v5, v7}, Lcom/gameskraft/fraudsdk/helpers/EncryptMessageAes$Companion;->encrypt(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 14
    new-instance v6, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v7, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v6, v7, v8}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v7, "baseurl"

    invoke-virtual {v6, v7}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 15
    new-instance v7, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v8, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v9

    invoke-direct {v7, v8, v9}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v8, "datapath"

    invoke-virtual {v7, v8}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 16
    invoke-static {v6, v7}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getServerApiVerssion()I

    .line 18
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, "/v"

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getServerApiVerssion()I

    move-result v6

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 19
    new-instance v7, Lcom/gameskraft/fraudsdk/workmanager/workers/REUQEST_DATA_STRING_V2;

    .line 20
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getReleaseVersion()Ljava/lang/String;

    move-result-object v8

    .line 21
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSdkVersion()Ljava/lang/String;

    move-result-object v9

    .line 22
    invoke-direct {v7, v5, v8, v9}, Lcom/gameskraft/fraudsdk/workmanager/workers/REUQEST_DATA_STRING_V2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    new-instance v5, Lcom/google/gson/GsonBuilder;

    invoke-direct {v5}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v5}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v5

    invoke-virtual {v5}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v5

    .line 24
    invoke-virtual {v5, v7}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    const-string v7, "requestDataString_v2"

    .line 25
    invoke-static {v5, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v6, v5, v3, v4}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->post(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    goto :goto_0

    :cond_1
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "FSDK upload error: requestDataString is empty"

    .line 26
    invoke-virtual {v1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 27
    :goto_0
    new-instance v1, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v3, v4}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v3, "memDump"

    invoke-virtual {v1, v3}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "ON"

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x3

    if-eqz v1, :cond_2

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v1

    if-ge v1, v3, :cond_2

    .line 28
    invoke-direct {p0, v0}, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->stopMemDump(Ljava/lang/String;)V

    goto :goto_1

    .line 29
    :cond_2
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v1

    if-ge v1, v3, :cond_3

    .line 30
    invoke-direct {p0, v0}, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->incrementCounter(Ljava/lang/String;)V

    .line 31
    :cond_3
    :goto_1
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "success()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    .line 32
    :cond_4
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    .line 33
    :cond_5
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    .line 34
    :cond_6
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception v0

    .line 35
    new-instance v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;->context:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onFailed(Ljava/lang/String;)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK upload error"

    .line 36
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK upload "

    .line 37
    invoke-static {v2, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 38
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "{\n            FraudDetec\u2026esult.failure()\n        }"

    .line 39
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
