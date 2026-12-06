.class Lcom/clevertap/android/sdk/m0/f$a;
.super Ljava/lang/Object;
.source "LoginController.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/m0/f;->u(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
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
.field final synthetic a:Ljava/util/Map;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:Lcom/clevertap/android/sdk/m0/f;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/m0/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    iput-object p2, p0, Lcom/clevertap/android/sdk/m0/f$a;->a:Ljava/util/Map;

    iput-object p3, p0, Lcom/clevertap/android/sdk/m0/f$a;->b:Ljava/lang/String;

    iput-object p4, p0, Lcom/clevertap/android/sdk/m0/f$a;->c:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 6

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->b(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->b(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "asyncProfileSwitchUser:[profile "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Lcom/clevertap/android/sdk/m0/f$a;->a:Ljava/util/Map;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v4, " with Cached GUID "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    iget-object v4, p0, Lcom/clevertap/android/sdk/m0/f$a;->b:Ljava/lang/String;

    if-eqz v4, :cond_0

    iget-object v4, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v4}, Lcom/clevertap/android/sdk/m0/f;->c(Lcom/clevertap/android/sdk/m0/f;)Ljava/lang/String;

    move-result-object v4

    goto :goto_0

    .line 3
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "NULL and cleverTapID "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m0/f$a;->c:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_0
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 4
    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->m(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/s;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/s;->O(Z)V

    .line 6
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->n(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v1

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/pushnotification/k;->B(Z)V

    .line 7
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->p(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/events/a;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->o(Lcom/clevertap/android/sdk/m0/f;)Landroid/content/Context;

    move-result-object v2

    sget-object v3, Lcom/clevertap/android/sdk/events/EventGroup;->REGULAR:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/events/a;->c(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    .line 8
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->p(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/events/a;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->o(Lcom/clevertap/android/sdk/m0/f;)Landroid/content/Context;

    move-result-object v2

    sget-object v3, Lcom/clevertap/android/sdk/events/EventGroup;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/events/a;->c(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->q(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/db/a;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->o(Lcom/clevertap/android/sdk/m0/f;)Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/db/a;->a(Landroid/content/Context;)V

    .line 10
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->r(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/b0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/b0;->m()V

    const/4 v1, 0x1

    .line 11
    invoke-static {v1}, Lcom/clevertap/android/sdk/s;->F(I)V

    .line 12
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->s(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/f0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/f0;->c()V

    .line 13
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->b:Ljava/lang/String;

    if-eqz v2, :cond_1

    .line 14
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->t(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/u;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f$a;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/u;->k(Ljava/lang/String;)V

    .line 15
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->d(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/d;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f$a;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/d;->n(Ljava/lang/String;)V

    goto :goto_1

    .line 16
    :cond_1
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->b(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->j()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 17
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->t(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/u;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f$a;->c:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/u;->j(Ljava/lang/String;)V

    goto :goto_1

    .line 18
    :cond_2
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->t(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/u;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/u;->i()V

    .line 19
    :goto_1
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->d(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/d;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v3}, Lcom/clevertap/android/sdk/m0/f;->t(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/u;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/d;->n(Ljava/lang/String;)V

    .line 20
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->t(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/u;

    move-result-object v2

    .line 21
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/u;->a0()V

    .line 22
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->e(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/AnalyticsManager;->A()V

    .line 23
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->a:Ljava/util/Map;

    if-eqz v2, :cond_3

    .line 24
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->e(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f$a;->a:Ljava/util/Map;

    invoke-virtual {v2, v3}, Lcom/clevertap/android/sdk/AnalyticsManager;->Q(Ljava/util/Map;)V

    .line 25
    :cond_3
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->n(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v2

    invoke-virtual {v2, v1}, Lcom/clevertap/android/sdk/pushnotification/k;->B(Z)V

    .line 26
    invoke-static {}, Lcom/clevertap/android/sdk/m0/f;->f()Ljava/lang/Object;

    move-result-object v1

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 27
    :try_start_1
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2, v0}, Lcom/clevertap/android/sdk/m0/f;->g(Lcom/clevertap/android/sdk/m0/f;Ljava/lang/String;)Ljava/lang/String;

    .line 28
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    :try_start_2
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->h(Lcom/clevertap/android/sdk/m0/f;)V

    .line 30
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->i(Lcom/clevertap/android/sdk/m0/f;)V

    .line 31
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->j(Lcom/clevertap/android/sdk/m0/f;)V

    .line 32
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/m0/f;->x()V

    .line 33
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->k(Lcom/clevertap/android/sdk/m0/f;)V

    .line 34
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/f;->l(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->t(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/u;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/x;->e(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :catchall_0
    move-exception v2

    .line 35
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v1

    .line 36
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v2}, Lcom/clevertap/android/sdk/m0/f;->b(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f$a;->d:Lcom/clevertap/android/sdk/m0/f;

    invoke-static {v3}, Lcom/clevertap/android/sdk/m0/f;->b(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/n;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Reset Profile error"

    invoke-virtual {v2, v3, v4, v1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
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
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/m0/f$a;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method
