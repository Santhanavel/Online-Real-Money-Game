.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/ApkSignatureWorker;
.super Landroidx/work/Worker;
.source "ApkSignatureWorker.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/ApkSignatureWorker;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 9

    const-string v0, "apkSignatureError"

    const-string v1, "dataBuilder.build()"

    const/4 v2, 0x0

    const/4 v3, 0x1

    .line 1
    :try_start_0
    new-instance v4, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v5, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/ApkSignatureWorker;->context:Landroid/content/Context;

    invoke-direct {v4, v5}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v4

    .line 3
    new-instance v5, Lcom/gameskraft/fraudsdk/features/ApkSignatures;

    iget-object v6, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/ApkSignatureWorker;->context:Landroid/content/Context;

    invoke-direct {v5, v6}, Lcom/gameskraft/fraudsdk/features/ApkSignatures;-><init>(Landroid/content/Context;)V

    .line 4
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v6

    if-lez v6, :cond_0

    .line 5
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getApkSignature()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v6

    invoke-virtual {v6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getWorkerStatus()Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    move-result-object v6

    sget-object v7, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    if-ne v6, v7, :cond_0

    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getApkSignatureWithoutHM()Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_0

    .line 6
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled()Z

    move-result v6

    if-nez v6, :cond_0

    .line 7
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getApkSignatureWithoutHM()Ljava/lang/String;

    move-result-object v5

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/features/ApkSignatures;->getAppSignature()Ljava/lang/String;

    move-result-object v5

    .line 9
    :goto_0
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getHmacKey()Ljava/lang/String;

    move-result-object v4

    .line 10
    sget-object v6, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v6}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3

    if-nez v4, :cond_1

    goto :goto_2

    .line 11
    :cond_1
    sget-object v6, Lcom/gameskraft/fraudsdk/helpers/Encrypt;->Companion:Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;

    invoke-static {v5}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    sget-object v7, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    const-string v8, "UTF_8"

    invoke-static {v7, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v7

    const-string v8, "this as java.lang.String).getBytes(charset)"

    invoke-static {v7, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v7, v4}, Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;->createHmacSha256([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 12
    new-instance v6, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;

    invoke-direct {v6, v4, v5}, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    new-instance v4, Lcom/google/gson/GsonBuilder;

    invoke-direct {v4}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v4}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v4

    invoke-virtual {v4}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v4

    .line 14
    invoke-virtual {v4, v6}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    new-array v5, v3, [Lkotlin/k;

    const-string v6, "apkSignature"

    .line 15
    invoke-static {v6, v4}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v4

    aput-object v4, v5, v2

    .line 16
    new-instance v4, Landroidx/work/d$a;

    invoke-direct {v4}, Landroidx/work/d$a;-><init>()V

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v3, :cond_2

    .line 17
    aget-object v7, v5, v6

    add-int/lit8 v6, v6, 0x1

    .line 18
    invoke-virtual {v7}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v7}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v4, v8, v7}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_1

    .line 19
    :cond_2
    invoke-virtual {v4}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v4

    invoke-static {v4, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    invoke-static {v4}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v4

    const-string v5, "success(output)"

    invoke-static {v4, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v4

    :cond_3
    :goto_2
    new-array v4, v3, [Lkotlin/k;

    const-string v5, "hmac key generation failed"

    .line 21
    invoke-static {v0, v5}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v5

    aput-object v5, v4, v2

    .line 22
    new-instance v5, Landroidx/work/d$a;

    invoke-direct {v5}, Landroidx/work/d$a;-><init>()V

    const/4 v6, 0x0

    :goto_3
    if-ge v6, v3, :cond_4

    .line 23
    aget-object v7, v4, v6

    add-int/lit8 v6, v6, 0x1

    .line 24
    invoke-virtual {v7}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v7}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v5, v8, v7}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_3

    .line 25
    :cond_4
    invoke-virtual {v5}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v4

    invoke-static {v4, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-static {v4}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v4

    const-string v5, "success(workDataOf(WorkM\u2026C_KEY_GENERATION_FAILED))"

    invoke-static {v4, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v4

    :catchall_0
    move-exception v4

    new-array v5, v3, [Lkotlin/k;

    .line 27
    invoke-virtual {v4}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v0

    aput-object v0, v5, v2

    .line 28
    new-instance v0, Landroidx/work/d$a;

    invoke-direct {v0}, Landroidx/work/d$a;-><init>()V

    :goto_4
    if-ge v2, v3, :cond_5

    .line 29
    aget-object v4, v5, v2

    add-int/lit8 v2, v2, 0x1

    .line 30
    invoke-virtual {v4}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v4}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v0, v6, v4}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_4

    .line 31
    :cond_5
    invoke-virtual {v0}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v0

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    invoke-static {v0}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "{\n            Result.suc\u2026le.toString()))\n        }"

    .line 33
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
