.class final Lin/juspay/hypersdk/core/LogSessioniser$1;
.super Ljava/util/TimerTask;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lin/juspay/hypersdk/core/LogSessioniser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$000()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$100()Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$200()Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    :try_start_0
    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$200()Lorg/json/JSONObject;

    move-result-object v3

    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    invoke-static {v2}, Lin/juspay/hypersdk/core/LogPusher;->addLogLines(Lorg/json/JSONArray;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    nop

    goto :goto_1

    :cond_1
    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$300()Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    move-result-object v1

    invoke-virtual {v1}, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->clear()V

    :cond_2
    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$400()Lorg/json/JSONObject;

    move-result-object v1

    monitor-enter v1

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$400()Lorg/json/JSONObject;

    move-result-object v2

    invoke-static {v2}, Lin/juspay/hypersdk/core/LogSessioniser;->access$202(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    invoke-static {v2}, Lin/juspay/hypersdk/core/LogSessioniser;->access$402(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    goto :goto_2

    :cond_3
    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$500()Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    move-result-object v2

    invoke-virtual {v2}, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->clear()V

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$500()Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    move-result-object v2

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$400()Lorg/json/JSONObject;

    move-result-object v3

    invoke-static {v2, v3}, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->access$600(Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;Lorg/json/JSONObject;)V

    :goto_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$300()Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;

    move-result-object v0

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$200()Lorg/json/JSONObject;

    move-result-object v1

    invoke-static {v0, v1}, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->access$600(Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;Lorg/json/JSONObject;)V

    :cond_4
    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$004()I

    invoke-static {}, Lin/juspay/hypersdk/core/LogSessioniser;->access$000()I

    move-result v0

    rem-int/lit8 v0, v0, 0x5

    invoke-static {v0}, Lin/juspay/hypersdk/core/LogSessioniser;->access$002(I)I

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method
