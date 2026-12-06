.class Lcom/clevertap/android/sdk/events/d$b;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d;->c(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Lcom/clevertap/android/sdk/events/EventGroup;

.field final synthetic c:Lcom/clevertap/android/sdk/events/d;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/events/d;Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$b;->c:Lcom/clevertap/android/sdk/events/d;

    iput-object p2, p0, Lcom/clevertap/android/sdk/events/d$b;->a:Landroid/content/Context;

    iput-object p3, p0, Lcom/clevertap/android/sdk/events/d$b;->b:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$b;->c:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->i(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/n0/a;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$b;->a:Landroid/content/Context;

    iget-object v2, p0, Lcom/clevertap/android/sdk/events/d$b;->b:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/n0/a;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    return-void
.end method
