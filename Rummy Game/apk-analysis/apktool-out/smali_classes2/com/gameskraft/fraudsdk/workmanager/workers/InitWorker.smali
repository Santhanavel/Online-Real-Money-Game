.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;
.super Landroidx/work/Worker;
.source "InitWorker.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 12

    .line 1
    :try_start_0
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v1

    .line 3
    sget-object v2, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->RUNNING:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkManagerStatus(Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;)V

    .line 4
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v2

    iget-object v2, v2, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    .line 5
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0x1b

    if-le v3, v5, :cond_0

    .line 6
    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    iget-object v5, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/pm/PackageInfo;->getLongVersionCode()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    goto :goto_0

    .line 7
    :cond_0
    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    iget-object v5, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v3

    iget v3, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :goto_0
    if-eqz v2, :cond_1

    goto :goto_1

    .line 8
    :cond_1
    sget-object v2, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v2}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v2

    .line 9
    :goto_1
    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setReleaseName(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v3}, Ljava/lang/Number;->toString()Ljava/lang/String;

    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setReleaseVersion(Ljava/lang/String;)V

    .line 12
    sget-object v2, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->Companion:Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;->randomID()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkerSessionId(Ljava/lang/String;)V

    .line 13
    new-instance v2, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v3, "baseurl"

    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 14
    new-instance v2, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v3, "hMacPath"

    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    .line 15
    new-instance v2, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v3, "accessKey"

    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    .line 16
    new-instance v2, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v3, "brand"

    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v3, "failure()"

    if-nez v8, :cond_2

    :try_start_1
    const-string v1, "baseurlFD system properties not set properly"

    .line 17
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->setWorkManagerError(Ljava/lang/String;)V

    .line 18
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_2
    if-nez v9, :cond_3

    const-string v1, "hMacPathFD system properties not set properly"

    .line 19
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->setWorkManagerError(Ljava/lang/String;)V

    .line 20
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_3
    if-nez v2, :cond_4

    const-string v1, "brandFD system properties not set properly"

    .line 21
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->setWorkManagerError(Ljava/lang/String;)V

    .line 22
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_4
    if-nez v10, :cond_5

    const-string v1, "accessKeyFD system properties not set properly"

    .line 23
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->setWorkManagerError(Ljava/lang/String;)V

    .line 24
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    .line 25
    :cond_5
    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setBrand(Ljava/lang/String;)V

    .line 26
    invoke-virtual {v1, v10}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAccessKey(Ljava/lang/String;)V

    .line 27
    new-instance v4, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;

    invoke-direct {v4}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;-><init>()V

    .line 28
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getReleaseVersion()Ljava/lang/String;

    move-result-object v5

    .line 29
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkerSessionId()Ljava/lang/String;

    move-result-object v6

    .line 30
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBrand()Ljava/lang/String;

    move-result-object v7

    .line 31
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getServerApiVerssion()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    .line 32
    invoke-virtual/range {v4 .. v11}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->gethmacKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;

    move-result-object v2

    .line 33
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;->getHmacKey()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setHmacKey(Ljava/lang/String;)V

    .line 34
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;->getMKey()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setMKey(Ljava/lang/String;)V

    .line 35
    sget-object v2, Lcom/gameskraft/fraudsdk/helpers/LastInstalledAppHash;->Companion:Lcom/gameskraft/fraudsdk/helpers/LastInstalledAppHash$Companion;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-virtual {v2, v3, v1}, Lcom/gameskraft/fraudsdk/helpers/LastInstalledAppHash$Companion;->isDifferent(Landroid/content/Context;Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Z

    move-result v2

    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAnyNewAppInstalled(Z)V

    .line 36
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    .line 37
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "success()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    .line 38
    new-instance v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;->context:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onFailed(Ljava/lang/String;)V

    .line 39
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "{\n            FraudDetec\u2026esult.failure()\n        }"

    .line 40
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
