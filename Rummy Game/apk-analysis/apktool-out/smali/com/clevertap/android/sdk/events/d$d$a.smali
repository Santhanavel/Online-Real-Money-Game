.class Lcom/clevertap/android/sdk/events/d$d$a;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d$d;->a()Ljava/lang/Void;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/events/d$d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/events/d$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$d$a;->a:Lcom/clevertap/android/sdk/events/d$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d$a;->a:Lcom/clevertap/android/sdk/events/d$d;

    iget-object v0, v0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/events/d$d$a$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/events/d$d$a$a;-><init>(Lcom/clevertap/android/sdk/events/d$d$a;)V

    const-string v2, "queueEventWithDelay"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method
