.class public final Lcom/gameskraft/fraudsdk/FraudDetectionBootup;
.super Ljava/lang/Object;
.source "FraudDetectionBootup.kt"


# instance fields
.field private FD_DATA:Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

.field private final FD_EXECUTED_SUCCESSFULLY_KEY:Ljava/lang/String;

.field private final FD_PREFERENCE_DATA:Ljava/lang/String;

.field private final FD_PRERENCE_KEY:Ljava/lang/String;

.field private appContext:Landroid/content/Context;

.field private sharedPreference:Landroid/content/SharedPreferences;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "FD_PRERENCE_KEY"

    .line 2
    iput-object v0, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->FD_PRERENCE_KEY:Ljava/lang/String;

    const-string v1, "FD_EXECUTED_SUCCESSFULLY_KEY"

    .line 3
    iput-object v1, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->FD_EXECUTED_SUCCESSFULLY_KEY:Ljava/lang/String;

    const-string v1, "FD_PREFERENCE_DATA"

    .line 4
    iput-object v1, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->FD_PREFERENCE_DATA:Ljava/lang/String;

    .line 5
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    const/4 v1, 0x0

    .line 6
    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string v0, "context.getSharedPrefere\u2026KEY,Context.MODE_PRIVATE)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->sharedPreference:Landroid/content/SharedPreferences;

    return-void
.end method

