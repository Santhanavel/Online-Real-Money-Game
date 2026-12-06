.class Lcom/clevertap/android/sdk/events/d$e;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d;->w(Landroid/content/Context;)V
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
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$e;->b:Lcom/clevertap/android/sdk/events/d;

    iput-object p2, p0, Lcom/clevertap/android/sdk/events/d$e;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$e;->b:Lcom/clevertap/android/sdk/events/d;

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$e;->a:Landroid/content/Context;

    sget-object v2, Lcom/clevertap/android/sdk/events/EventGroup;->REGULAR:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/events/d;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$e;->b:Lcom/clevertap/android/sdk/events/d;

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$e;->a:Landroid/content/Context;

    sget-object v2, Lcom/clevertap/android/sdk/events/EventGroup;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/events/d;->p(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    return-void
.end method
