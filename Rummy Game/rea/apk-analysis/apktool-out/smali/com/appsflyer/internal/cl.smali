.class public final Lcom/appsflyer/internal/cl;
.super Ljava/lang/Object;
.source ""


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static AFInAppEventParameterName(Lcom/appsflyer/internal/bz;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/appsflyer/internal/bz;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/appsflyer/internal/cc;
        }
    .end annotation

    const-string v0, "attributionId"

    const/4 v1, 0x0

    .line 1
    invoke-interface {p0, v0, v1}, Lcom/appsflyer/internal/bz;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 2
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    .line 3
    invoke-static {p0}, Lcom/appsflyer/internal/cl;->AFInAppEventType(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p0

    return-object p0

    .line 4
    :cond_0
    new-instance p0, Lcom/appsflyer/internal/cc;

    invoke-direct {p0}, Lcom/appsflyer/internal/cc;-><init>()V

    throw p0
.end method

.method private static AFInAppEventType(Ljava/lang/String;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 27
    :try_start_0
    invoke-static {p0}, Lcom/appsflyer/internal/bg;->valueOf(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p0

    .line 28
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[GCD] Failed to parse GCD response: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static AFInAppEventType(Lcom/appsflyer/internal/az;Lcom/appsflyer/internal/h;Ljava/lang/Integer;Ljava/lang/Throwable;)V
    .locals 12

    const-string v0, "is_first_launch"

    .line 1
    invoke-virtual {p1}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    .line 2
    :cond_0
    sget-object v1, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName:Lcom/appsflyer/AppsFlyerConversionListener;

    if-nez v1, :cond_1

    const-string p0, "[GCD-E01] AppsFlyerConversionListener is null - skip gcd"

    .line 3
    invoke-static {p0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_1
    invoke-interface {p0}, Lcom/appsflyer/internal/az;->values()Lcom/appsflyer/internal/bz;

    move-result-object v1

    .line 5
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "[GCD-A01] Loading conversion data. Counter: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    iget p1, p1, Lcom/appsflyer/internal/h;->afWarnLog:I

    .line 7
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const-string p1, "appsflyerConversionDataCacheExpiration"

    .line 8
    invoke-interface {v1, p1}, Lcom/appsflyer/internal/bz;->values(Ljava/lang/String;)J

    move-result-wide v2

    const/4 v4, 0x1

    const/4 v5, 0x0

    const-string v6, "attributionId"

    const-wide/16 v7, 0x0

    cmp-long v9, v2, v7

    if-eqz v9, :cond_2

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    sub-long/2addr v9, v2

    const-wide v2, 0x134fd9000L

    cmp-long v11, v9, v2

    if-lez v11, :cond_2

    const-string v2, "[GCD-E02] Cached conversion data expired"

    .line 10
    invoke-static {v2}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const-string v2, "sixtyDayConversionData"

    .line 11
    invoke-interface {v1, v2, v4}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;Z)V

    .line 12
    invoke-interface {v1, v6, v5}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-interface {v1, p1, v7, v8}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;J)V

    .line 14
    :cond_2
    invoke-interface {v1, v6, v5}, Lcom/appsflyer/internal/bz;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_6

    const-string p0, "appsFlyerCount"

    .line 15
    invoke-interface {v1, p0}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;)I

    move-result p0

    if-gt p0, v4, :cond_3

    return-void

    .line 16
    :cond_3
    :try_start_0
    invoke-static {v1}, Lcom/appsflyer/internal/cl;->AFInAppEventParameterName(Lcom/appsflyer/internal/bz;)Ljava/util/Map;

    move-result-object p0
    :try_end_0
    .catch Lcom/appsflyer/internal/cc; {:try_start_0 .. :try_end_0} :catch_0

    if-nez p0, :cond_4

    return-void

    .line 17
    :cond_4
    :try_start_1
    invoke-interface {p0, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    .line 18
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p0, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    :cond_5
    invoke-static {p0}, Lcom/appsflyer/internal/ck;->AFKeystoreWrapper(Ljava/util/Map;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 20
    :try_start_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catch Lcom/appsflyer/internal/cc; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    :catch_0
    move-exception p0

    .line 21
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_6
    if-eqz p3, :cond_7

    .line 22
    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Launch exception: "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/internal/ck;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    .line 23
    :cond_7
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/16 p3, 0xc8

    if-eq p1, p3, :cond_8

    .line 24
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "Launch status code: "

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/internal/ck;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    .line 25
    :cond_8
    new-instance p1, Lcom/appsflyer/internal/ch;

    invoke-direct {p1, p0}, Lcom/appsflyer/internal/ch;-><init>(Lcom/appsflyer/internal/az;)V

    .line 26
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    iget-object p0, p1, Lcom/appsflyer/internal/ch;->values:Ljava/util/concurrent/ScheduledExecutorService;

    const-wide/16 p2, 0xa

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p0, p1, p2, p3, v0}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    return-void
.end method
