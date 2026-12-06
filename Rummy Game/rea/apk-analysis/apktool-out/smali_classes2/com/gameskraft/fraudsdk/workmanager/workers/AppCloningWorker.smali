.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/AppCloningWorker;
.super Landroidx/work/Worker;
.source "AppCloningWorker.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/AppCloningWorker;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 8

    const-string v0, "dataBuilder.build()"

    const/4 v1, 0x1

    const/4 v2, 0x0

    .line 1
    :try_start_0
    new-instance v3, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;

    invoke-direct {v3, v2}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;-><init>(Z)V

    .line 2
    iget-object v4, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/AppCloningWorker;->context:Landroid/content/Context;

    invoke-virtual {v3, v4}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->detect(Landroid/content/Context;)Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;

    move-result-object v3

    .line 3
    sget-object v4, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    .line 4
    new-instance v5, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    const/4 v6, 0x0

    invoke-direct {v5, v4, v6}, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;-><init>(Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/util/List;)V

    if-eqz v3, :cond_2

    .line 5
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->isDetected()Ljava/lang/Boolean;

    move-result-object v5

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 6
    sget-object v4, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->YES:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->isDetected()Ljava/lang/Boolean;

    move-result-object v5

    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v5, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    .line 8
    sget-object v4, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->NO:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    .line 9
    :cond_1
    :goto_0
    new-instance v5, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    .line 10
    invoke-virtual {v3}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->getReasons()Ljava/util/List;

    move-result-object v3

    .line 11
    invoke-direct {v5, v4, v3}, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;-><init>(Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/util/List;)V

    .line 12
    :cond_2
    new-instance v3, Lcom/google/gson/GsonBuilder;

    invoke-direct {v3}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v3}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v3

    new-array v4, v1, [Lkotlin/k;

    const-string v6, "appCloningDetails"

    .line 13
    invoke-virtual {v3, v5}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v6, v3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v3

    aput-object v3, v4, v2

    .line 14
    new-instance v3, Landroidx/work/d$a;

    invoke-direct {v3}, Landroidx/work/d$a;-><init>()V

    const/4 v5, 0x0

    :goto_1
    if-ge v5, v1, :cond_3

    .line 15
    aget-object v6, v4, v5

    add-int/lit8 v5, v5, 0x1

    .line 16
    invoke-virtual {v6}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v3, v7, v6}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_1

    .line 17
    :cond_3
    invoke-virtual {v3}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v3

    invoke-static {v3, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-static {v3}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v3

    const-string v4, "success(output)"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v3

    :catchall_0
    move-exception v3

    new-array v4, v1, [Lkotlin/k;

    .line 19
    invoke-virtual {v3}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v5, "appCloningDetailsError"

    invoke-static {v5, v3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v3

    aput-object v3, v4, v2

    .line 20
    new-instance v3, Landroidx/work/d$a;

    invoke-direct {v3}, Landroidx/work/d$a;-><init>()V

    :goto_2
    if-ge v2, v1, :cond_4

    .line 21
    aget-object v5, v4, v2

    add-int/lit8 v2, v2, 0x1

    .line 22
    invoke-virtual {v5}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v3, v6, v5}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_2

    .line 23
    :cond_4
    invoke-virtual {v3}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v1

    invoke-static {v1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    invoke-static {v1}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v0

    const-string v1, "{\n            Result.suc\u2026le.toString()))\n        }"

    .line 25
    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
