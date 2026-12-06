.class public final Lcom/appsflyer/internal/ch;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final AFKeystoreWrapper:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

.field private final AFInAppEventType:I

.field private final AFLogger:Lcom/appsflyer/internal/aj;

.field private final afDebugLog:Lcom/appsflyer/internal/cd;

.field private final afErrorLog:Lcom/appsflyer/internal/au;

.field private final afInfoLog:Lcom/appsflyer/internal/cm;

.field private final afRDLog:Lcom/appsflyer/internal/ba;

.field private final valueOf:Ljava/util/concurrent/atomic/AtomicInteger;

.field final values:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "googleplay"

    const-string v1, "playstore"

    const-string v2, "googleplaystore"

    .line 1
    filled-new-array {v0, v1, v2}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ch;->AFKeystoreWrapper:Ljava/util/List;

    return-void
.end method

.method constructor <init>(Lcom/appsflyer/internal/az;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez v0, :cond_0

    .line 3
    new-instance v0, Lcom/appsflyer/internal/m;

    invoke-direct {v0}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 4
    :cond_0
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 5
    invoke-virtual {v0}, Lcom/appsflyer/internal/m;->valueOf()Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->values:Ljava/util/concurrent/ScheduledExecutorService;

    .line 6
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->valueOf:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 7
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->values()Lcom/appsflyer/internal/bz;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    .line 8
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->afDebugLog:Lcom/appsflyer/internal/cd;

    .line 9
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->afErrorLog:Lcom/appsflyer/internal/au;

    .line 10
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->afInfoLog:Lcom/appsflyer/internal/cm;

    .line 11
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->afErrorLog()Lcom/appsflyer/internal/aj;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->AFLogger:Lcom/appsflyer/internal/aj;

    .line 12
    invoke-interface {p1}, Lcom/appsflyer/internal/az;->AFInAppEventParameterName()Lcom/appsflyer/internal/ba;

    move-result-object p1

    iput-object p1, p0, Lcom/appsflyer/internal/ch;->afRDLog:Lcom/appsflyer/internal/ba;

    .line 13
    iput v1, p0, Lcom/appsflyer/internal/ch;->AFInAppEventType:I

    return-void
.end method

.method private constructor <init>(Lcom/appsflyer/internal/ch;)V
    .locals 2

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez v0, :cond_0

    .line 16
    new-instance v0, Lcom/appsflyer/internal/m;

    invoke-direct {v0}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 17
    :cond_0
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 18
    invoke-virtual {v0}, Lcom/appsflyer/internal/m;->valueOf()Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->values:Ljava/util/concurrent/ScheduledExecutorService;

    .line 19
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->valueOf:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    iget-object v0, p1, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    .line 21
    iget-object v0, p1, Lcom/appsflyer/internal/ch;->afDebugLog:Lcom/appsflyer/internal/cd;

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->afDebugLog:Lcom/appsflyer/internal/cd;

    .line 22
    iget-object v0, p1, Lcom/appsflyer/internal/ch;->afErrorLog:Lcom/appsflyer/internal/au;

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->afErrorLog:Lcom/appsflyer/internal/au;

    .line 23
    iget-object v0, p1, Lcom/appsflyer/internal/ch;->afInfoLog:Lcom/appsflyer/internal/cm;

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->afInfoLog:Lcom/appsflyer/internal/cm;

    .line 24
    iget-object v0, p1, Lcom/appsflyer/internal/ch;->AFLogger:Lcom/appsflyer/internal/aj;

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->AFLogger:Lcom/appsflyer/internal/aj;

    .line 25
    iget-object v0, p1, Lcom/appsflyer/internal/ch;->afRDLog:Lcom/appsflyer/internal/ba;

    iput-object v0, p0, Lcom/appsflyer/internal/ch;->afRDLog:Lcom/appsflyer/internal/ba;

    .line 26
    iget p1, p1, Lcom/appsflyer/internal/ch;->AFInAppEventType:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/appsflyer/internal/ch;->AFInAppEventType:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 19

    move-object/from16 v1, p0

    const-string v0, "is_first_launch"

    const-string v2, "af_siteid"

    .line 1
    iget-object v3, v1, Lcom/appsflyer/internal/ch;->afDebugLog:Lcom/appsflyer/internal/cd;

    .line 2
    iget-object v3, v3, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    if-eqz v3, :cond_11

    .line 3
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_0

    goto/16 :goto_7

    .line 4
    :cond_0
    iget-object v4, v1, Lcom/appsflyer/internal/ch;->afDebugLog:Lcom/appsflyer/internal/cd;

    invoke-virtual {v4}, Lcom/appsflyer/internal/cd;->AFInAppEventParameterName()Z

    move-result v4

    if-eqz v4, :cond_1

    const-string v0, "[GCD-E03] \'isStopTracking\' enabled"

    .line 5
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const-string v0, "\'isStopTracking\' enabled"

    .line 6
    invoke-static {v0}, Lcom/appsflyer/internal/ck;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_1
    iget-object v4, v1, Lcom/appsflyer/internal/ch;->valueOf:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    const-wide/16 v4, 0xa

    const/4 v6, 0x2

    .line 8
    :try_start_0
    iget-object v7, v1, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    iget-object v8, v1, Lcom/appsflyer/internal/ch;->afErrorLog:Lcom/appsflyer/internal/au;

    invoke-virtual {v8}, Lcom/appsflyer/internal/au;->values()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Lcom/appsflyer/internal/bz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v8, 0x0

    const-string v9, ""

    const/4 v10, 0x1

    if-eqz v7, :cond_3

    .line 9
    :try_start_1
    sget-object v11, Lcom/appsflyer/internal/ch;->AFKeystoreWrapper:Ljava/util/List;

    invoke-virtual {v7}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v11, v12}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_2

    const-string v11, "-"

    .line 10
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v11, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    goto :goto_0

    :cond_2
    const-string v11, "AF detected using redundant Google-Play channel for attribution - %s. Using without channel postfix."

    new-array v12, v10, [Ljava/lang/Object;

    aput-object v7, v12, v8

    .line 11
    invoke-static {v11, v12}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    :cond_3
    move-object v7, v9

    .line 12
    :goto_0
    iget-object v11, v1, Lcom/appsflyer/internal/ch;->afRDLog:Lcom/appsflyer/internal/ba;

    invoke-virtual {v11, v7, v3}, Lcom/appsflyer/internal/ba;->valueOf(Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/bb;

    move-result-object v3

    .line 13
    iget-object v7, v3, Lcom/appsflyer/internal/bb;->AFKeystoreWrapper:Lcom/appsflyer/internal/aa;

    .line 14
    iget-object v7, v7, Lcom/appsflyer/internal/aa;->AFKeystoreWrapper:Ljava/lang/String;

    .line 15
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v11

    invoke-virtual {v11, v7, v9}, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName(Ljava/lang/String;Ljava/lang/String;)V

    const-string v9, "[GCD-B01] URL: "

    .line 16
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lcom/appsflyer/internal/ae;->AFInAppEventParameterName(Ljava/lang/String;)V

    .line 17
    iget-object v9, v1, Lcom/appsflyer/internal/ch;->afInfoLog:Lcom/appsflyer/internal/cm;

    .line 18
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v11

    iput-wide v11, v9, Lcom/appsflyer/internal/cm;->afRDLog:J

    .line 19
    invoke-virtual {v3}, Lcom/appsflyer/internal/bb;->AFInAppEventParameterName()Lcom/appsflyer/internal/bl;

    move-result-object v3

    .line 20
    invoke-virtual {v3}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/util/Map;

    .line 21
    new-instance v11, Lorg/json/JSONObject;

    invoke-direct {v11, v9}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v11}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v11

    .line 22
    invoke-virtual {v3}, Lcom/appsflyer/internal/bl;->getStatusCode()I

    move-result v3

    .line 23
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v12

    invoke-virtual {v12, v7, v3, v11}, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper(Ljava/lang/String;ILjava/lang/String;)V

    const/16 v7, 0xc8

    const/16 v12, 0x194

    if-eq v3, v7, :cond_7

    if-ne v3, v12, :cond_4

    goto :goto_1

    :cond_4
    const/16 v0, 0x193

    if-eq v3, v0, :cond_5

    const/16 v0, 0x1f4

    if-lt v3, v0, :cond_6

    .line 24
    :cond_5
    iget v0, v1, Lcom/appsflyer/internal/ch;->AFInAppEventType:I

    if-ge v0, v6, :cond_6

    .line 25
    new-instance v0, Lcom/appsflyer/internal/ch;

    invoke-direct {v0, v1}, Lcom/appsflyer/internal/ch;-><init>(Lcom/appsflyer/internal/ch;)V

    .line 26
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    iget-object v2, v0, Lcom/appsflyer/internal/ch;->values:Ljava/util/concurrent/ScheduledExecutorService;

    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {v2, v0, v4, v5, v3}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    goto/16 :goto_6

    :cond_6
    const-string v0, "Error connection to server: "

    .line 27
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/ck;->AFInAppEventType(Ljava/lang/String;)V

    goto/16 :goto_6

    .line 28
    :cond_7
    :goto_1
    iget-object v7, v1, Lcom/appsflyer/internal/ch;->afInfoLog:Lcom/appsflyer/internal/cm;

    iget v13, v1, Lcom/appsflyer/internal/ch;->AFInAppEventType:I

    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    .line 30
    iget-wide v4, v7, Lcom/appsflyer/internal/cm;->afRDLog:J

    const-wide/16 v16, 0x0

    cmp-long v18, v4, v16

    if-eqz v18, :cond_8

    .line 31
    iget-object v4, v7, Lcom/appsflyer/internal/cm;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v5, "net"

    move-object/from16 v17, v9

    iget-wide v8, v7, Lcom/appsflyer/internal/cm;->afRDLog:J

    sub-long/2addr v14, v8

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-interface {v4, v5, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_8
    move-object/from16 v17, v9

    const-string v4, "Metrics: gcdStart ts is missing"

    .line 32
    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 33
    :goto_2
    iget-object v4, v7, Lcom/appsflyer/internal/cm;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v5, "retries"

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v4, v5, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "gcd"

    .line 34
    iget-object v5, v7, Lcom/appsflyer/internal/cm;->AFKeystoreWrapper:Ljava/util/Map;

    .line 35
    new-instance v8, Lorg/json/JSONObject;

    invoke-direct {v8, v5}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 36
    iget-object v5, v7, Lcom/appsflyer/internal/cm;->values:Lcom/appsflyer/internal/bz;

    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v5, v4, v7}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    const-string v4, "Attribution data: "

    .line 37
    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/internal/ae;->AFInAppEventParameterName(Ljava/lang/String;)V

    const-string v4, "iscache"

    move-object/from16 v9, v17

    .line 38
    invoke-interface {v9, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    if-ne v3, v12, :cond_9

    const-string v3, "error_reason"

    .line 39
    invoke-interface {v9, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "status_code"

    .line 40
    invoke-interface {v9, v3}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "af_status"

    const-string v5, "Organic"

    .line 41
    invoke-interface {v9, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "af_message"

    const-string v5, "organic install"

    .line 42
    invoke-interface {v9, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_9
    if-eqz v4, :cond_a

    .line 43
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-nez v3, :cond_a

    .line 44
    iget-object v3, v1, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    const-string v4, "appsflyerConversionDataCacheExpiration"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    invoke-interface {v3, v4, v7, v8}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;J)V

    .line 45
    :cond_a
    invoke-interface {v9, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string v4, "[Invite] Detected App-Invite via channel: "

    const-string v5, "af_channel"

    if-eqz v3, :cond_c

    .line 46
    :try_start_2
    invoke-interface {v9, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    .line 47
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v9, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    goto :goto_3

    :cond_b
    const-string v3, "[CrossPromotion] App was installed via %s\'s Cross Promotion"

    new-array v7, v10, [Ljava/lang/Object;

    .line 48
    invoke-interface {v9, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    const/4 v11, 0x0

    aput-object v8, v7, v11

    .line 49
    invoke-static {v3, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 50
    :cond_c
    :goto_3
    invoke-interface {v9, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 51
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v9, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 52
    :cond_d
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v9, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v9}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    .line 54
    iget-object v3, v1, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    const-string v4, "attributionId"

    invoke-interface {v3, v4, v2}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 55
    sget-object v2, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName:Lcom/appsflyer/AppsFlyerConversionListener;

    if-eqz v2, :cond_10

    .line 56
    iget-object v2, v1, Lcom/appsflyer/internal/ch;->valueOf:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-gt v2, v10, :cond_10

    .line 57
    :try_start_3
    iget-object v2, v1, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    invoke-static {v2}, Lcom/appsflyer/internal/cl;->AFInAppEventParameterName(Lcom/appsflyer/internal/bz;)Ljava/util/Map;

    move-result-object v2

    .line 58
    iget-object v3, v1, Lcom/appsflyer/internal/ch;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    const-string v4, "sixtyDayConversionData"

    invoke-interface {v3, v4}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_e

    .line 59
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v2, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catch Lcom/appsflyer/internal/cc; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_e
    move-object v9, v2

    goto :goto_4

    :catch_0
    move-exception v0

    :try_start_4
    const-string v2, "Exception while trying to fetch attribution data. "

    .line 60
    invoke-static {v2, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    :goto_4
    invoke-static {v9}, Lcom/appsflyer/internal/ck;->AFKeystoreWrapper(Ljava/util/Map;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_6

    :catchall_0
    move-exception v0

    .line 62
    :try_start_5
    iget v2, v1, Lcom/appsflyer/internal/ch;->AFInAppEventType:I

    if-ge v2, v6, :cond_f

    .line 63
    new-instance v2, Lcom/appsflyer/internal/ch;

    invoke-direct {v2, v1}, Lcom/appsflyer/internal/ch;-><init>(Lcom/appsflyer/internal/ch;)V

    .line 64
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    iget-object v3, v2, Lcom/appsflyer/internal/ch;->values:Ljava/util/concurrent/ScheduledExecutorService;

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v5, 0xa

    invoke-static {v3, v2, v5, v6, v4}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    goto :goto_5

    .line 65
    :cond_f
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/internal/ck;->AFInAppEventType(Ljava/lang/String;)V

    .line 66
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 67
    :cond_10
    :goto_6
    iget-object v0, v1, Lcom/appsflyer/internal/ch;->valueOf:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 68
    iget-object v0, v1, Lcom/appsflyer/internal/ch;->values:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ScheduledExecutorService;->shutdown()V

    const-string v0, "[GCD-A03] Server retrieving attempt finished"

    .line 69
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    return-void

    :catchall_1
    move-exception v0

    .line 70
    iget-object v2, v1, Lcom/appsflyer/internal/ch;->valueOf:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 71
    throw v0

    :cond_11
    :goto_7
    const-string v0, "[GCD-E05] AppsFlyer dev key is missing"

    .line 72
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const-string v0, "AppsFlyer dev key is missing"

    .line 73
    invoke-static {v0}, Lcom/appsflyer/internal/ck;->AFInAppEventType(Ljava/lang/String;)V

    return-void
.end method
