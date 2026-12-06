.class Lin/juspay/hypersdk/core/LogPusher$LogPushTimerTask;
.super Ljava/util/TimerTask;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lin/juspay/hypersdk/core/LogPusher;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "LogPushTimerTask"
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "LogPushTimerTask"

.field private static isExceptionTracked:Z = false


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lin/juspay/hypersdk/core/LogPusher$1;)V
    .locals 0

    invoke-direct {p0}, Lin/juspay/hypersdk/core/LogPusher$LogPushTimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 7

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$300()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$400()Lorg/json/JSONArray;

    move-result-object v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v0

    if-lez v0, :cond_4

    :try_start_1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v2, "data"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v2, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$500()Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$600()Ljava/security/interfaces/RSAPublicKey;

    move-result-object v3

    new-instance v4, Lin/juspay/hypersdk/utils/network/NetUtils;

    const/16 v5, 0x2710

    invoke-direct {v4, v5, v5}, Lin/juspay/hypersdk/utils/network/NetUtils;-><init>(II)V

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x13

    if-lt v5, v6, :cond_0

    const-string v5, "encryption"

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    if-eqz v3, :cond_0

    invoke-static {v0, v3}, Lin/juspay/hypersdk/security/EncryptionHelper;->gzipThenEncrypt([BLjava/security/interfaces/RSAPublicKey;)[B

    move-result-object v0

    new-instance v2, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;

    new-instance v3, Ljava/net/URL;

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$700()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    const-string v5, "application/x-godel-gzip-pubkey-encrypted"

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$800()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {v4, v3, v0, v5, v6}, Lin/juspay/hypersdk/utils/network/NetUtils;->doPost(Ljava/net/URL;[BLjava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;

    move-result-object v0

    invoke-direct {v2, v0}, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;-><init>(Ljava/net/HttpURLConnection;)V

    goto :goto_0

    :cond_0
    const-string v3, "gzip"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v0}, Lin/juspay/hypersdk/utils/Utils;->gzipContent([B)[B

    move-result-object v0

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$800()Ljava/util/Map;

    move-result-object v2

    const-string v3, "Content-Encoding"

    const-string v5, "gzip"

    invoke-interface {v2, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;

    new-instance v3, Ljava/net/URL;

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$700()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    const-string v5, "application/gzip"

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$800()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {v4, v3, v0, v5, v6}, Lin/juspay/hypersdk/utils/network/NetUtils;->doPost(Ljava/net/URL;[BLjava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;

    move-result-object v0

    invoke-direct {v2, v0}, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;-><init>(Ljava/net/HttpURLConnection;)V

    goto :goto_0

    :cond_1
    new-instance v2, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;

    new-instance v3, Ljava/net/URL;

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$700()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    const-string v5, "application/json"

    invoke-static {}, Lin/juspay/hypersdk/core/LogPusher;->access$800()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {v4, v3, v0, v5, v6}, Lin/juspay/hypersdk/utils/network/NetUtils;->doPost(Ljava/net/URL;[BLjava/lang/String;Ljava/util/Map;)Ljava/net/HttpURLConnection;

    move-result-object v0

    invoke-direct {v2, v0}, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;-><init>(Ljava/net/HttpURLConnection;)V

    :goto_0
    iget v0, v2, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;->responseCode:I

    const/16 v3, 0xc8

    if-eq v0, v3, :cond_2

    const-string v0, "system"

    const-string v1, "error"

    const-string v3, "log_pusher"

    const-string v4, "error_response"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, ""

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v2, Lin/juspay/hypersdk/utils/network/JuspayHttpResponse;->responseCode:I

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v3, v4, v2}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootAction(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :cond_2
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v0

    invoke-static {v0}, Lin/juspay/hypersdk/core/LogPusher;->access$900(I)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    move-object v6, v0

    sget-boolean v0, Lin/juspay/hypersdk/core/LogPusher$LogPushTimerTask;->isExceptionTracked:Z

    if-nez v0, :cond_3

    const-string v1, "LogPushTimerTask"

    const-string v2, "action"

    const-string v3, "system"

    const-string v4, "log_pusher"

    const-string v5, "Error while creating the payload to post"

    invoke-static/range {v1 .. v6}, Lin/juspay/hypersdk/core/SdkTracker;->trackAndLogBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    const/4 v0, 0x1

    sput-boolean v0, Lin/juspay/hypersdk/core/LogPusher$LogPushTimerTask;->isExceptionTracked:Z

    :cond_4
    :goto_1
    return-void

    :catchall_0
    move-exception v1

    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method
