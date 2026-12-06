.class public Lapp/notifee/core/BlockStateBroadcastReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroidx/concurrent/futures/b$a;IZLandroid/os/Bundle;)V
    .locals 1

    .line 1
    new-instance v0, Lapp/notifee/core/p;

    invoke-direct {v0, p0}, Lapp/notifee/core/p;-><init>(Landroidx/concurrent/futures/b$a;)V

    .line 2
    new-instance p0, Lapp/notifee/core/event/BlockStateEvent;

    invoke-direct {p0, p1, p3, p2, v0}, Lapp/notifee/core/event/BlockStateEvent;-><init>(ILandroid/os/Bundle;ZLapp/notifee/core/interfaces/MethodCallResult;)V

    .line 3
    invoke-static {p0}, Lc2$b/a/a/a/a/a/f;->a(Ljava/lang/Object;)V

    return-void
.end method

.method public static synthetic b(Landroidx/concurrent/futures/b$a;Ljava/lang/Exception;Ljava/lang/Void;)V
    .locals 1

    const-string p2, "BlockState"

    if-eqz p1, :cond_0

    const-string v0, "background work failed with error: "

    .line 1
    invoke-static {p2, v0, p1}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 2
    invoke-static {}, Landroidx/work/ListenableWorker$a;->a()Landroidx/work/ListenableWorker$a;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/concurrent/futures/b$a;->b(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const-string p1, "background work completed successfully"

    .line 3
    invoke-static {p2, p1}, Lapp/notifee/core/Logger;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/concurrent/futures/b$a;->b(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method

.method public static synthetic c(Landroidx/concurrent/futures/b$a;Lc2$b/a/a/a/a/a/l$a;Ljava/lang/Exception;Landroid/os/Bundle;)V
    .locals 0

    if-eqz p2, :cond_0

    const-string p1, "BlockState"

    const-string p3, "Failed getting channel or channel group bundle, received error: "

    .line 1
    invoke-static {p1, p3, p2}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 2
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/concurrent/futures/b$a;->b(Ljava/lang/Object;)Z

    goto :goto_0

    .line 3
    :cond_0
    invoke-interface {p1, p3}, Lc2$b/a/a/a/a/a/l$a;->a(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public static d(Landroidx/work/d;Landroidx/concurrent/futures/b$a;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/work/d;",
            "Landroidx/concurrent/futures/b$a<",
            "Landroidx/work/ListenableWorker$a;",
            ">;)V"
        }
    .end annotation

    const-string v0, "BlockState"

    const-string v1, "starting background work"

    .line 1
    invoke-static {v0, v1}, Lapp/notifee/core/Logger;->v(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "blocked"

    const/4 v2, 0x0

    .line 2
    invoke-virtual {p0, v1, v2}, Landroidx/work/d;->i(Ljava/lang/String;Z)Z

    move-result v1

    const-string v2, "type"

    const/4 v3, 0x4

    .line 3
    invoke-virtual {p0, v2, v3}, Landroidx/work/d;->k(Ljava/lang/String;I)I

    move-result v2

    .line 4
    new-instance v4, Lapp/notifee/core/d;

    invoke-direct {v4, p1, v2, v1}, Lapp/notifee/core/d;-><init>(Landroidx/concurrent/futures/b$a;IZ)V

    if-ne v2, v3, :cond_0

    const/4 p0, 0x0

    .line 5
    invoke-interface {v4, p0}, Lc2$b/a/a/a/a/a/l$a;->a(Ljava/lang/Object;)V

    return-void

    .line 6
    :cond_0
    new-instance v1, Lapp/notifee/core/x;

    invoke-direct {v1, p1, v4}, Lapp/notifee/core/x;-><init>(Landroidx/concurrent/futures/b$a;Lc2$b/a/a/a/a/a/l$a;)V

    const-string v3, "channelOrGroupId"

    .line 7
    invoke-virtual {p0, v3}, Landroidx/work/d;->m(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 v3, 0x5

    if-ne v2, v3, :cond_1

    .line 8
    invoke-static {}, Lapp/notifee/core/Notifee;->getInstance()Lapp/notifee/core/Notifee;

    move-result-object p1

    invoke-virtual {p1, p0, v1}, Lapp/notifee/core/Notifee;->getChannel(Ljava/lang/String;Lapp/notifee/core/interfaces/MethodCallResult;)V

    goto :goto_0

    :cond_1
    const/4 v3, 0x6

    if-ne v2, v3, :cond_2

    .line 9
    invoke-static {}, Lapp/notifee/core/Notifee;->getInstance()Lapp/notifee/core/Notifee;

    move-result-object p1

    invoke-virtual {p1, p0, v1}, Lapp/notifee/core/Notifee;->getChannelGroup(Ljava/lang/String;Lapp/notifee/core/interfaces/MethodCallResult;)V

    goto :goto_0

    :cond_2
    const-string p0, "unknown block state work type"

    .line 10
    invoke-static {v0, p0}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-static {}, Landroidx/work/ListenableWorker$a;->c()Landroidx/work/ListenableWorker$a;

    move-result-object p0

    invoke-virtual {p1, p0}, Landroidx/concurrent/futures/b$a;->b(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 9

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ge v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    .line 3
    :cond_1
    sget-object v1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    if-nez v1, :cond_2

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lc2$b/a/a/a/a/a/e;->a(Landroid/content/Context;)V

    .line 5
    :cond_2
    new-instance p1, Landroidx/work/d$a;

    invoke-direct {p1}, Landroidx/work/d$a;-><init>()V

    const-string v1, "workType"

    const-string v2, "app.notifee.core.BlockStateBroadcastReceiver.WORKER"

    .line 6
    invoke-virtual {p1, v1, v2}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    const/4 v1, -0x1

    .line 7
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v2

    const v3, 0x1af192ca

    const/4 v4, 0x2

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eq v2, v3, :cond_7

    const v3, 0x3012ffd0

    if-eq v2, v3, :cond_5

    const v3, 0x45daf6b0

    if-eq v2, v3, :cond_3

    goto :goto_0

    :cond_3
    const-string v2, "android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_0

    :cond_4
    const/4 v1, 0x2

    goto :goto_0

    :cond_5
    const-string v2, "android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_0

    :cond_6
    const/4 v1, 0x1

    goto :goto_0

    :cond_7
    const-string v2, "android.app.action.APP_BLOCK_STATE_CHANGED"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    goto :goto_0

    :cond_8
    const/4 v1, 0x0

    :goto_0
    const-string v2, "type"

    const-string v3, "BlockState"

    if-eqz v1, :cond_b

    const-string v7, "."

    const-string v8, "channelOrGroupId"

    if-eq v1, v5, :cond_a

    if-eq v1, v4, :cond_9

    const-string p1, "unknown intent action received, ignoring."

    .line 8
    invoke-static {v3, p1}, Lapp/notifee/core/Logger;->d(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_9
    const/4 v1, 0x5

    .line 9
    invoke-virtual {p1, v2, v1}, Landroidx/work/d$a;->f(Ljava/lang/String;I)Landroidx/work/d$a;

    const-string v1, "android.app.extra.NOTIFICATION_CHANNEL_ID"

    .line 10
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 11
    invoke-virtual {p1, v8, v1}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_a
    const/4 v1, 0x6

    .line 13
    invoke-virtual {p1, v2, v1}, Landroidx/work/d$a;->f(Ljava/lang/String;I)Landroidx/work/d$a;

    const-string v1, "android.app.extra.NOTIFICATION_CHANNEL_GROUP_ID"

    .line 14
    invoke-virtual {p2, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-virtual {p1, v8, v1}, Landroidx/work/d$a;->g(Ljava/lang/String;Ljava/lang/String;)Landroidx/work/d$a;

    .line 16
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_b
    const/4 v1, 0x4

    .line 17
    invoke-virtual {p1, v2, v1}, Landroidx/work/d$a;->f(Ljava/lang/String;I)Landroidx/work/d$a;

    :goto_1
    const-string v1, "android.app.extra.BLOCKED_STATE"

    .line 18
    invoke-virtual {p2, v1, v6}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result p2

    const-string v1, "blocked"

    .line 19
    invoke-virtual {p1, v1, p2}, Landroidx/work/d$a;->e(Ljava/lang/String;Z)Landroidx/work/d$a;

    .line 20
    new-instance p2, Landroidx/work/n$a;

    const-class v1, Lapp/notifee/core/Worker;

    invoke-direct {p2, v1}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x1

    .line 21
    invoke-virtual {p2, v4, v5, v1}, Landroidx/work/u$a;->f(JLjava/util/concurrent/TimeUnit;)Landroidx/work/u$a;

    move-result-object p2

    check-cast p2, Landroidx/work/n$a;

    .line 22
    invoke-virtual {p1}, Landroidx/work/d$a;->a()Landroidx/work/d;

    move-result-object p1

    invoke-virtual {p2, p1}, Landroidx/work/u$a;->g(Landroidx/work/d;)Landroidx/work/u$a;

    move-result-object p1

    check-cast p1, Landroidx/work/n$a;

    .line 23
    :try_start_0
    sget-object p2, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    .line 24
    invoke-static {p2}, Landroidx/work/t;->j(Landroid/content/Context;)Landroidx/work/t;

    move-result-object p2

    sget-object v1, Landroidx/work/ExistingWorkPolicy;->REPLACE:Landroidx/work/ExistingWorkPolicy;

    .line 25
    invoke-virtual {p1}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object p1

    check-cast p1, Landroidx/work/n;

    invoke-virtual {p2, v0, v1, p1}, Landroidx/work/t;->h(Ljava/lang/String;Landroidx/work/ExistingWorkPolicy;Landroidx/work/n;)Landroidx/work/o;
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    const-string p2, "Error while calling WorkManager.getInstance"

    .line 26
    invoke-static {v3, p2, p1}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    .line 27
    sget-object p1, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    if-nez p1, :cond_c

    const-string p1, "Application Context is null"

    .line 28
    invoke-static {v3, p1}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    :cond_c
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p2, "scheduled new background work with id "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Lapp/notifee/core/Logger;->v(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
