.class Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lin/juspay/hypersdk/core/LogSessioniser;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "QueueFileHolder"
.end annotation


# instance fields
.field fileName:Ljava/lang/String;

.field iterable:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "Lorg/json/JSONObject;",
            ">;"
        }
    .end annotation
.end field

.field private queueFile:Lin/juspay/square/a/a;


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 8

    const-string v0, "action"

    const-string v1, "log_sessioniser"

    const-string v2, "system"

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->fileName:Ljava/lang/String;

    invoke-static {}, Lin/juspay/hypersdk/core/JuspayCoreLib;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    if-nez v3, :cond_0

    return-void

    :cond_0
    new-instance v4, Ljava/io/File;

    invoke-virtual {v3}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v3

    invoke-direct {v4, v3, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    const/4 v3, 0x0

    :cond_1
    add-int/lit8 v3, v3, 0x1

    :try_start_0
    new-instance v5, Lin/juspay/square/a/a$a;

    invoke-direct {v5, v4}, Lin/juspay/square/a/a$a;-><init>(Ljava/io/File;)V

    invoke-virtual {v5}, Lin/juspay/square/a/a$a;->a()Lin/juspay/square/a/a;

    move-result-object v5

    iput-object v5, p0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->queueFile:Lin/juspay/square/a/a;

    new-instance v6, Lin/juspay/hypersdk/core/LogPusher$QueueFileIterableJsonWrapper;

    invoke-direct {v6, v5}, Lin/juspay/hypersdk/core/LogPusher$QueueFileIterableJsonWrapper;-><init>(Ljava/lang/Iterable;)V

    iput-object v6, p0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->iterable:Ljava/lang/Iterable;
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Exception when trying to open cached log file for : "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v0, v2, v1, v6, v5}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    move-result v5

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const-string v6, "info"

    const-string v7, "cache_file_deleted"

    invoke-static {v2, v6, v1, v7, v5}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootAction(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    goto :goto_0

    :catch_1
    move-exception v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Reached end of file while trying to read cached logs for : "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v0, v2, v1, v6, v5}, Lin/juspay/hypersdk/core/SdkTracker;->trackBootException(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_0
    iget-object v5, p0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->queueFile:Lin/juspay/square/a/a;

    if-nez v5, :cond_3

    const/4 v5, 0x2

    if-lt v3, v5, :cond_1

    :cond_3
    return-void
.end method

.method static synthetic access$600(Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;Lorg/json/JSONObject;)V
    .locals 0

    invoke-direct {p0, p1}, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->addSessionJSONAsQueue(Lorg/json/JSONObject;)V

    return-void
.end method

.method private addSessionJSONAsQueue(Lorg/json/JSONObject;)V
    .locals 5

    :try_start_0
    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    move-result v3

    if-ge v2, v3, :cond_0

    iget-object v3, p0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->queueFile:Lin/juspay/square/a/a;

    invoke-virtual {v1, v2}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v4

    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->getBytes()[B

    move-result-object v4

    invoke-virtual {v3, v4}, Lin/juspay/square/a/a;->a([B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :catch_0
    :cond_1
    return-void
.end method


# virtual methods
.method public clear()V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lin/juspay/hypersdk/core/LogSessioniser$QueueFileHolder;->queueFile:Lin/juspay/square/a/a;

    invoke-virtual {v0}, Lin/juspay/square/a/a;->c()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
