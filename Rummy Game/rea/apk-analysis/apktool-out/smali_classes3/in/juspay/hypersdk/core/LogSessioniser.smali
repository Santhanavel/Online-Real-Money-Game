.class Lin/juspay/hypersdk/core/LogSessioniser;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;
    }
.end annotation


# static fields
.field private static activeRequestIDs:Ljava/util/ArrayList;

.field private static logs:Lorg/json/JSONObject;

.field private static logsFile:Ljava/lang/String;

.field private static logsQueue:Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

.field private static rawLogs:Lorg/json/JSONObject;

.field private static tempLogsFile:Ljava/lang/String;

.field private static tempLogsQueue:Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

.field private static timerModulus:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    sput-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->logs:Lorg/json/JSONObject;

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    sput-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->rawLogs:Lorg/json/JSONObject;

    const-string v0, "temp-logs-queue.dat"

    sput-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->tempLogsFile:Ljava/lang/String;

    const-string v0, "juspay-pre-logs-queue.dat"

    sput-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->logsFile:Ljava/lang/String;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->activeRequestIDs:Ljava/util/ArrayList;

    const/4 v0, 0x0

    sput v0, Lin/juspay/hypersdk/core/LogSessioniser;->timerModulus:I

    new-instance v0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    sget-object v1, Lin/juspay/hypersdk/core/LogSessioniser;->logsFile:Ljava/lang/String;

    invoke-direct {v0, v1}, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;-><init>(Ljava/lang/String;)V

    sput-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->logsQueue:Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    new-instance v0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    sget-object v1, Lin/juspay/hypersdk/core/LogSessioniser;->tempLogsFile:Ljava/lang/String;

    invoke-direct {v0, v1}, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;-><init>(Ljava/lang/String;)V

    sput-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->tempLogsQueue:Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    iget-object v0, v0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->iterable:Ljava/lang/Iterable;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lin/juspay/hypersdk/core/LogPusher;->addLogLines(Ljava/lang/Iterable;)V

    :cond_0
    sget-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->logsQueue:Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    iget-object v0, v0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->iterable:Ljava/lang/Iterable;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lin/juspay/hypersdk/core/LogPusher;->addLogLines(Ljava/lang/Iterable;)V

    :cond_1
    new-instance v1, Ljava/util/Timer;

    invoke-direct {v1}, Ljava/util/Timer;-><init>()V

    new-instance v2, Lin/juspay/hypersdk/core/LogSessioniser$1;

    invoke-direct {v2}, Lin/juspay/hypersdk/core/LogSessioniser$1;-><init>()V

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x7d0

    invoke-virtual/range {v1 .. v6}, Ljava/util/Timer;->scheduleAtFixedRate(Ljava/util/TimerTask;JJ)V

    return-void
.end method

.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000()I
    .locals 1

    sget v0, Lin/juspay/hypersdk/core/LogSessioniser;->timerModulus:I

    return v0
.end method

.method static synthetic access$002(I)I
    .locals 0

    sput p0, Lin/juspay/hypersdk/core/LogSessioniser;->timerModulus:I

    return p0
.end method

.method static synthetic access$004()I
    .locals 1

    sget v0, Lin/juspay/hypersdk/core/LogSessioniser;->timerModulus:I

    add-int/lit8 v0, v0, 0x1

    sput v0, Lin/juspay/hypersdk/core/LogSessioniser;->timerModulus:I

    return v0
.end method

.method static synthetic access$100()Ljava/util/ArrayList;
    .locals 1

    sget-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->activeRequestIDs:Ljava/util/ArrayList;

    return-object v0
.end method

.method static synthetic access$200()Lorg/json/JSONObject;
    .locals 1

    sget-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->logs:Lorg/json/JSONObject;

    return-object v0
.end method

.method static synthetic access$202(Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 0

    sput-object p0, Lin/juspay/hypersdk/core/LogSessioniser;->logs:Lorg/json/JSONObject;

    return-object p0
.end method

.method static synthetic access$300()Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;
    .locals 1

    sget-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->tempLogsQueue:Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    return-object v0
.end method

.method static synthetic access$400()Lorg/json/JSONObject;
    .locals 1

    sget-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->rawLogs:Lorg/json/JSONObject;

    return-object v0
.end method

.method static synthetic access$402(Lorg/json/JSONObject;)Lorg/json/JSONObject;
    .locals 0

    sput-object p0, Lin/juspay/hypersdk/core/LogSessioniser;->rawLogs:Lorg/json/JSONObject;

    return-object p0
.end method

.method static synthetic access$500()Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;
    .locals 1

    sget-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->logsQueue:Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    return-object v0
.end method

.method public static addLogLine(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 1

    sget-object v0, Lin/juspay/hypersdk/core/LogSessioniser;->rawLogs:Lorg/json/JSONObject;

    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->accumulate(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-void
.end method

.method private static constructErrorMessage(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "{\"requestId\":\""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\",\"error\":true,\"logs\":{},\"errorMessage\":\""

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "\"}"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static getLogsFromSessionId(Lorg/json/JSONObject;)Ljava/lang/String;
    .locals 6

    const-string v0, "requestId"

    const-string v1, ""

    if-eqz p0, :cond_3

    :try_start_0
    invoke-virtual {p0, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_2

    :try_start_1
    const-string v3, "sessionId"

    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    sget-object v3, Lin/juspay/hypersdk/core/LogSessioniser;->activeRequestIDs:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v3, Lin/juspay/hypersdk/core/LogSessioniser;->logs:Lorg/json/JSONObject;

    invoke-virtual {v3, p0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v3

    if-eqz v3, :cond_0

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {v4, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v4, "error"

    const/4 v5, 0x0

    invoke-virtual {v0, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object v0

    const-string v4, "logs"

    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    return-object p0

    :cond_0
    const-string p0, "No logs saved to file"

    invoke-static {p0, v2}, Lin/juspay/hypersdk/core/LogSessioniser;->constructErrorMessage(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :catch_0
    nop

    goto :goto_0

    :catch_1
    move-object p0, v1

    goto :goto_0

    :catch_2
    move-object p0, v1

    move-object v2, p0

    :goto_0
    if-ne v2, v1, :cond_1

    const-string p0, "RequestId not sent"

    goto :goto_1

    :cond_1
    if-ne p0, v1, :cond_2

    const-string p0, "SessionId not sent"

    goto :goto_1

    :cond_2
    const-string p0, "Request invalid"

    :goto_1
    invoke-static {p0, v2}, Lin/juspay/hypersdk/core/LogSessioniser;->constructErrorMessage(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_3
    const-string p0, "Request Invalid"

    invoke-static {p0, v1}, Lin/juspay/hypersdk/core/LogSessioniser;->constructErrorMessage(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static declared-synchronized sessioniseLogs(Lorg/json/JSONObject;)V
    .locals 4

    const-class v0, Lin/juspay/hypersdk/core/LogSessioniser;

    monitor-enter v0

    :try_start_0
    const-string v1, "sessionId"

    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "requestId"

    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "logs"

    invoke-virtual {p0, v3}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object p0

    sget-object v3, Lin/juspay/hypersdk/core/LogSessioniser;->activeRequestIDs:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_0

    sget-object v2, Lin/juspay/hypersdk/core/LogSessioniser;->logs:Lorg/json/JSONObject;

    invoke-virtual {v2, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0

    :catch_0
    :cond_0
    :goto_0
    monitor-exit v0

    return-void
.end method
