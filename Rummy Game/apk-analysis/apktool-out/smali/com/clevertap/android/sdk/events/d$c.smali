.class Lcom/clevertap/android/sdk/events/d$c;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d;->e()V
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
.field final synthetic a:Lcom/clevertap/android/sdk/events/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/events/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$c;->a:Lcom/clevertap/android/sdk/events/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 5

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$c;->a:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$c;->a:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v2}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Queuing daily events"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$c;->a:Lcom/clevertap/android/sdk/events/d;

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/events/d;->d(Lorg/json/JSONObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .line 3
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$c;->a:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v2}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/events/d$c;->a:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v3}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Daily profile sync failed"

    invoke-virtual {v2, v3, v4, v1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/d$c;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
