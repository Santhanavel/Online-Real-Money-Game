.class public Lcom/amazon/apay/hardened/worker/RecordPublishWorker;
.super Landroidx/work/Worker;
.source "SourceFile"


# instance fields
.field public a:Lc1/c;

.field public b:Ljava/lang/String;

.field public c:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/work/Worker;-><init>(Landroid/content/Context;Landroidx/work/WorkerParameters;)V

    .line 2
    new-instance v0, Lc1/c;

    const-string v1, "APAY_RECORDS"

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-direct {v0, p1}, Lc1/c;-><init>(Landroid/content/SharedPreferences;)V

    iput-object v0, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    .line 3
    invoke-virtual {p2}, Landroidx/work/WorkerParameters;->d()Landroidx/work/d;

    move-result-object p1

    const-string v0, "STACK_TRACE"

    .line 4
    invoke-virtual {p1, v0}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->b:Ljava/lang/String;

    .line 5
    invoke-virtual {p2}, Landroidx/work/WorkerParameters;->d()Landroidx/work/d;

    move-result-object p1

    const-string p2, "UNCAUGHT_EXCEPTION"

    .line 6
    invoke-virtual {p1, p2, v2}, Landroidx/work/d;->i(Ljava/lang/String;Z)Z

    move-result p1

    iput-boolean p1, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->c:Z

    return-void
.end method


# virtual methods
.method public final a(Lorg/json/JSONObject;)Lt1/a;
    .locals 4

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v2, "yyyyMMdd\'T\'HHmmss\'Z\'"

    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    const-string v2, "UTC"

    .line 3
    invoke-static {v2}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/SimpleDateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 4
    iget-object v2, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    const-string v3, "clientId"

    invoke-virtual {v2, v3}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "x-amz-client-id"

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "x-amz-source"

    const-string v3, "Android"

    .line 5
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x1

    .line 6
    invoke-static {v2}, Lu1/b;->a(Z)Ljava/lang/String;

    move-result-object v2

    const-string v3, "x-amz-user-ip"

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "x-amz-user-agent"

    const-string v3, "Android/H.1.0.3"

    .line 7
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "x-amz-algorithm"

    const-string v3, "AWS4-HMAC-SHA384"

    .line 8
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "x-amz-expires"

    const-string v3, "900"

    .line 9
    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/SimpleDateFormat;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "x-amz-date"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    new-instance v1, Lt1/a;

    invoke-direct {v1}, Lt1/a;-><init>()V

    const-string v2, "POST"

    .line 12
    iput-object v2, v1, Lt1/a;->a:Ljava/lang/String;

    const-string v2, "amazonpay.amazon.in"

    .line 13
    iput-object v2, v1, Lt1/a;->b:Ljava/lang/String;

    const-string v2, "/v2/sdk/records"

    .line 14
    iput-object v2, v1, Lt1/a;->c:Ljava/lang/String;

    .line 15
    iput-object v0, v1, Lt1/a;->d:Ljava/util/Map;

    .line 16
    iput-object p1, v1, Lt1/a;->e:Lorg/json/JSONObject;

    return-object v1
.end method

.method public final c()Lorg/json/JSONObject;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 2
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 3
    new-instance v2, Lorg/json/JSONArray;

    iget-object v3, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    const-string v4, "events"

    invoke-virtual {v3, v4}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 4
    iget-object v2, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    const-string v3, "operationId"

    invoke-virtual {v2, v3}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "id"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 5
    iget-object v2, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    const-string v4, "operation"

    invoke-virtual {v2, v4}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v5, "name"

    invoke-virtual {v1, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 6
    invoke-virtual {v0, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 7
    iget-object v1, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    const-string v2, "clientId"

    invoke-virtual {v1, v2}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "merchantId"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 8
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 9
    iget-object v2, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    const-string v4, "appId"

    invoke-virtual {v2, v4}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 10
    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const-string v4, "brand"

    invoke-virtual {v1, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 11
    sget-object v2, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    const-string v4, "device"

    invoke-virtual {v1, v4, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 12
    sget-object v2, Landroid/os/Build;->ID:Ljava/lang/String;

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "kuberSdkVersion"

    const-string v3, "H.1.0.3"

    .line 13
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 14
    iget-object v2, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    const-string v3, "amazonShoppingIndiaAppVersion"

    invoke-virtual {v2, v3}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "mShopAppVersion"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 15
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v3, "model"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 16
    sget-object v2, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    const-string v3, "product"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 17
    sget-object v2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v3, "releaseVersion"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 18
    sget-object v2, Landroid/os/Build$VERSION;->SDK:Ljava/lang/String;

    const-string v3, "sdkVersion"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v2, "fingerprintInfo"

    .line 19
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 20
    iget-object v1, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->b:Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    iget-object v1, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->b:Ljava/lang/String;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "error"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 21
    iget-boolean v1, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->c:Z

    const-string v2, "isCrashLog"

    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    const-string v2, "Payload: %s"

    .line 22
    invoke-static {v2, v1}, Ltimber/log/Timber;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v0
.end method

.method public doWork()Landroidx/work/ListenableWorker$a;
    .locals 9

    const-string v0, "Failed to publish records. Clearing all records..."

    const/4 v1, 0x0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->c()Lorg/json/JSONObject;

    move-result-object v2

    .line 2
    invoke-virtual {p0, v2}, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a(Lorg/json/JSONObject;)Lt1/a;

    move-result-object v3

    const-string v4, "ZVFaSkpzenM4SXEyTlVuSjhsakRvSXYwWkdock5VcUNkdnplYkJGWQ"

    .line 3
    invoke-static {v4, v3}, Lu1/a;->a(Ljava/lang/String;Lt1/a;)Ljava/lang/String;

    move-result-object v4

    .line 4
    iget-object v5, v3, Lt1/a;->d:Ljava/util/Map;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v6, "Authorization"

    .line 5
    :try_start_1
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "AMZ QXMAIU6QMPRBNQPL:"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    const-string v4, "https://amazonpay.amazon.in/v2/postRecords"

    .line 6
    :try_start_2
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    .line 7
    iget-object v3, v3, Lt1/a;->d:Ljava/util/Map;

    .line 8
    invoke-static {v4, v2, v3}, Lu1/c;->i(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Landroid/os/Message;

    move-result-object v2

    .line 9
    invoke-virtual {v2}, Landroid/os/Message;->getData()Landroid/os/Bundle;

    move-result-object v2

    const-string v3, "responseCode"

    .line 10
    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v2

    const/16 v3, 0xc8

    if-eq v2, v3, :cond_0

    new-array v2, v1, [Ljava/lang/Object;

    .line 11
    invoke-static {v0, v2}, Ltimber/log/Timber;->e(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 12
    iget-object v2, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    invoke-virtual {v2}, Lc1/c;->b()V

    .line 13
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    return-object v0

    .line 14
    :cond_0
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object v0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    return-object v0

    :catch_0
    new-array v1, v1, [Ljava/lang/Object;

    .line 15
    invoke-static {v0, v1}, Ltimber/log/Timber;->e(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 16
    iget-object v0, p0, Lcom/amazon/apay/hardened/worker/RecordPublishWorker;->a:Lc1/c;

    invoke-virtual {v0}, Lc1/c;->b()V

    .line 17
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object v0

    return-object v0
.end method
