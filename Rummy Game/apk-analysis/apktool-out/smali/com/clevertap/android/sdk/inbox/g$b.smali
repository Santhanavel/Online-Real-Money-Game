.class Lcom/clevertap/android/sdk/inbox/g$b;
.super Ljava/lang/Object;
.source "CTInboxController.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inbox/g;->m(Lcom/clevertap/android/sdk/inbox/i;)V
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
.field final synthetic a:Lcom/clevertap/android/sdk/inbox/i;

.field final synthetic b:Lcom/clevertap/android/sdk/inbox/g;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inbox/g;Lcom/clevertap/android/sdk/inbox/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inbox/g$b;->b:Lcom/clevertap/android/sdk/inbox/g;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inbox/g$b;->a:Lcom/clevertap/android/sdk/inbox/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inbox/g$b;->b:Lcom/clevertap/android/sdk/inbox/g;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inbox/g;->c(Lcom/clevertap/android/sdk/inbox/g;)Lcom/clevertap/android/sdk/j;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/inbox/g$b;->b:Lcom/clevertap/android/sdk/inbox/g;

    iget-object v2, p0, Lcom/clevertap/android/sdk/inbox/g$b;->a:Lcom/clevertap/android/sdk/inbox/i;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inbox/i;->f()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/inbox/g;->b(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/inbox/g$b;->b:Lcom/clevertap/android/sdk/inbox/g;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inbox/g;->d(Lcom/clevertap/android/sdk/inbox/g;)Lcom/clevertap/android/sdk/d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/d;->b()V

    .line 4
    :cond_0
    monitor-exit v0

    const/4 v0, 0x0

    return-object v0

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/inbox/g$b;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
