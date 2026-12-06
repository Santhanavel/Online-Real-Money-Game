.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/RootDetectionWorker;
.super Landroidx/work/Worker;
.source "RootDetectionWorker.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/RootDetectionWorker;->context:Landroid/content/Context;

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
    sget-object v3, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    .line 2
    new-instance v4, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v5, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/RootDetectionWorker;->context:Landroid/content/Context;

    invoke-direct {v4, v5}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 3
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v4

    .line 4
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v5

    if-lez v5, :cond_0

    .line 5
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v5

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getWorkerStatus()Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    move-result-object v5

    sget-object v6, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->SUCCEEDED:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    if-ne v5, v6, :cond_0

    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v5

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getResult()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_0

    .line 6
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled()Z

    move-result v5

    if-nez v5, :cond_0

    .line 7
    invoke-virtual {v4}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object v3

    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->getResult()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast v3, Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    goto :goto_0

    .line 8
    :cond_0
    new-instance v4, Lcom/gameskraft/fraudsdk/features/RootDetection;

    invoke-direct {v4}, Lcom/gameskraft/fraudsdk/features/RootDetection;-><init>()V

    .line 9
    iget-object v5, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/RootDetectionWorker;->context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/gameskraft/fraudsdk/features/RootDetection;->isProbablyRootedMobile(Landroid/content/Context;)Z

    move-result v4

    if-ne v4, v2, :cond_1

    .line 10
    sget-object v3, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->YES:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    goto :goto_0

    :cond_1
    if-nez v4, :cond_2

    .line 11
    sget-object v3, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->NO:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    :cond_2
    :goto_0
    new-array v4, v2, [Lkotlin/k;

    const-string v5, "isRooted"

    .line 12
    invoke-virtual {v3}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v3

    aput-object v3, v4, v1

    .line 13
    new-instance v3, Landroidx/work/d$a;

    invoke-direct {v3}, Landroidx/work/d$a;-><init>()V

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v2, :cond_3

    .line 14
    aget-object v6, v4, v5

    add-int/lit8 v5, v5, 0x1

    .line 15
    invoke-virtual {v6}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v3, v7, v6}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_1

    .line 16
    :cond_3
    invoke-virtual {v3}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v3

    invoke-static {v3, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    invoke-static {v3}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v3

    const-string v4, "success(output)"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v3

    :catchall_0
    move-exception v3

    new-array v4, v2, [Lkotlin/k;

    .line 18
    invoke-virtual {v3}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v5, "isRootedError"

    invoke-static {v5, v3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v3

    aput-object v3, v4, v1

    .line 19
    new-instance v3, Landroidx/work/d$a;

    invoke-direct {v3}, Landroidx/work/d$a;-><init>()V

    :goto_2
    if-ge v1, v2, :cond_4

    .line 20
    aget-object v5, v4, v1

    add-int/lit8 v1, v1, 0x1

    .line 21
    invoke-virtual {v5}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v3, v6, v5}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_2

    .line 22
    :cond_4
    invoke-virtual {v3}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v1

    invoke-static {v1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-static {v1}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "{\n            Result.suc\u2026le.toString()))\n        }"

    .line 24
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
