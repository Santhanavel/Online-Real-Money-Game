.class Lcom/clevertap/android/sdk/AnalyticsManager$c;
.super Ljava/lang/Object;
.source "AnalyticsManager.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/AnalyticsManager;->O(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Landroid/os/Bundle;

.field final synthetic b:Lcom/clevertap/android/sdk/AnalyticsManager;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/AnalyticsManager;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    iput-object p2, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->a:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 12

    const-string v0, "wzrk_inbox"

    const/4 v1, 0x0

    .line 1
    :try_start_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Received inbox via push payload: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->a:Landroid/os/Bundle;

    .line 2
    invoke-virtual {v3, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 3
    invoke-static {v2}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    .line 4
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 5
    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    const-string v4, "inbox_notifs"

    .line 6
    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 7
    new-instance v4, Lorg/json/JSONObject;

    iget-object v5, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->a:Landroid/os/Bundle;

    .line 8
    invoke-virtual {v5, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v0, "_id"

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    const-wide/16 v7, 0x3e8

    div-long/2addr v5, v7

    invoke-static {v5, v6}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v0, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 10
    invoke-virtual {v3, v4}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 11
    new-instance v7, Lcom/clevertap/android/sdk/o0/e;

    invoke-direct {v7}, Lcom/clevertap/android/sdk/o0/e;-><init>()V

    .line 12
    new-instance v0, Lcom/clevertap/android/sdk/o0/k;

    iget-object v3, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-static {v3}, Lcom/clevertap/android/sdk/AnalyticsManager;->q(Lcom/clevertap/android/sdk/AnalyticsManager;)Lcom/clevertap/android/sdk/n;

    move-result-object v8

    iget-object v3, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    .line 13
    invoke-static {v3}, Lcom/clevertap/android/sdk/AnalyticsManager;->t(Lcom/clevertap/android/sdk/AnalyticsManager;)Lcom/clevertap/android/sdk/j;

    move-result-object v9

    iget-object v3, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-static {v3}, Lcom/clevertap/android/sdk/AnalyticsManager;->u(Lcom/clevertap/android/sdk/AnalyticsManager;)Lcom/clevertap/android/sdk/d;

    move-result-object v10

    iget-object v3, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-static {v3}, Lcom/clevertap/android/sdk/AnalyticsManager;->r(Lcom/clevertap/android/sdk/AnalyticsManager;)Lcom/clevertap/android/sdk/r;

    move-result-object v11

    move-object v6, v0

    invoke-direct/range {v6 .. v11}, Lcom/clevertap/android/sdk/o0/k;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;)V

    .line 14
    iget-object v3, p0, Lcom/clevertap/android/sdk/AnalyticsManager$c;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-static {v3}, Lcom/clevertap/android/sdk/AnalyticsManager;->s(Lcom/clevertap/android/sdk/AnalyticsManager;)Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v0, v2, v1, v3}, Lcom/clevertap/android/sdk/o0/k;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    const-string v2, "Failed to process inbox message from push notification payload"

    .line 15
    invoke-static {v2, v0}, Lcom/clevertap/android/sdk/d0;->q(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-object v1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/AnalyticsManager$c;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
