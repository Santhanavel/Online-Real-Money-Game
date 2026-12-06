.class Lcom/clevertap/android/sdk/pushnotification/k$a;
.super Ljava/lang/Object;
.source "PushProviders.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/pushnotification/k;->b(Landroid/content/Context;Landroid/os/Bundle;I)V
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
.field final synthetic a:Landroid/os/Bundle;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:I

.field final synthetic d:Lcom/clevertap/android/sdk/pushnotification/k;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/pushnotification/k;Landroid/os/Bundle;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    iput-object p2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    iput-object p3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->b:Landroid/content/Context;

    iput p4, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 6

    const-string v0, "wzrk_pid"

    const/4 v1, 0x0

    .line 1
    :try_start_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    const-string v3, "extras_from"

    invoke-virtual {v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    const-string v3, "PTReceiver"

    .line 2
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    .line 3
    :cond_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v2}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    .line 4
    invoke-static {v3}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Handling notification: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    invoke-virtual {v5}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    invoke-virtual {v2, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 6
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v2}, Lcom/clevertap/android/sdk/pushnotification/k;->d(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/db/a;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->b:Landroid/content/Context;

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/db/a;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    .line 7
    invoke-virtual {v3, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/clevertap/android/sdk/db/DBAdapter;->x(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v2}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Push Notification already rendered, not showing again"

    invoke-virtual {v0, v2, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 9
    :cond_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->j(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/pushnotification/f;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    .line 10
    invoke-interface {v0, v2}, Lcom/clevertap/android/sdk/pushnotification/f;->g(Landroid/os/Bundle;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v2, ""

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    move-object v0, v2

    .line 11
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    .line 12
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    .line 13
    invoke-static {v3}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Push notification message is empty, not rendering"

    invoke-virtual {v0, v3, v4}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->d(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/db/a;

    move-result-object v0

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->b:Landroid/content/Context;

    invoke-virtual {v0, v3}, Lcom/clevertap/android/sdk/db/a;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/db/DBAdapter;->L()V

    .line 16
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    const-string v3, "pf"

    invoke-virtual {v0, v3, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 17
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_3

    .line 18
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->b:Landroid/content/Context;

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v2, v3, v0}, Lcom/clevertap/android/sdk/pushnotification/k;->c0(Landroid/content/Context;I)V

    :cond_3
    return-object v1

    .line 19
    :cond_4
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v0}, Lcom/clevertap/android/sdk/pushnotification/k;->j(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/pushnotification/f;

    move-result-object v0

    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->b:Landroid/content/Context;

    invoke-interface {v0, v2, v3}, Lcom/clevertap/android/sdk/pushnotification/f;->e(Landroid/os/Bundle;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->b:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->name:Ljava/lang/String;

    .line 21
    :cond_5
    iget-object v0, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->b:Landroid/content/Context;

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->a:Landroid/os/Bundle;

    iget v4, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->c:I

    invoke-static {v0, v2, v3, v4}, Lcom/clevertap/android/sdk/pushnotification/k;->k(Lcom/clevertap/android/sdk/pushnotification/k;Landroid/content/Context;Landroid/os/Bundle;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 22
    iget-object v2, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    invoke-static {v2}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/pushnotification/k$a;->d:Lcom/clevertap/android/sdk/pushnotification/k;

    .line 23
    invoke-static {v3}, Lcom/clevertap/android/sdk/pushnotification/k;->c(Lcom/clevertap/android/sdk/pushnotification/k;)Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Couldn\'t render notification: "

    invoke-virtual {v2, v3, v4, v0}, Lcom/clevertap/android/sdk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/pushnotification/k$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
