.class public final Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;
.super Ljava/lang/Object;
.source "WorkHandler.kt"


# instance fields
.field private context:Landroid/content/Context;

.field private final delayForExecution:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final taskExecuter()V
    .locals 21

    move-object/from16 v0, p0

    .line 1
    const-class v1, Landroidx/work/OverwritingInputMerger;

    new-instance v2, Landroidx/work/b$a;

    invoke-direct {v2}, Landroidx/work/b$a;-><init>()V

    .line 2
    invoke-virtual {v2}, Landroidx/work/b$a;->a()Landroidx/work/b;

    move-result-object v2

    const-string v3, "Builder()\n//            \u2026TED)\n            .build()"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v3, Landroidx/work/n$a;

    const-class v4, Lcom/gameskraft/fraudsdk/workmanager/workers/InitWorker;

    invoke-direct {v3, v4}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 4
    iget-wide v4, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v3, v4, v5, v6}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v3

    check-cast v3, Landroidx/work/n$a;

    .line 5
    invoke-virtual {v3, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v3

    check-cast v3, Landroidx/work/n$a;

    const-string v4, "WORKER STARTED"

    .line 6
    invoke-virtual {v3, v4}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v3

    check-cast v3, Landroidx/work/n$a;

    .line 7
    invoke-virtual {v3}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v3

    const-string v4, "OneTimeWorkRequestBuilde\u2026\n                .build()"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Landroidx/work/n;

    .line 8
    new-instance v5, Landroidx/work/n$a;

    const-class v6, Lcom/gameskraft/fraudsdk/workmanager/workers/DebugCheckWorker;

    invoke-direct {v5, v6}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 9
    iget-wide v6, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v8, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v5, v6, v7, v8}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v5

    check-cast v5, Landroidx/work/n$a;

    .line 10
    invoke-virtual {v5, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v5

    check-cast v5, Landroidx/work/n$a;

    const-string v6, "DebugCheck"

    .line 11
    invoke-virtual {v5, v6}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v5

    check-cast v5, Landroidx/work/n$a;

    .line 12
    invoke-virtual {v5}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Landroidx/work/n;

    .line 13
    new-instance v5, Landroidx/work/n$a;

    const-class v6, Lcom/gameskraft/fraudsdk/workmanager/workers/NetworkDetailWorker;

    invoke-direct {v5, v6}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 14
    iget-wide v6, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v8, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v5, v6, v7, v8}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v5

    check-cast v5, Landroidx/work/n$a;

    .line 15
    invoke-virtual {v5, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v5

    check-cast v5, Landroidx/work/n$a;

    const-string v6, "NetworkDetail"

    .line 16
    invoke-virtual {v5, v6}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v5

    check-cast v5, Landroidx/work/n$a;

    .line 17
    invoke-virtual {v5}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Landroidx/work/n;

    .line 18
    new-instance v6, Landroidx/work/n$a;

    const-class v7, Lcom/gameskraft/fraudsdk/workmanager/workers/EmulatorDetectionWorker;

    invoke-direct {v6, v7}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 19
    iget-wide v7, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v9, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v6, v7, v8, v9}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v6

    check-cast v6, Landroidx/work/n$a;

    .line 20
    invoke-virtual {v6, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v6

    check-cast v6, Landroidx/work/n$a;

    const-string v7, "EmulatorDetection"

    .line 21
    invoke-virtual {v6, v7}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v6

    check-cast v6, Landroidx/work/n$a;

    .line 22
    invoke-virtual {v6}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v6

    invoke-static {v6, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Landroidx/work/n;

    .line 23
    new-instance v7, Landroidx/work/n$a;

    const-class v8, Lcom/gameskraft/fraudsdk/workmanager/workers/FetchInstallerWorker;

    invoke-direct {v7, v8}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 24
    iget-wide v8, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v10, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v7, v8, v9, v10}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v7

    check-cast v7, Landroidx/work/n$a;

    .line 25
    invoke-virtual {v7, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v7

    check-cast v7, Landroidx/work/n$a;

    const-string v8, "FetchInstaller"

    .line 26
    invoke-virtual {v7, v8}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v7

    check-cast v7, Landroidx/work/n$a;

    .line 27
    invoke-virtual {v7}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v7

    const-string v8, "OneTimeWorkRequestBuilde\u2026er\")\n            .build()"

    invoke-static {v7, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Landroidx/work/n;

    .line 28
    new-instance v7, Landroidx/work/n$a;

    const-class v8, Lcom/gameskraft/fraudsdk/workmanager/workers/RootDetectionWorker;

    invoke-direct {v7, v8}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 29
    iget-wide v8, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v10, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v7, v8, v9, v10}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v7

    check-cast v7, Landroidx/work/n$a;

    .line 30
    invoke-virtual {v7, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v7

    check-cast v7, Landroidx/work/n$a;

    const-string v8, "RootedWorkerTag"

    .line 31
    invoke-virtual {v7, v8}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v7

    check-cast v7, Landroidx/work/n$a;

    .line 32
    invoke-virtual {v7}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v7

    const-string v8, "OneTimeWorkRequestBuilde\u2026ag\")\n            .build()"

    invoke-static {v7, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Landroidx/work/n;

    .line 33
    new-instance v9, Landroidx/work/n$a;

    const-class v10, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceDetailWorker;

    invoke-direct {v9, v10}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 34
    iget-wide v10, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v12, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v9, v10, v11, v12}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v9

    check-cast v9, Landroidx/work/n$a;

    .line 35
    invoke-virtual {v9, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v9

    check-cast v9, Landroidx/work/n$a;

    const-string v10, "DeviceDetailWorkerTag"

    .line 36
    invoke-virtual {v9, v10}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v9

    check-cast v9, Landroidx/work/n$a;

    .line 37
    invoke-virtual {v9}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v9

    invoke-static {v9, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, Landroidx/work/n;

    .line 38
    new-instance v10, Landroidx/work/n$a;

    const-class v11, Lcom/gameskraft/fraudsdk/workmanager/workers/ApkSignatureWorker;

    invoke-direct {v10, v11}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 39
    iget-wide v11, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v13, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v10, v11, v12, v13}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v10

    check-cast v10, Landroidx/work/n$a;

    .line 40
    invoke-virtual {v10, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v10

    check-cast v10, Landroidx/work/n$a;

    const-string v11, "ApkSignatureWorkerTag"

    .line 41
    invoke-virtual {v10, v11}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v10

    check-cast v10, Landroidx/work/n$a;

    .line 42
    invoke-virtual {v10}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v10

    invoke-static {v10, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, Landroidx/work/n;

    .line 43
    new-instance v11, Landroidx/work/n$a;

    const-class v12, Lcom/gameskraft/fraudsdk/workmanager/workers/SdkSignatureWorker;

    invoke-direct {v11, v12}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 44
    iget-wide v12, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v14, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v11, v12, v13, v14}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v11

    check-cast v11, Landroidx/work/n$a;

    .line 45
    invoke-virtual {v11, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v11

    check-cast v11, Landroidx/work/n$a;

    const-string v12, "SdkSignatureWorkerTag"

    .line 46
    invoke-virtual {v11, v12}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v11

    check-cast v11, Landroidx/work/n$a;

    .line 47
    invoke-virtual {v11}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v11

    invoke-static {v11, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Landroidx/work/n;

    .line 48
    new-instance v12, Landroidx/work/n$a;

    const-class v13, Lcom/gameskraft/fraudsdk/workmanager/workers/AppCloningWorker;

    invoke-direct {v12, v13}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 49
    iget-wide v13, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    sget-object v15, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v12, v13, v14, v15}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v12

    check-cast v12, Landroidx/work/n$a;

    .line 50
    invoke-virtual {v12, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v12

    check-cast v12, Landroidx/work/n$a;

    const-string v13, "AppCloningWorkerTag"

    .line 51
    invoke-virtual {v12, v13}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v12

    check-cast v12, Landroidx/work/n$a;

    .line 52
    invoke-virtual {v12}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v12

    invoke-static {v12, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Landroidx/work/n;

    .line 53
    new-instance v13, Landroidx/work/n$a;

    const-class v14, Lcom/gameskraft/fraudsdk/workmanager/workers/LocationHandlerWorker;

    invoke-direct {v13, v14}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 54
    iget-wide v14, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    move-object/from16 v16, v12

    sget-object v12, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v13, v14, v15, v12}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v12

    check-cast v12, Landroidx/work/n$a;

    .line 55
    invoke-virtual {v12, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v12

    check-cast v12, Landroidx/work/n$a;

    const-string v13, "LocationHandlerWorkerTag"

    .line 56
    invoke-virtual {v12, v13}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v12

    check-cast v12, Landroidx/work/n$a;

    .line 57
    invoke-virtual {v12}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v12

    invoke-static {v12, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Landroidx/work/n;

    .line 58
    new-instance v13, Landroidx/work/n$a;

    const-class v14, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;

    invoke-direct {v13, v14}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 59
    iget-wide v14, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->delayForExecution:J

    move-object/from16 v17, v11

    sget-object v11, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v13, v14, v15, v11}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object v11

    check-cast v11, Landroidx/work/n$a;

    .line 60
    invoke-virtual {v11, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v11

    check-cast v11, Landroidx/work/n$a;

    const-string v13, "DeviceFingerprintWorkerTag"

    .line 61
    invoke-virtual {v11, v13}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v11

    check-cast v11, Landroidx/work/n$a;

    .line 62
    invoke-virtual {v11}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v11

    invoke-static {v11, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v11, Landroidx/work/n;

    .line 63
    new-instance v8, Landroidx/work/n$a;

    const-class v13, Lcom/gameskraft/fraudsdk/workmanager/workers/Catch;

    invoke-direct {v8, v13}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 64
    invoke-virtual {v8, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v8

    const-string v13, "OneTimeWorkRequestBuilde\u2026tConstraints(constraints)"

    invoke-static {v8, v13}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Landroidx/work/n$a;

    .line 65
    invoke-virtual {v8, v1}, Landroidx/work/n$a;->j(Ljava/lang/Class;)Landroidx/work/n$a;

    const-string v14, "setInputMerger(inputMerger.java)"

    invoke-static {v8, v14}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "catchFD"

    .line 66
    invoke-virtual {v8, v15}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v8

    check-cast v8, Landroidx/work/n$a;

    .line 67
    invoke-virtual {v8}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v8

    .line 68
    invoke-static {v8, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Landroidx/work/n;

    .line 69
    new-instance v15, Landroidx/work/n$a;

    move-object/from16 v18, v8

    const-class v8, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;

    invoke-direct {v15, v8}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 70
    invoke-virtual {v15, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v8

    invoke-static {v8, v13}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Landroidx/work/n$a;

    .line 71
    invoke-virtual {v8, v1}, Landroidx/work/n$a;->j(Ljava/lang/Class;)Landroidx/work/n$a;

    invoke-static {v8, v14}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "StoreLoaderWorkerTag"

    .line 72
    invoke-virtual {v8, v15}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v8

    check-cast v8, Landroidx/work/n$a;

    .line 73
    invoke-virtual {v8}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v8

    .line 74
    invoke-static {v8, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Landroidx/work/n;

    .line 75
    new-instance v8, Landroidx/work/n$a;

    const-class v15, Lcom/gameskraft/fraudsdk/workmanager/workers/Upload;

    invoke-direct {v8, v15}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 76
    invoke-virtual {v8, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v8

    invoke-static {v8, v13}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Landroidx/work/n$a;

    .line 77
    invoke-virtual {v8, v1}, Landroidx/work/n$a;->j(Ljava/lang/Class;)Landroidx/work/n$a;

    invoke-static {v8, v14}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v15, "uploadFD"

    .line 78
    invoke-virtual {v8, v15}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v8

    check-cast v8, Landroidx/work/n$a;

    .line 79
    invoke-virtual {v8}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v8

    .line 80
    invoke-static {v8, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Landroidx/work/n;

    move-object/from16 v19, v8

    .line 81
    new-instance v8, Landroidx/work/n$a;

    move-object/from16 v20, v11

    const-class v11, Lcom/gameskraft/fraudsdk/workmanager/workers/Success;

    invoke-direct {v8, v11}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    .line 82
    invoke-virtual {v8, v2}, Landroidx/work/u$a;->e(Landroidx/work/b;)Landroidx/work/u$a;

    move-result-object v2

    invoke-static {v2, v13}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroidx/work/n$a;

    .line 83
    invoke-virtual {v2, v1}, Landroidx/work/n$a;->j(Ljava/lang/Class;)Landroidx/work/n$a;

    invoke-static {v2, v14}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    invoke-virtual {v2, v15}, Landroidx/work/u$a;->a(Ljava/lang/String;)Landroidx/work/u$a;

    move-result-object v1

    check-cast v1, Landroidx/work/n$a;

    .line 85
    invoke-virtual {v1}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v1

    .line 86
    invoke-static {v1, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroidx/work/n;

    .line 87
    iget-object v2, v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->context:Landroid/content/Context;

    invoke-static {v2}, Landroidx/work/t;->j(Landroid/content/Context;)Landroidx/work/t;

    move-result-object v2

    const-string v4, "getInstance(context)"

    invoke-static {v2, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    invoke-virtual {v2, v3}, Landroidx/work/t;->a(Landroidx/work/n;)Landroidx/work/s;

    move-result-object v2

    const/16 v3, 0x9

    new-array v3, v3, [Landroidx/work/n;

    const/4 v4, 0x0

    aput-object v5, v3, v4

    const/4 v4, 0x1

    aput-object v6, v3, v4

    const/4 v4, 0x2

    aput-object v7, v3, v4

    const/4 v4, 0x3

    aput-object v9, v3, v4

    const/4 v4, 0x4

    aput-object v10, v3, v4

    const/4 v4, 0x5

    aput-object v12, v3, v4

    const/4 v4, 0x6

    aput-object v20, v3, v4

    const/4 v4, 0x7

    aput-object v17, v3, v4

    const/16 v4, 0x8

    aput-object v16, v3, v4

    .line 89
    invoke-static {v3}, Lkotlin/collections/m;->k([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroidx/work/s;->c(Ljava/util/List;)Landroidx/work/s;

    move-result-object v2

    move-object/from16 v8, v18

    .line 90
    invoke-virtual {v2, v8}, Landroidx/work/s;->b(Landroidx/work/n;)Landroidx/work/s;

    move-result-object v2

    move-object/from16 v8, v19

    .line 91
    invoke-virtual {v2, v8}, Landroidx/work/s;->b(Landroidx/work/n;)Landroidx/work/s;

    move-result-object v2

    .line 92
    invoke-virtual {v2, v1}, Landroidx/work/s;->b(Landroidx/work/n;)Landroidx/work/s;

    move-result-object v1

    .line 93
    invoke-virtual {v1}, Landroidx/work/s;->a()Landroidx/work/o;

    return-void
.end method
