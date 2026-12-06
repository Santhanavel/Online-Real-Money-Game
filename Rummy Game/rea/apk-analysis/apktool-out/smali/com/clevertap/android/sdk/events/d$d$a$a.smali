.class Lcom/clevertap/android/sdk/events/d$d$a$a;
.super Ljava/lang/Object;
.source "EventQueueManager.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/events/d$d$a;->run()V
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
.field final synthetic a:Lcom/clevertap/android/sdk/events/d$d$a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/events/d$d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/events/d$d$a$a;->a:Lcom/clevertap/android/sdk/events/d$d$a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d$a$a;->a:Lcom/clevertap/android/sdk/events/d$d$a;

    iget-object v0, v0, Lcom/clevertap/android/sdk/events/d$d$a;->a:Lcom/clevertap/android/sdk/events/d$d;

    iget-object v0, v0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-static {v0}, Lcom/clevertap/android/sdk/events/d;->k(Lcom/clevertap/android/sdk/events/d;)Lcom/clevertap/android/sdk/f0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/events/d$d$a$a;->a:Lcom/clevertap/android/sdk/events/d$d$a;

    iget-object v1, v1, Lcom/clevertap/android/sdk/events/d$d$a;->a:Lcom/clevertap/android/sdk/events/d$d;

    iget-object v1, v1, Lcom/clevertap/android/sdk/events/d$d;->c:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/f0;->e(Landroid/content/Context;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d$a$a;->a:Lcom/clevertap/android/sdk/events/d$d$a;

    iget-object v0, v0, Lcom/clevertap/android/sdk/events/d$d$a;->a:Lcom/clevertap/android/sdk/events/d$d;

    iget-object v0, v0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/events/d;->e()V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/events/d$d$a$a;->a:Lcom/clevertap/android/sdk/events/d$d$a;

    iget-object v0, v0, Lcom/clevertap/android/sdk/events/d$d$a;->a:Lcom/clevertap/android/sdk/events/d$d;

    iget-object v1, v0, Lcom/clevertap/android/sdk/events/d$d;->d:Lcom/clevertap/android/sdk/events/d;

    iget-object v2, v0, Lcom/clevertap/android/sdk/events/d$d;->c:Landroid/content/Context;

    iget-object v3, v0, Lcom/clevertap/android/sdk/events/d$d;->a:Lorg/json/JSONObject;

    iget v0, v0, Lcom/clevertap/android/sdk/events/d$d;->b:I

    invoke-virtual {v1, v2, v3, v0}, Lcom/clevertap/android/sdk/events/d;->m(Landroid/content/Context;Lorg/json/JSONObject;I)V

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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/events/d$d$a$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
