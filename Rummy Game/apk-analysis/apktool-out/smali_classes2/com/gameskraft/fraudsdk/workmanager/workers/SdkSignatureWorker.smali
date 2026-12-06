.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/SdkSignatureWorker;
.super Landroidx/work/Worker;
.source "SdkSignatureWorker.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/SdkSignatureWorker;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 8

    const-string v0, "dataBuilder.build()"

    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 1
    :try_start_0
    new-instance v3, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v4, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/SdkSignatureWorker;->context:Landroid/content/Context;

    invoke-direct {v3, v4}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v3

    .line 3
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v4

    if-lez v4, :cond_0

    .line 4
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSdkHashString()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v4

    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getWorkerStatus()Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    move-result-object v4

    sget-object v5, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    if-ne v4, v5, :cond_0

    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSdkHashStringWithoutHM()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_0

    .line 5
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled()Z

    move-result v4

    if-nez v4, :cond_0

    .line 6
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSdkHashStringWithoutHM()Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    .line 7
    :cond_0
    new-instance v4, Lcom/gameskraft/fraudsdk/features/SdkSignatureValidation;

    iget-object v5, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/SdkSignatureWorker;->context:Landroid/content/Context;

    invoke-direct {v4, v5}, Lcom/gameskraft/fraudsdk/features/SdkSignatureValidation;-><init>(Landroid/content/Context;)V

    .line 8
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/features/SdkSignatureValidation;->getSdkSignature()Ljava/lang/String;

    move-result-object v4

    .line 9
    :goto_0
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getHmacKey()Ljava/lang/String;

    move-result-object v3

    .line 10
    sget-object v5, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v5}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    if-nez v3, :cond_1

    goto :goto_2

    .line 11
    :cond_1
    sget-object v5, Lcom/gameskraft/fraudsdk/helpers/Encrypt;->Companion:Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    const-string v7, "UTF_8"

    invoke-static {v6, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v6

    const-string v7, "this as java.lang.String).getBytes(charset)"

    invoke-static {v6, v7}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5, v6, v3}, Lcom/gameskraft/fraudsdk/helpers/Encrypt$Companion;->createHmacSha256([BLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 12
    new-instance v5, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;

    invoke-direct {v5, v3, v4}, Lcom/gameskraft/fraudsdk/HMAC_DATA_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    new-instance v3, Lcom/google/gson/GsonBuilder;

    invoke-direct {v3}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v3}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v3

    .line 14
    invoke-virtual {v3, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    new-array v4, v2, [Lkotlin/k;

    const-string v5, "sdkHashString"

    .line 15
    invoke-static {v5, v3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v3

    aput-object v3, v4, v1

    .line 16
    new-instance v3, Landroidx/work/d$a;

    invoke-direct {v3}, Landroidx/work/d$a;-><init>()V

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v2, :cond_2

    .line 17
    aget-object v6, v4, v5

    add-int/lit8 v5, v5, 0x1

    .line 18
    invoke-virtual {v6}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v3, v7, v6}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_1

    .line 19
    :cond_2
    invoke-virtual {v3}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v3

    invoke-static {v3, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    invoke-static {v3}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v3

    const-string v4, "success(output)"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v3

    :cond_3
    :goto_2
    new-array v3, v2, [Lkotlin/k;

    const-string v4, "apkSignatureError"

    const-string v5, "hmac key generation failed"

    .line 21
    invoke-static {v4, v5}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v4

    aput-object v4, v3, v1

    .line 22
    new-instance v4, Landroidx/work/d$a;

    invoke-direct {v4}, Landroidx/work/d$a;-><init>()V

    const/4 v5, 0x0

    :goto_3
    if-ge v5, v2, :cond_4

    .line 23
    aget-object v6, v3, v5

    add-int/lit8 v5, v5, 0x1

    .line 24
    invoke-virtual {v6}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v4, v7, v6}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_3

    .line 25
    :cond_4
    invoke-virtual {v4}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v3

    invoke-static {v3, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-static {v3}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v3

    const-string v4, "success(workDataOf(WorkM\u2026C_KEY_GENERATION_FAILED))"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v3

    :catchall_0
    move-exception v3

    new-array v4, v2, [Lkotlin/k;

    .line 27
    invoke-virtual {v3}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v5, "sdkHashStringError"

    invoke-static {v5, v3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v3

    aput-object v3, v4, v1

    .line 28
    new-instance v3, Landroidx/work/d$a;

    invoke-direct {v3}, Landroidx/work/d$a;-><init>()V

    :goto_4
    if-ge v1, v2, :cond_5

    .line 29
    aget-object v5, v4, v1

    add-int/lit8 v1, v1, 0x1

    .line 30
    invoke-virtual {v5}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v3, v6, v5}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_4

    .line 31
    :cond_5
    invoke-virtual {v3}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v1

    invoke-static {v1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    invoke-static {v1}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "{\n            Result.suc\u2026le.toString()))\n        }"

    .line 33
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
