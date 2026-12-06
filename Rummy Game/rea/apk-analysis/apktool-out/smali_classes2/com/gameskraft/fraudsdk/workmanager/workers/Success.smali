.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/Success;
.super Landroidx/work/Worker;
.source "Success.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Success;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 5

    .line 1
    :try_start_0
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Success;->context:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 3
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled()Z

    move-result v2

    const/4 v3, 0x1

    if-eq v2, v3, :cond_0

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getAllPackagesHash()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    .line 4
    :cond_0
    sget-object v2, Lcom/gameskraft/fraudsdk/helpers/LastInstalledAppHash;->Companion:Lcom/gameskraft/fraudsdk/helpers/LastInstalledAppHash$Companion;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Success;->context:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/helpers/LastInstalledAppHash$Companion;->getCurrentHash(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAllPackagesHash(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    :cond_1
    if-eqz v1, :cond_3

    .line 6
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertFDdataToJSONstring(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    .line 7
    invoke-virtual {v0, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 8
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSdkHashString()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v4

    invoke-virtual {v4, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 9
    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getApkSignature()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v4

    invoke-virtual {v4, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setHmacKey(Ljava/lang/String;)V

    .line 11
    sget-object v4, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v4}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkerSessionId(Ljava/lang/String;)V

    .line 12
    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAllDataHash(Ljava/lang/String;)V

    .line 13
    invoke-virtual {v2, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAppSessionId(Ljava/lang/String;)V

    .line 14
    sget-object v3, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->Companion:Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;

    invoke-virtual {v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object v4, Lkotlin/text/d;->b:Ljava/nio/charset/Charset;

    invoke-virtual {v2, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v2

    const-string v4, "this as java.lang.String).getBytes(charset)"

    invoke-static {v2, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;->hash([B)Ljava/lang/String;

    move-result-object v3

    :cond_2
    if-eqz v3, :cond_3

    .line 15
    invoke-virtual {v1, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAllDataHash(Ljava/lang/String;)V

    .line 16
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    .line 17
    :cond_3
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onSuccess()V

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "FSDK Success done"

    .line 18
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 19
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "success()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    .line 20
    new-instance v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/Success;->context:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onFailed(Ljava/lang/String;)V

    .line 21
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "{\n            FraudDetec\u2026esult.failure()\n        }"

    .line 22
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
