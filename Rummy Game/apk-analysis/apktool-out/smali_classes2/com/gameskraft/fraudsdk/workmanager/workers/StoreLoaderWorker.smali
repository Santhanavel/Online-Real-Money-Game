.class public final Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;
.super Landroidx/work/Worker;
.source "StoreLoaderWorker.kt"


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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 22

    move-object/from16 v1, p0

    const-string v2, "success(workDataOf(\"requ\u2026tring\" to requestString))"

    const-string v3, "dataBuilder.build()"

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/work/ListenableWorker;->getInputData()Landroidx/work/d;

    move-result-object v0

    const-string v4, "requestString"

    invoke-virtual {v0, v4}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 2
    :try_start_0
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v8, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    invoke-direct {v0, v8}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v9, "FSDK CPP invocked"

    .line 3
    invoke-virtual {v8, v9}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    if-eqz v5, :cond_4

    .line 4
    invoke-virtual {v0, v5}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 5
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getReleaseVersion()Ljava/lang/String;

    move-result-object v15

    .line 6
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkerSessionId()Ljava/lang/String;

    move-result-object v14

    .line 7
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBrand()Ljava/lang/String;

    move-result-object v13

    .line 8
    new-instance v8, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v9, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v8, v9, v10}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v9, "baseurl"

    invoke-virtual {v8, v9}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    .line 9
    new-instance v8, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v9, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v8, v9, v10}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v9, "apkSigPath"

    invoke-virtual {v8, v9}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    .line 10
    new-instance v8, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v9, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v8, v9, v10}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v9, "sdkSigPath"

    invoke-virtual {v8, v9}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 11
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getHmacKey()Ljava/lang/String;

    move-result-object v10

    .line 12
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getAccessKey()Ljava/lang/String;

    move-result-object v9

    if-eqz v15, :cond_2

    if-eqz v14, :cond_2

    if-eqz v13, :cond_2

    if-eqz v12, :cond_2

    if-eqz v10, :cond_2

    if-eqz v9, :cond_2

    .line 13
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v16

    if-lez v16, :cond_0

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled()Z

    move-result v16

    if-nez v16, :cond_0

    sget-object v8, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "FSDK CPP Bypassed counter: "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v10

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " isAnyNewAppInstalled : "

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled()Z

    move-result v0

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    goto/16 :goto_1

    .line 15
    :cond_0
    new-instance v0, Lcom/gameskraft/fraudsdk/StoreLoader/Store;

    iget-object v6, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    invoke-direct {v0, v6}, Lcom/gameskraft/fraudsdk/StoreLoader/Store;-><init>(Landroid/content/Context;)V

    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v7, "FSDK Store Loader invocked"

    .line 16
    invoke-virtual {v6, v7}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    if-eqz v8, :cond_1

    .line 17
    invoke-static {v12, v8}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v8, "FSDK CPP SDK VALIDATION invocked"

    .line 18
    invoke-virtual {v7, v8}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    move-object v8, v0

    move-object v7, v9

    move-object v9, v15

    move-object/from16 v17, v10

    move-object v10, v14

    move-object/from16 v18, v2

    move-object v2, v11

    move-object v11, v13

    move-object/from16 v19, v3

    move-object v3, v12

    move-object v12, v6

    move-object v6, v13

    move-object/from16 v13, v17

    move-object/from16 v20, v14

    move-object v14, v7

    .line 19
    :try_start_1
    invoke-virtual/range {v8 .. v14}, Lcom/gameskraft/fraudsdk/StoreLoader/Store;->startSDKvalidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    move-object/from16 v18, v2

    move-object/from16 v19, v3

    move-object v7, v9

    move-object/from16 v17, v10

    move-object v2, v11

    move-object v3, v12

    move-object v6, v13

    move-object/from16 v20, v14

    :goto_0
    if-eqz v2, :cond_5

    .line 20
    invoke-static {v3, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "FSDK CPP APK VALIDATION invocked"

    .line 21
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    move-object v8, v0

    move-object v9, v15

    move-object/from16 v10, v20

    move-object v11, v6

    move-object/from16 v13, v17

    move-object v14, v7

    .line 22
    invoke-virtual/range {v8 .. v14}, Lcom/gameskraft/fraudsdk/StoreLoader/Store;->startAPKvalidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    goto :goto_2

    :cond_2
    move-object/from16 v18, v2

    move-object/from16 v19, v3

    move-object v7, v9

    move-object/from16 v17, v10

    move-object v3, v12

    move-object v6, v13

    move-object/from16 v20, v14

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 23
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "FSDK CPP CONFIG ERROR: "

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v8, 0x20

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-object/from16 v9, v20

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-object/from16 v3, v17

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 24
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v2, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    invoke-direct {v0, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    const-string v2, "FD system properties not set properly"

    invoke-virtual {v0, v2}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onCPFailed(Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    move-object/from16 v18, v2

    move-object/from16 v19, v3

    .line 25
    new-instance v0, Ljava/lang/Exception;

    const-string v2, "fd data not found"

    invoke-direct {v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    :goto_1
    move-object/from16 v18, v2

    move-object/from16 v19, v3

    :cond_5
    :goto_2
    const/4 v2, 0x1

    new-array v0, v2, [Lkotlin/k;

    .line 26
    invoke-static {v4, v5}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v0, v3

    .line 27
    new-instance v2, Landroidx/work/d$a;

    invoke-direct {v2}, Landroidx/work/d$a;-><init>()V

    const/4 v3, 0x0

    :goto_3
    const/4 v6, 0x1

    if-ge v3, v6, :cond_6

    .line 28
    aget-object v6, v0, v3

    add-int/lit8 v3, v3, 0x1

    .line 29
    invoke-virtual {v6}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v6}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v2, v7, v6}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_3

    .line 30
    :cond_6
    invoke-virtual {v2}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    move-object/from16 v2, v19

    :try_start_2
    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    invoke-static {v0}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-object/from16 v3, v18

    :try_start_3
    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object/from16 v3, v18

    goto :goto_4

    :catchall_2
    move-exception v0

    move-object/from16 v3, v18

    move-object/from16 v2, v19

    goto :goto_4

    :catchall_3
    move-exception v0

    move-object/from16 v21, v3

    move-object v3, v2

    move-object/from16 v2, v21

    .line 32
    :goto_4
    sget-object v6, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v7, "FSDK Store Loader Error: "

    .line 33
    invoke-static {v7, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 34
    new-instance v6, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v7, v1, Lcom/gameskraft/fraudsdk/workmanager/workers/StoreLoaderWorker;->context:Landroid/content/Context;

    invoke-direct {v6, v7}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onCPFailed(Ljava/lang/String;)V

    const/4 v6, 0x1

    new-array v0, v6, [Lkotlin/k;

    .line 35
    invoke-static {v4, v5}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v0, v5

    .line 36
    new-instance v4, Landroidx/work/d$a;

    invoke-direct {v4}, Landroidx/work/d$a;-><init>()V

    :goto_5
    if-ge v5, v6, :cond_7

    .line 37
    aget-object v7, v0, v5

    add-int/lit8 v5, v5, 0x1

    .line 38
    invoke-virtual {v7}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v7}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v4, v8, v7}, Landroidx/work/d$a;->b(Ljava/lang/String;Ljava/lang/Object;)Landroidx/work/d$a;

    goto :goto_5

    .line 39
    :cond_7
    invoke-virtual {v4}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object v0

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    invoke-static {v0}, Landroidx/work/ListenableWorker$a;->d(Landroidx/work/d;)Landroidx/work/ListenableWorker$a;

    move-result-object v0

    invoke-static {v0, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
