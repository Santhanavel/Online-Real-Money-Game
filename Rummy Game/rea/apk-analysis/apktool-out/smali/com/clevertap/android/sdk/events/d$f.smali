.class Lcom/clevertap/android/sdk/events/d$f;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d;->v(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Lcom/clevertap/android/sdk/events/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/events/d;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$f;->b:Lcom/clevertap/android/sdk/events/d;

    iput-object p2, p0, Lcom/clevertap/android/sdk/events/d$f;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$f;->b:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$f;->b:Lcom/clevertap/android/sdk/events/d;

    .line 2
    invoke-static {v1}, Lcom/clevertap/android/sdk/events/d;->g(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Pushing Notification Viewed event onto queue flush async"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$f;->b:Lcom/clevertap/android/sdk/events/d;

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$f;->a:Landroid/content/Context;

    sget-object v2, Lcom/clevertap/android/sdk/events/EventGroup;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/events/d;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    return-void
.end method
