.class public final Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;
.super Ljava/lang/Object;
.source "ErrorLogger.kt"


# instance fields
.field private final FD_ERROR_PREFERENCE_DATA:Ljava/lang/String;

.field private final FD_ERROR_PRERENCE_KEY:Ljava/lang/String;

.field private context:Landroid/content/Context;

.field private error:Ljava/lang/String;

.field private lastCalculatedData:Ljava/lang/String;

.field private requestId:Ljava/lang/String;

.field private sharedPreference:Landroid/content/SharedPreferences;

.field private timestamp:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->context:Landroid/content/Context;

    .line 3
    iput-object p3, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->error:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->lastCalculatedData:Ljava/lang/String;

    const-string p2, "FD_ERROR_PRERENCE_KEY"

    .line 5
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->FD_ERROR_PRERENCE_KEY:Ljava/lang/String;

    const-string p3, "FD_ERROR_PREFERENCE_DATA"

    .line 6
    iput-object p3, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->FD_ERROR_PREFERENCE_DATA:Ljava/lang/String;

    const/4 p3, 0x0

    .line 7
    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string p2, "context.getSharedPrefere\u2026EY, Context.MODE_PRIVATE)"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->sharedPreference:Landroid/content/SharedPreferences;

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->timestamp:Ljava/lang/String;

    if-eqz p4, :cond_0

    .line 9
    sget-object p1, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {p1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p4, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 10
    iput-object p4, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->requestId:Ljava/lang/String;

    goto :goto_0

    .line 11
    :cond_0
    sget-object p1, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->Companion:Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;

    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;->randomID()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->requestId:Ljava/lang/String;

    :goto_0
    return-void
.end method

.method private final convertFDErrordataToJSONstring(Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;)Ljava/lang/String;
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

    const-string v0, "gson.toJson(data)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1

    :cond_0
    const-string p1, "No Data"

    return-object p1
.end method

.method private final convertStringToFDErrordata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;
    .locals 8

    if-eqz p1, :cond_0

    .line 1
    new-instance v0, Lcom/google/gson/GsonBuilder;

    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xf

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v7}, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/u/d/g;)V

    const-class v1, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;

    invoke-virtual {v0, p1, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string v0, "gson.fromJson(str, WORKE\u2026_DATA_TYPE()::class.java)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final getErrorDataFromLocalStorage()Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->sharedPreference:Landroid/content/SharedPreferences;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->FD_ERROR_PREFERENCE_DATA:Ljava/lang/String;

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "null"

    .line 2
    invoke-static {v0, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    if-nez v0, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-direct {p0, v0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->convertStringToFDErrordata(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;

    move-result-object v0

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    return-object v1

    :cond_2
    const-string v0, "sharedPreference"

    .line 4
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v1
.end method

.method public static synthetic send$default(Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;Ljava/lang/Boolean;Ljava/lang/String;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p3, p3, 0x1

    if-eqz p3, :cond_0

    .line 1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :cond_0
    invoke-virtual {p0, p1, p2}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->send(Ljava/lang/Boolean;Ljava/lang/String;)V

    return-void
.end method

.method private final storeErrorDataToLocalStorage(Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;)V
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

    .line 3
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->sharedPreference:Landroid/content/SharedPreferences;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->FD_ERROR_PREFERENCE_DATA:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 5
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void

    :cond_0
    const-string p1, "sharedPreference"

    .line 6
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method


# virtual methods
.method public final catch()V
    .locals 6

    .line 1
    new-instance v0, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;

    .line 2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->lastCalculatedData:Ljava/lang/String;

    .line 3
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->error:Ljava/lang/String;

    .line 4
    iget-object v3, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->requestId:Ljava/lang/String;

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    .line 5
    iget-object v5, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->timestamp:Ljava/lang/String;

    if-eqz v5, :cond_0

    .line 6
    invoke-direct {v0, v1, v2, v3, v5}, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0, v0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->storeErrorDataToLocalStorage(Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;)V

    return-void

    :cond_0
    const-string v0, "timestamp"

    .line 8
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v4

    :cond_1
    const-string v0, "requestId"

    .line 9
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v4
.end method

.method public final checkAndSend(Ljava/lang/String;)V
    .locals 2

    const-string v0, "build_env"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->getErrorDataFromLocalStorage()Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;->getLastCalculatedData()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->lastCalculatedData:Ljava/lang/String;

    .line 3
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;->getError()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->error:Ljava/lang/String;

    .line 4
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;->getRequestId()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->requestId:Ljava/lang/String;

    .line 5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, p1}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->send(Ljava/lang/Boolean;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final onSuccess()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->storeErrorDataToLocalStorage(Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;)V

    return-void
.end method

.method public final send(Ljava/lang/Boolean;Ljava/lang/String;)V
    .locals 8

    const-string v0, "build_env"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    new-instance v0, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->context:Landroid/content/Context;

    invoke-direct {v0, v1, p2}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v1, "baseurl"

    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->context:Landroid/content/Context;

    invoke-direct {v1, v2, p2}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v2, "errorpath"

    invoke-virtual {v1, v2}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 3
    new-instance v2, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->context:Landroid/content/Context;

    invoke-direct {v2, v3, p2}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string p2, "accessKey"

    invoke-virtual {v2, p2}, Lcom/gameskraft/fraudsdk/LoadEnvironmentProperties;->getProps(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz v0, :cond_4

    if-eqz v1, :cond_4

    if-eqz p2, :cond_4

    .line 4
    invoke-static {v0, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 5
    new-instance v1, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;

    .line 6
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->lastCalculatedData:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->error:Ljava/lang/String;

    .line 8
    iget-object v4, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->requestId:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v5, "requestId"

    const/4 v6, 0x0

    if-eqz v4, :cond_3

    .line 9
    :try_start_1
    iget-object v7, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->timestamp:Ljava/lang/String;

    if-eqz v7, :cond_2

    .line 10
    invoke-direct {v1, v2, v3, v4, v7}, Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    new-instance v2, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;

    invoke-direct {v2}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;-><init>()V

    invoke-direct {p0, v1}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->convertFDErrordataToJSONstring(Lcom/gameskraft/fraudsdk/Logger/WORKER_FAILED_DATA_TYPE;)Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->requestId:Ljava/lang/String;

    if-eqz v3, :cond_1

    invoke-virtual {v2, v0, v1, v3, p2}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->post(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, p2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    .line 13
    :cond_0
    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->onSuccess()V

    goto :goto_0

    .line 14
    :cond_1
    invoke-static {v5}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    throw v6

    :cond_2
    :try_start_2
    const-string p1, "timestamp"

    .line 15
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    throw v6

    .line 16
    :cond_3
    :try_start_3
    invoke-static {v5}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    throw v6

    .line 17
    :cond_4
    :try_start_4
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "FD system properties not set properly"

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 18
    :catch_0
    invoke-virtual {p0}, Lcom/gameskraft/fraudsdk/Logger/ErrorLogger;->catch()V

    :goto_0
    return-void
.end method
