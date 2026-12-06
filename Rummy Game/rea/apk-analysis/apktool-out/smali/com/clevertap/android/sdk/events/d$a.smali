.class Lcom/clevertap/android/sdk/events/d$a;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V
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
.field final synthetic a:Lcom/clevertap/android/sdk/events/EventGroup;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Lcom/clevertap/android/sdk/events/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/events/d;Lcom/clevertap/android/sdk/events/EventGroup;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$a;->c:Lcom/clevertap/android/sdk/events/d;

    iput-object p2, p0, Lcom/clevertap/android/sdk/events/d$a;->a:Lcom/clevertap/android/sdk/events/EventGroup;

    iput-object p3, p0, Lcom/clevertap/android/sdk/events/d$a;->b:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$a;->a:Lcom/clevertap/android/sdk/events/EventGroup;

    sget-object v1, Lcom/clevertap/android/sdk/events/EventGroup;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/events/EventGroup;

    if-ne v0, v1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$a;->c:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->h(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$a;->c:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Pushing Notification Viewed event onto queue flush sync"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$a;->c:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->h(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$a;->c:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v1}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Pushing event onto queue flush sync"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$a;->c:Lcom/clevertap/android/sdk/events/d;

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$a;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$a;->a:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/events/d;->c(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    const/4 v0, 0x0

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/d$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