.method public static synthetic a(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;Lcom/gameskraft/fraudsdk/FraudDetectionBootup;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->startAnalytics$lambda-0(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;Lcom/gameskraft/fraudsdk/FraudDetectionBootup;)V

    return-void
.end method

.method private final getReturnData(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;
    .locals 7

    .line 1
    new-instance v6, Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;

    .line 2
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getUserId()Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getInstallationId()Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getAppSessionId()Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkManagerStatus()Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    move-result-object v4

    .line 6
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkManagerError()Ljava/lang/String;

    move-result-object v5

    move-object v0, v6

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Ljava/lang/String;)V

    return-object v6
.end method

.method public static synthetic start$default(Lcom/gameskraft/fraudsdk/FraudDetectionBootup;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 1
    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object p1

    :cond_0
    and-int/lit8 p5, p5, 0x2

    if-eqz p5, :cond_1

    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object p2

    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->start(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;

    move-result-object p0

    return-object p0
.end method

.method private final startAnalytics(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;
    .locals 4

    .line 1
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x3

    if-ge v0, v2, :cond_1

    .line 2
    sget-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->Companion:Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v2, :cond_0

    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getInstallationId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->start(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const-string p1, "appContext"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v0

    const/4 v2, 0x2

    if-ne v0, v2, :cond_2

    .line 4
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getMemDumpDuration()J

    move-result-wide v0

    .line 5
    new-instance v2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v3, Lcom/gameskraft/fraudsdk/a;

    invoke-direct {v3, p1, p0}, Lcom/gameskraft/fraudsdk/a;-><init>(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;Lcom/gameskraft/fraudsdk/FraudDetectionBootup;)V

    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 6
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setSuccessCounter(I)V

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 7
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "FSDK (fun startAnalytics) successCounter incremented counter: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {p0, p1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    return-object p1

    :cond_2
    return-object v1
.end method

.method private static final startAnalytics$lambda-0(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;Lcom/gameskraft/fraudsdk/FraudDetectionBootup;)V
    .locals 9

    const-string v0, "$fdDataLocal"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler;->Companion:Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Profiling/AppProfiler$Companion;->stop()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object v0

    .line 2
    new-instance v8, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xf

    const/4 v7, 0x0

    move-object v1, v8

    invoke-direct/range {v1 .. v7}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;-><init>(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 3
    invoke-virtual {v8, v0}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->setNo_workers(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V

    .line 4
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->getInstallationId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->setInstallationId(Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;

    invoke-direct {v0}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;-><init>()V

    .line 6
    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkerSessionId()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getAccessKey()Ljava/lang/String;

    move-result-object v2

    .line 8
    new-instance v3, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v4, p1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    const-string v6, "appContext"

    if-eqz v4, :cond_2

    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v3, v4, v7}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v4, "baseurl"

    invoke-virtual {v3, v4}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object p1, p1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v4, p1, p0}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string p0, "memDumpPath"

    invoke-virtual {v4, p0}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v3, p0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    if-eqz v2, :cond_0

    .line 9
    invoke-virtual {v0, p0, v8, v1, v2}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->postMemDump(Ljava/lang/String;Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-void

    .line 10
    :cond_1
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v5

    :cond_2
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v5
.end method


# virtual methods
.method public final convertFDdataToJSONstring(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Ljava/lang/String;
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    new-instance v0, Lcom/google/gson/GsonBuilder;

    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;
    .locals 38

    move-object/from16 v0, p1

    const-string v1, "str"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Lcom/google/gson/GsonBuilder;

    invoke-direct {v1}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v1}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v1

    .line 2
    new-instance v2, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, -0x1

    const/16 v37, 0x0

    invoke-direct/range {v2 .. v37}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;-><init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILkotlin/u/d/g;)V

    const-class v2, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    invoke-virtual {v1, v0, v2}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "gson.fromJson(str, FD_DATA_TYPE()::class.java)"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    return-object v0
.end method

.method public final getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;
    .locals 38

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->sharedPreference:Landroid/content/SharedPreferences;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v3, v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->FD_PREFERENCE_DATA:Ljava/lang/String;

    invoke-interface {v1, v3, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 2
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertStringToFDdata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v1

    if-eqz v1, :cond_0

    return-object v1

    .line 3
    :cond_0
    new-instance v1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-object v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, -0x1

    const/16 v37, 0x0

    invoke-direct/range {v2 .. v37}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;-><init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILkotlin/u/d/g;)V

    return-object v1

    :cond_1
    const-string v1, "sharedPreference"

    .line 4
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v2
.end method

.method public final onCPFailed(Ljava/lang/String;)V
    .locals 5

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "FSDK onCPFailed called with error: "

    .line 1
    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkerSessionId()Ljava/lang/String;

    move-result-object v1

    .line 4
    new-instance v2, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v3, :cond_0

    invoke-virtual {p0, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertFDdataToJSONstring(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4, p1, v1}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, p1, v0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->send(Ljava/lang/Boolean;Ljava/lang/String;)V

    return-void

    :cond_0
    const-string p1, "appContext"

    .line 6
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final onFailed(Ljava/lang/String;)V
    .locals 5

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "FSDK onFailed called with error: "

    .line 1
    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v0

    .line 3
    sget-object v1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkManagerStatus(Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;)V

    .line 4
    invoke-virtual {p0, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    .line 5
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkerSessionId()Ljava/lang/String;

    move-result-object v1

    .line 6
    new-instance v2, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v3, :cond_0

    invoke-virtual {p0, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertFDdataToJSONstring(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4, p1, v1}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, p1, v0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->send(Ljava/lang/Boolean;Ljava/lang/String;)V

    return-void

    :cond_0
    const-string p1, "appContext"

    .line 8
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final onSuccess()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->sharedPreference:Landroid/content/SharedPreferences;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 2
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->FD_EXECUTED_SUCCESSFULLY_KEY:Ljava/lang/String;

    const/4 v3, 0x1

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 3
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    .line 4
    new-instance v0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v2, :cond_0

    invoke-direct {v0, v2, v1, v1, v1}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->onSuccess()V

    return-void

    :cond_0
    const-string v0, "appContext"

    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1

    :cond_1
    const-string v0, "sharedPreference"

    .line 5
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1
.end method

.method public final setWorkManagerError(Ljava/lang/String;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "FSDK setWorkManagerError called with error: "

    .line 1
    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 2
    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v0

    .line 3
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkManagerError(Ljava/lang/String;)V

    .line 4
    sget-object p1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkManagerStatus(Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;)V

    .line 5
    invoke-virtual {p0, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V

    return-void
.end method

.method public final start(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;
    .locals 43

    move-object/from16 v1, p0

    move-object/from16 v0, p3

    move/from16 v2, p4

    const-string v3, "build_env"

    invoke-static {v0, v3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    sget-object v3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v4, "FSDK invocked"

    .line 2
    invoke-virtual {v3, v4}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 3
    iget-object v3, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->sharedPreference:Landroid/content/SharedPreferences;

    const/4 v4, 0x0

    if-eqz v3, :cond_12

    iget-object v5, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->FD_EXECUTED_SUCCESSFULLY_KEY:Ljava/lang/String;

    const/4 v6, 0x0

    invoke-interface {v3, v5, v6}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    .line 4
    invoke-virtual/range {p0 .. p0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v5

    .line 5
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getInstallationId()Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_0

    .line 6
    sget-object v7, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->Companion:Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;

    invoke-virtual {v7}, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;->randomID()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setInstallationId(Ljava/lang/String;)V

    .line 7
    :cond_0
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v7

    sget-object v8, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->UNKNOWN:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    invoke-virtual {v8}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_3

    .line 8
    :cond_1
    sget-object v7, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->dev:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    invoke-virtual {v7}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v0, v7}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->dev:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_2
    sget-object v0, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->prod:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    goto :goto_0

    :goto_1
    invoke-virtual {v5, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setBuild_env(Ljava/lang/String;)V

    :cond_3
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v7, "FSDK build env:- "

    .line 9
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 10
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getPrint_logs()Z

    move-result v0

    const/4 v7, 0x1

    if-eq v2, v0, :cond_5

    if-eqz v2, :cond_4

    const/4 v6, 0x1

    .line 11
    :cond_4
    invoke-virtual {v5, v6}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setPrint_logs(Z)V

    :cond_5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK print logs:- "

    .line 12
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getPrint_logs()Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    invoke-static {v2, v6}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 13
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getWorkManagerStatus()Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    move-result-object v0

    .line 14
    sget-object v2, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const-string v6, "appContext"

    if-ne v0, v2, :cond_7

    .line 15
    :try_start_1
    new-instance v0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;

    iget-object v2, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v2, :cond_6

    invoke-direct {v0, v2, v4, v4, v4}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->checkAndSend(Ljava/lang/String;)V

    goto :goto_2

    :cond_6
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    throw v4

    :cond_7
    if-ne v3, v7, :cond_8

    goto :goto_2

    .line 16
    :cond_8
    :try_start_2
    sget-object v2, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->SUCCESS:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    if-ne v0, v2, :cond_a

    .line 17
    new-instance v0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;

    iget-object v2, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v2, :cond_9

    invoke-direct {v0, v2, v4, v4, v4}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->checkAndSend(Ljava/lang/String;)V

    goto :goto_2

    :cond_9
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    throw v4

    .line 18
    :cond_a
    :try_start_3
    sget-object v2, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->CALLED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    if-eq v0, v2, :cond_10

    .line 19
    sget-object v2, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->RUNNING:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    if-eq v0, v2, :cond_10

    .line 20
    sget-object v2, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->PAUSED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    if-ne v0, v2, :cond_b

    goto/16 :goto_4

    .line 21
    :cond_b
    :goto_2
    new-instance v0, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v2, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v2, :cond_f

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v3}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v2, "memDump"

    invoke-virtual {v0, v2}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "ON"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v0

    const/4 v2, 0x3

    if-ge v0, v2, :cond_c

    .line 22
    invoke-direct {v1, v5}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->startAnalytics(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v0

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v3, "FSDK analytics started on counter: "

    .line 23
    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getSuccessCounter()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v3, v7}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    if-eqz v0, :cond_c

    .line 24
    invoke-direct {v1, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getReturnData(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;

    move-result-object v0

    return-object v0

    :cond_c
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK called"

    .line 25
    invoke-virtual {v0, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 26
    sget-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->CALLED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v5, v0}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setWorkManagerStatus(Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    move-object/from16 v2, p1

    .line 27
    :try_start_4
    invoke-virtual {v5, v2}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setUserId(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    move-object/from16 v3, p2

    .line 28
    :try_start_5
    invoke-virtual {v5, v3}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->setAppSessionId(Ljava/lang/String;)V

    .line 29
    invoke-virtual {v1, v5}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 30
    :try_start_6
    new-instance v0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;

    iget-object v7, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v7, :cond_d

    invoke-direct {v0, v7}, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;-><init>(Landroid/content/Context;)V

    .line 31
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v7}, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->getLocation(Ljava/lang/Boolean;)V

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    goto :goto_3

    .line 32
    :cond_d
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    throw v4

    :catch_0
    move-exception v0

    .line 33
    :try_start_7
    sget-object v7, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v8, "FSDK location update error: "

    .line 34
    invoke-static {v8, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 35
    :goto_3
    new-instance v0, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;

    iget-object v7, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v7, :cond_e

    invoke-direct {v0, v7}, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;-><init>(Landroid/content/Context;)V

    .line 36
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/workmanager/WorkHandler;->taskExecuter()V

    .line 37
    invoke-direct {v1, v5}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getReturnData(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;

    move-result-object v0

    return-object v0

    .line 38
    :cond_e
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    throw v4

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_f
    move-object/from16 v2, p1

    move-object/from16 v3, p2

    .line 39
    :try_start_8
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    throw v4

    :cond_10
    :goto_4
    move-object/from16 v2, p1

    move-object/from16 v3, p2

    .line 40
    :try_start_9
    new-instance v0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;

    iget-object v7, v1, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->appContext:Landroid/content/Context;

    if-eqz v7, :cond_11

    invoke-direct {v0, v7, v4, v4, v4}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->getBuild_env()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->checkAndSend(Ljava/lang/String;)V

    .line 41
    invoke-direct {v1, v5}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getReturnData(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;

    move-result-object v0

    return-object v0

    .line 42
    :cond_11
    invoke-static {v6}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    throw v4

    :cond_12
    move-object/from16 v2, p1

    move-object/from16 v3, p2

    :try_start_a
    const-string v0, "sharedPreference"

    .line 43
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    throw v4

    :catchall_1
    move-exception v0

    goto :goto_6

    :catchall_2
    move-exception v0

    move-object/from16 v2, p1

    :goto_5
    move-object/from16 v3, p2

    .line 44
    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->onFailed(Ljava/lang/String;)V

    .line 45
    sget-object v14, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    .line 46
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v26

    .line 47
    new-instance v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-object v7, v0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const-wide/16 v28, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const v41, -0xc040241

    const/16 v42, 0x0

    move-object/from16 v17, p1

    move-object/from16 v36, p2

    invoke-direct/range {v7 .. v42}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;-><init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILkotlin/u/d/g;)V

    invoke-direct {v1, v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getReturnData(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;

    move-result-object v0

    return-object v0
.end method

.method public final storeDataToLocalStorage(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/gson/GsonBuilder;

    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->sharedPreference:Landroid/content/SharedPreferences;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->FD_PREFERENCE_DATA:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 5
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    goto :goto_0

    :cond_0
    const-string p1, "sharedPreference"

    .line 6
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_1
    :goto_0
    return-void
.end method
