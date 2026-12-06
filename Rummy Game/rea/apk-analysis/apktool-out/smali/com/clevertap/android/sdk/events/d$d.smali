.class Lcom/clevertap/android/sdk/events/d$d;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d;->f(Landroid/content/Context;Lorg/json/JSONObject;I)Ljava/util/concurrent/Future;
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
.field final synthetic a:Lorg/json/JSONObject;

.field final synthetic b:I

.field final synthetic c:Landroid/content/Context;

.field final synthetic d:Lcom/clevertap/android/sdk/events/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/events/d;Lorg/json/JSONObject;ILandroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    iput-object p2, p0, Lcom/clevertap/android/sdk/events/d$d;->a:Lorg/json/JSONObject;

    iput p3, p0, Lcom/clevertap/android/sdk/events/d$d;->b:I

    iput-object p4, p0, Lcom/clevertap/android/sdk/events/d$d;->c:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->j(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/events/c;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$d;->a:Lorg/json/JSONObject;

    iget v2, p0, Lcom/clevertap/android/sdk/events/d$d;->b:I

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/events/c;->c(Lorg/json/JSONObject;I)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->j(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/events/c;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$d;->a:Lorg/json/JSONObject;

    iget v3, p0, Lcom/clevertap/android/sdk/events/d$d;->b:I

    invoke-virtual {v0, v2, v3}, Lcom/clevertap/android/sdk/events/c;->b(Lorg/json/JSONObject;I)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v2}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "App Launched not yet processed, re-queuing event "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Lcom/clevertap/android/sdk/events/d$d;->a:Lorg/json/JSONObject;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, "after 2s"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->l(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/task/e;

    move-result-object v0

    new-instance v2, Lcom/clevertap/android/sdk/events/d$d$a;

    invoke-direct {v2, p0}, Lcom/clevertap/android/sdk/events/d$d$a;-><init>(Lcom/clevertap/android/sdk/events/d$d;)V

    const-wide/16 v3, 0x7d0

    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    .line 5
    :cond_1
    iget v0, p0, Lcom/clevertap/android/sdk/events/d$d;->b:I

    const/4 v2, 0x7

    if-ne v0, v2, :cond_2

    .line 6
    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    iget-object v3, p0, Lcom/clevertap/android/sdk/events/d$d;->c:Landroid/content/Context;

    iget-object v4, p0, Lcom/clevertap/android/sdk/events/d$d;->a:Lorg/json/JSONObject;

    invoke-virtual {v2, v3, v4, v0}, Lcom/clevertap/android/sdk/events/d;->m(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto :goto_0

    .line 7
    :cond_2
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->k(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/f0;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$d;->c:Landroid/content/Context;

    invoke-virtual {v0, v2}, Lcom/clevertap/android/sdk/f0;->e(Landroid/content/Context;)V

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/events/d;->e()V

    .line 9
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$d;->c:Landroid/content/Context;

    iget-object v3, p0, Lcom/clevertap/android/sdk/events/d$d;->a:Lorg/json/JSONObject;

    iget v4, p0, Lcom/clevertap/android/sdk/events/d$d;->b:I

    invoke-virtual {v0, v2, v3, v4}, Lcom/clevertap/android/sdk/events/d;->m(Landroid/content/Context;Lorg/json/JSONObject;I)V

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/d$d;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
