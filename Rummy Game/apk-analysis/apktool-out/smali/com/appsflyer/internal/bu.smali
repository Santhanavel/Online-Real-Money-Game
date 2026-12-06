.class public final Lcom/appsflyer/internal/bu;
.super Lcom/appsflyer/internal/bq;
.source ""


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/appsflyer/internal/bq<",
        "Lcom/appsflyer/internal/ca;",
        ">;"
    }
.end annotation


# instance fields
.field private final AFInAppEventParameterName:Lcom/appsflyer/internal/bx;

.field private final AFInAppEventType:Lcom/appsflyer/internal/cd;

.field private final AFKeystoreWrapper:Lcom/appsflyer/internal/au;

.field private final AFLogger:Lcom/appsflyer/internal/ba;

.field private final afDebugLog:Lcom/appsflyer/internal/cb;

.field private final afErrorLog:Ljava/lang/String;

.field private final afInfoLog:Lcom/appsflyer/internal/ce;

.field public valueOf:Lcom/appsflyer/internal/ak;

.field public values:Lcom/appsflyer/internal/ca;


# direct methods
.method public constructor <init>(Lcom/appsflyer/internal/bx;Lcom/appsflyer/internal/au;Lcom/appsflyer/internal/cd;Lcom/appsflyer/internal/cb;Lcom/appsflyer/internal/ba;Lcom/appsflyer/internal/ce;Ljava/lang/String;)V
    .locals 3

    .line 1
    sget-object v0, Lcom/appsflyer/internal/bo;->AFInAppEventParameterName:Lcom/appsflyer/internal/bo;

    const/4 v1, 0x0

    new-array v1, v1, [Lcom/appsflyer/internal/bo;

    const-string v2, "UpdateRemoteConfiguration"

    invoke-direct {p0, v0, v1, v2}, Lcom/appsflyer/internal/bq;-><init>(Lcom/appsflyer/internal/bo;[Lcom/appsflyer/internal/bo;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/appsflyer/internal/bu;->values:Lcom/appsflyer/internal/ca;

    .line 3
    iput-object p1, p0, Lcom/appsflyer/internal/bu;->AFInAppEventParameterName:Lcom/appsflyer/internal/bx;

    .line 4
    iput-object p2, p0, Lcom/appsflyer/internal/bu;->AFKeystoreWrapper:Lcom/appsflyer/internal/au;

    .line 5
    iput-object p3, p0, Lcom/appsflyer/internal/bu;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 6
    iput-object p4, p0, Lcom/appsflyer/internal/bu;->afDebugLog:Lcom/appsflyer/internal/cb;

    .line 7
    iput-object p5, p0, Lcom/appsflyer/internal/bu;->AFLogger:Lcom/appsflyer/internal/ba;

    .line 8
    iput-object p6, p0, Lcom/appsflyer/internal/bu;->afInfoLog:Lcom/appsflyer/internal/ce;

    .line 9
    iput-object p7, p0, Lcom/appsflyer/internal/bu;->afErrorLog:Ljava/lang/String;

    return-void
.end method

.method private afRDLog()Lcom/appsflyer/internal/ca;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/io/InterruptedIOException;
        }
    .end annotation

    move-object/from16 v9, p0

    const-string v0, " seconds"

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    .line 2
    iget-object v1, v9, Lcom/appsflyer/internal/bu;->afErrorLog:Ljava/lang/String;

    .line 3
    iget-object v2, v9, Lcom/appsflyer/internal/bu;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 4
    iget-object v2, v2, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    const/4 v3, 0x2

    const-string v4, "CFG: Dev key is not set, SDK is not started."

    if-eqz v2, :cond_2

    .line 5
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_0

    goto :goto_0

    :cond_0
    if-nez v1, :cond_1

    const-string v1, "CFG: Can\'t create CDN token, domain or version is not provided."

    .line 6
    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const/4 v5, 0x3

    new-array v5, v5, [Ljava/lang/String;

    const/4 v6, 0x0

    const-string v7, "appsflyersdk.com"

    aput-object v7, v5, v6

    const/4 v6, 0x1

    aput-object v1, v5, v6

    .line 7
    iget-object v1, v9, Lcom/appsflyer/internal/bu;->AFKeystoreWrapper:Lcom/appsflyer/internal/au;

    .line 8
    iget-object v1, v1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 9
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 10
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    aput-object v1, v5, v3

    .line 11
    invoke-static {v5}, Lcom/appsflyer/internal/ai;->valueOf([Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 12
    invoke-static {v1, v2}, Lcom/appsflyer/internal/ai;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object v13, v1

    goto :goto_2

    .line 13
    :cond_2
    :goto_0
    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    :goto_1
    const/4 v13, 0x0

    :goto_2
    if-nez v13, :cond_3

    const-string v0, "CFG: can\'t create CDN token, skipping fetch config"

    .line 14
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    .line 15
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    return-object v0

    .line 16
    :cond_3
    :try_start_0
    iget-object v1, v9, Lcom/appsflyer/internal/bu;->afInfoLog:Lcom/appsflyer/internal/ce;

    invoke-virtual {v1}, Lcom/appsflyer/internal/ce;->AFInAppEventType()Z

    move-result v1

    if-eqz v1, :cond_8

    const-string v1, "CFG: Cached config is expired, updating..."

    .line 17
    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 18
    iget-object v1, v9, Lcom/appsflyer/internal/bu;->afInfoLog:Lcom/appsflyer/internal/ce;

    invoke-virtual {v1}, Lcom/appsflyer/internal/ce;->AFInAppEventParameterName()Z

    move-result v1

    .line 19
    iget-object v2, v9, Lcom/appsflyer/internal/bu;->AFLogger:Lcom/appsflyer/internal/ba;

    const/16 v5, 0x5dc

    invoke-virtual {v2, v1, v13, v5}, Lcom/appsflyer/internal/ba;->AFInAppEventType(ZLjava/lang/String;I)Lcom/appsflyer/internal/bb;

    move-result-object v1

    invoke-virtual {v1}, Lcom/appsflyer/internal/bb;->AFInAppEventParameterName()Lcom/appsflyer/internal/bl;

    move-result-object v14

    .line 20
    invoke-virtual {v14}, Lcom/appsflyer/internal/bl;->isSuccessful()Z

    move-result v1

    if-eqz v1, :cond_7

    .line 21
    invoke-virtual {v14}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/appsflyer/internal/ae;

    const-string v2, "x-amz-meta-af-auth-v1"

    .line 22
    invoke-virtual {v14, v2}, Lcom/appsflyer/internal/bl;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 23
    iget-object v5, v9, Lcom/appsflyer/internal/bu;->AFInAppEventType:Lcom/appsflyer/internal/cd;

    .line 24
    iget-object v5, v5, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    if-eqz v5, :cond_6

    .line 25
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_4

    goto/16 :goto_3

    .line 26
    :cond_4
    iget-object v4, v9, Lcom/appsflyer/internal/bu;->AFInAppEventParameterName:Lcom/appsflyer/internal/bx;

    invoke-virtual {v4, v1, v2, v13, v5}, Lcom/appsflyer/internal/bx;->AFInAppEventType(Lcom/appsflyer/internal/ae;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/am;

    move-result-object v2

    .line 27
    invoke-virtual {v2}, Lcom/appsflyer/internal/am;->AFInAppEventType()Z

    move-result v4

    if-eqz v4, :cond_5

    .line 28
    iget-object v4, v9, Lcom/appsflyer/internal/bu;->afInfoLog:Lcom/appsflyer/internal/ce;

    invoke-virtual {v4}, Lcom/appsflyer/internal/ce;->valueOf()J

    move-result-wide v4

    .line 29
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "CFG: using max-age fallback: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    .line 30
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 31
    iget-object v8, v9, Lcom/appsflyer/internal/bu;->afDebugLog:Lcom/appsflyer/internal/cb;

    .line 32
    iget-object v15, v1, Lcom/appsflyer/internal/ae;->AFInAppEventParameterName:Ljava/lang/String;

    .line 33
    sget-object v12, Lcom/appsflyer/internal/cb;->AFInAppEventParameterName:Ljava/nio/charset/Charset;

    invoke-virtual {v15, v12}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v12

    .line 34
    invoke-static {v12, v3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v3

    .line 35
    iget-object v12, v8, Lcom/appsflyer/internal/cb;->valueOf:Lcom/appsflyer/internal/bz;

    const-string v15, "af_remote_config"

    invoke-interface {v12, v15, v3}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    iget-object v3, v8, Lcom/appsflyer/internal/cb;->valueOf:Lcom/appsflyer/internal/bz;

    const-string v12, "af_rc_timestamp"

    invoke-interface {v3, v12, v6, v7}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;J)V

    .line 37
    iget-object v3, v8, Lcom/appsflyer/internal/cb;->valueOf:Lcom/appsflyer/internal/bz;

    const-string v12, "af_rc_max_age"

    invoke-interface {v3, v12, v4, v5}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;J)V

    .line 38
    iput-object v1, v8, Lcom/appsflyer/internal/cb;->AFInAppEventType:Lcom/appsflyer/internal/ae;

    .line 39
    iput-wide v6, v8, Lcom/appsflyer/internal/cb;->values:J

    .line 40
    iput-wide v4, v8, Lcom/appsflyer/internal/cb;->AFKeystoreWrapper:J

    .line 41
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "CFG: Config successfully updated, timeToLive: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 42
    iget-object v7, v2, Lcom/appsflyer/internal/am;->AFKeystoreWrapper:Lcom/appsflyer/internal/da;

    .line 43
    invoke-virtual {v14}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/appsflyer/internal/ae;

    const/4 v8, 0x0

    move-object/from16 v1, p0

    move-object v2, v13

    move-wide v3, v10

    move-object v5, v14

    .line 44
    invoke-direct/range {v1 .. v8}, Lcom/appsflyer/internal/bu;->valueOf(Ljava/lang/String;JLcom/appsflyer/internal/bl;Lcom/appsflyer/internal/ae;Lcom/appsflyer/internal/da;Ljava/lang/Throwable;)V

    .line 45
    sget-object v0, Lcom/appsflyer/internal/ca;->AFInAppEventParameterName:Lcom/appsflyer/internal/ca;

    return-object v0

    .line 46
    :cond_5
    iget-object v7, v2, Lcom/appsflyer/internal/am;->AFKeystoreWrapper:Lcom/appsflyer/internal/da;

    .line 47
    invoke-virtual {v14}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/appsflyer/internal/ae;

    const/4 v8, 0x0

    move-object/from16 v1, p0

    move-object v2, v13

    move-wide v3, v10

    move-object v5, v14

    .line 48
    invoke-direct/range {v1 .. v8}, Lcom/appsflyer/internal/bu;->valueOf(Ljava/lang/String;JLcom/appsflyer/internal/bl;Lcom/appsflyer/internal/ae;Lcom/appsflyer/internal/da;Ljava/lang/Throwable;)V

    const-string v0, "CFG: fetched config is not valid (MITM?) refuse to use it."

    .line 49
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    .line 50
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    return-object v0

    .line 51
    :cond_6
    :goto_3
    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    .line 52
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    return-object v0

    :cond_7
    const/4 v7, 0x0

    .line 53
    invoke-virtual {v14}, Lcom/appsflyer/internal/bl;->getBody()Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Lcom/appsflyer/internal/ae;

    const/4 v8, 0x0

    move-object/from16 v1, p0

    move-object v2, v13

    move-wide v3, v10

    move-object v5, v14

    .line 54
    invoke-direct/range {v1 .. v8}, Lcom/appsflyer/internal/bu;->valueOf(Ljava/lang/String;JLcom/appsflyer/internal/bl;Lcom/appsflyer/internal/ae;Lcom/appsflyer/internal/da;Ljava/lang/Throwable;)V

    .line 55
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "CFG: failed to fetch remote config from CDN with status code: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14}, Lcom/appsflyer/internal/bl;->getStatusCode()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    .line 56
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    return-object v0

    :cond_8
    const-string v0, "CFG: active config is valid, skipping fetch"

    .line 57
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 58
    sget-object v0, Lcom/appsflyer/internal/ca;->valueOf:Lcom/appsflyer/internal/ca;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    .line 59
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "CFG: failed to update remote config: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v1, p0

    move-object v2, v13

    move-wide v3, v10

    move-object v8, v0

    .line 60
    invoke-direct/range {v1 .. v8}, Lcom/appsflyer/internal/bu;->valueOf(Ljava/lang/String;JLcom/appsflyer/internal/bl;Lcom/appsflyer/internal/ae;Lcom/appsflyer/internal/da;Ljava/lang/Throwable;)V

    .line 61
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    instance-of v1, v1, Ljava/lang/InterruptedException;

    if-nez v1, :cond_9

    .line 62
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    return-object v0

    .line 63
    :cond_9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    check-cast v0, Ljava/lang/InterruptedException;

    throw v0

    :catch_0
    move-exception v0

    .line 64
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "CFG: failed to fetch remote config: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    instance-of v1, v0, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    if-eqz v1, :cond_a

    .line 66
    move-object v1, v0

    check-cast v1, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;

    invoke-virtual {v1}, Lcom/appsflyer/internal/components/network/http/exceptions/ParsingException;->getRawResponse()Lcom/appsflyer/internal/bl;

    move-result-object v1

    move-object v5, v1

    goto :goto_4

    :cond_a
    const/4 v5, 0x0

    :goto_4
    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v1, p0

    move-object v2, v13

    move-wide v3, v10

    move-object v8, v0

    .line 67
    invoke-direct/range {v1 .. v8}, Lcom/appsflyer/internal/bu;->valueOf(Ljava/lang/String;JLcom/appsflyer/internal/bl;Lcom/appsflyer/internal/ae;Lcom/appsflyer/internal/da;Ljava/lang/Throwable;)V

    .line 68
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    instance-of v1, v1, Ljava/io/InterruptedIOException;

    if-nez v1, :cond_b

    .line 69
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    return-object v0

    .line 70
    :cond_b
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    check-cast v0, Ljava/io/InterruptedIOException;

    throw v0
.end method

.method private valueOf(Ljava/lang/String;JLcom/appsflyer/internal/bl;Lcom/appsflyer/internal/ae;Lcom/appsflyer/internal/da;Ljava/lang/Throwable;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Lcom/appsflyer/internal/bl<",
            "*>;",
            "Lcom/appsflyer/internal/ae;",
            "Lcom/appsflyer/internal/da;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    move-object/from16 v0, p4

    move-object/from16 v1, p5

    move-object/from16 v2, p7

    if-eqz v0, :cond_0

    .line 1
    iget-object v3, v0, Lcom/appsflyer/internal/bl;->AFKeystoreWrapper:Lcom/appsflyer/internal/be;

    .line 2
    iget-wide v3, v3, Lcom/appsflyer/internal/be;->AFInAppEventParameterName:J

    .line 3
    invoke-virtual/range {p4 .. p4}, Lcom/appsflyer/internal/bl;->getStatusCode()I

    move-result v0

    move v12, v0

    goto :goto_0

    :cond_0
    const-wide/16 v3, 0x0

    const/4 v0, 0x0

    const/4 v12, 0x0

    .line 4
    :goto_0
    instance-of v0, v2, Lcom/appsflyer/internal/components/network/http/exceptions/HttpException;

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual/range {p7 .. p7}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    .line 6
    check-cast v2, Lcom/appsflyer/internal/components/network/http/exceptions/HttpException;

    invoke-virtual {v2}, Lcom/appsflyer/internal/components/network/http/exceptions/HttpException;->getMetrics()Lcom/appsflyer/internal/be;

    move-result-object v2

    iget-wide v2, v2, Lcom/appsflyer/internal/be;->AFInAppEventParameterName:J

    move-object v14, v0

    move-wide v8, v2

    goto :goto_1

    :cond_1
    move-object v14, v2

    move-wide v8, v3

    :goto_1
    if-eqz v1, :cond_2

    .line 7
    iget-object v0, v1, Lcom/appsflyer/internal/ae;->valueOf:Ljava/lang/String;

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    :goto_2
    move-object v6, v0

    .line 8
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long v10, v0, p2

    .line 9
    new-instance v0, Lcom/appsflyer/internal/ak;

    move-object v5, v0

    move-object/from16 v7, p1

    move-object/from16 v13, p6

    invoke-direct/range {v5 .. v14}, Lcom/appsflyer/internal/ak;-><init>(Ljava/lang/String;Ljava/lang/String;JJILcom/appsflyer/internal/da;Ljava/lang/Throwable;)V

    move-object v1, p0

    iput-object v0, v1, Lcom/appsflyer/internal/bu;->valueOf:Lcom/appsflyer/internal/ak;

    return-void
.end method


# virtual methods
.method public final AFInAppEventParameterName()Lcom/appsflyer/internal/bj;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-direct {p0}, Lcom/appsflyer/internal/bu;->afRDLog()Lcom/appsflyer/internal/ca;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/bu;->values:Lcom/appsflyer/internal/ca;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/InterruptedIOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    sget-object v1, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    if-ne v0, v1, :cond_0

    .line 3
    sget-object v0, Lcom/appsflyer/internal/bj;->AFInAppEventParameterName:Lcom/appsflyer/internal/bj;

    return-object v0

    .line 4
    :cond_0
    sget-object v0, Lcom/appsflyer/internal/bj;->valueOf:Lcom/appsflyer/internal/bj;

    return-object v0

    .line 5
    :catch_0
    sget-object v0, Lcom/appsflyer/internal/ca;->values:Lcom/appsflyer/internal/ca;

    iput-object v0, p0, Lcom/appsflyer/internal/bu;->values:Lcom/appsflyer/internal/ca;

    .line 6
    sget-object v0, Lcom/appsflyer/internal/bj;->values:Lcom/appsflyer/internal/bj;

    return-object v0
.end method
