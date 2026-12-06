.class public Lcom/clevertap/android/sdk/m0/f;
.super Ljava/lang/Object;
.source "LoginController.java"


# static fields
.field private static final q:Ljava/lang/Object;


# instance fields
.field private a:Ljava/lang/String;

.field private final b:Lcom/clevertap/android/sdk/AnalyticsManager;

.field private final c:Lcom/clevertap/android/sdk/events/a;

.field private final d:Lcom/clevertap/android/sdk/j;

.field private final e:Lcom/clevertap/android/sdk/d;

.field private final f:Lcom/clevertap/android/sdk/n;

.field private final g:Landroid/content/Context;

.field private final h:Lcom/clevertap/android/sdk/r;

.field private final i:Lcom/clevertap/android/sdk/s;

.field private final j:Lcom/clevertap/android/sdk/db/a;

.field private final k:Lcom/clevertap/android/sdk/u;

.field private final l:Lcom/clevertap/android/sdk/b0;

.field private final m:Lcom/clevertap/android/sdk/pushnotification/k;

.field private final n:Lcom/clevertap/android/sdk/f0;

.field private final o:Lcom/clevertap/android/sdk/validation/d;

.field private p:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/clevertap/android/sdk/m0/f;->q:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/events/a;Lcom/clevertap/android/sdk/AnalyticsManager;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/f0;Lcom/clevertap/android/sdk/b0;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/db/b;Lcom/clevertap/android/sdk/j;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->p:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    .line 5
    iput-object p1, p0, Lcom/clevertap/android/sdk/m0/f;->g:Landroid/content/Context;

    .line 6
    iput-object p3, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    .line 7
    iput-object p4, p0, Lcom/clevertap/android/sdk/m0/f;->o:Lcom/clevertap/android/sdk/validation/d;

    .line 8
    iput-object p5, p0, Lcom/clevertap/android/sdk/m0/f;->c:Lcom/clevertap/android/sdk/events/a;

    .line 9
    iput-object p6, p0, Lcom/clevertap/android/sdk/m0/f;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    .line 10
    iput-object p7, p0, Lcom/clevertap/android/sdk/m0/f;->i:Lcom/clevertap/android/sdk/s;

    .line 11
    invoke-virtual {p8}, Lcom/clevertap/android/sdk/r;->i()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object p1

    iput-object p1, p0, Lcom/clevertap/android/sdk/m0/f;->m:Lcom/clevertap/android/sdk/pushnotification/k;

    .line 12
    iput-object p9, p0, Lcom/clevertap/android/sdk/m0/f;->n:Lcom/clevertap/android/sdk/f0;

    .line 13
    iput-object p10, p0, Lcom/clevertap/android/sdk/m0/f;->l:Lcom/clevertap/android/sdk/b0;

    .line 14
    iput-object p11, p0, Lcom/clevertap/android/sdk/m0/f;->e:Lcom/clevertap/android/sdk/d;

    .line 15
    iput-object p12, p0, Lcom/clevertap/android/sdk/m0/f;->j:Lcom/clevertap/android/sdk/db/a;

    .line 16
    iput-object p8, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    .line 17
    iput-object p13, p0, Lcom/clevertap/android/sdk/m0/f;->d:Lcom/clevertap/android/sdk/j;

    return-void
.end method

.method private A()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->d:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/r;->m(Lcom/clevertap/android/sdk/inbox/g;)V

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->j()V

    return-void

    :catchall_0
    move-exception v1

    .line 5
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method private B()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Product Config is not enabled for this instance"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;->E()V

    .line 5
    :cond_1
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->g:Landroid/content/Context;

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    iget-object v4, p0, Lcom/clevertap/android/sdk/m0/f;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m0/f;->i:Lcom/clevertap/android/sdk/s;

    iget-object v6, p0, Lcom/clevertap/android/sdk/m0/f;->e:Lcom/clevertap/android/sdk/d;

    .line 6
    invoke-static/range {v1 .. v6}, Lcom/clevertap/android/sdk/product_config/b;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/c;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/d;)Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/r;->n(Lcom/clevertap/android/sdk/product_config/CTProductConfigController;)V

    .line 8
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Product Config reset"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private a(Ljava/util/Map;Ljava/lang/String;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    const/4 v1, 0x0

    .line 2
    new-instance v2, Lcom/clevertap/android/sdk/m0/g;

    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f;->g:Landroid/content/Context;

    iget-object v4, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    invoke-direct {v2, v3, v4, v5}, Lcom/clevertap/android/sdk/m0/g;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;)V

    .line 3
    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f;->g:Landroid/content/Context;

    iget-object v4, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    iget-object v6, p0, Lcom/clevertap/android/sdk/m0/f;->o:Lcom/clevertap/android/sdk/validation/d;

    .line 4
    invoke-static {v3, v4, v5, v6}, Lcom/clevertap/android/sdk/m0/c;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;)Lcom/clevertap/android/sdk/m0/b;

    move-result-object v3

    .line 5
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :catchall_0
    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 6
    invoke-interface {p1, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    .line 7
    invoke-interface {v3, v5}, Lcom/clevertap/android/sdk/m0/b;->a(Ljava/lang/String;)Z

    move-result v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz v7, :cond_2

    const/4 v7, 0x0

    if-eqz v6, :cond_3

    .line 8
    :try_start_1
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    :cond_3
    if-eqz v7, :cond_2

    .line 9
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_2

    const/4 v1, 0x1

    .line 10
    invoke-virtual {v2, v5, v7}, Lcom/clevertap/android/sdk/m0/g;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v5, :cond_2

    .line 11
    :cond_4
    :try_start_2
    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/u;->T()Z

    move-result v3

    if-nez v3, :cond_6

    if-eqz v1, :cond_5

    .line 12
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/m0/g;->f()Z

    move-result v1

    if-eqz v1, :cond_6

    .line 13
    :cond_5
    iget-object p2, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p2

    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "onUserLogin: no identifier provided or device is anonymous, pushing on current user profile"

    invoke-virtual {p2, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iget-object p2, p0, Lcom/clevertap/android/sdk/m0/f;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-virtual {p2, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->Q(Ljava/util/Map;)V

    return-void

    .line 15
    :cond_6
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;

    if-eqz v1, :cond_7

    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    .line 16
    iget-object p2, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p2

    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "onUserLogin: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " maps to current device id "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " pushing on current profile"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 18
    invoke-virtual {p2, v1, v0}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    iget-object p2, p0, Lcom/clevertap/android/sdk/m0/f;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-virtual {p2, p1}, Lcom/clevertap/android/sdk/AnalyticsManager;->Q(Ljava/util/Map;)V

    return-void

    .line 20
    :cond_7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 21
    invoke-direct {p0, v0}, Lcom/clevertap/android/sdk/m0/f;->v(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    .line 22
    iget-object p1, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object p2, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    .line 23
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Already processing onUserLogin for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 24
    :cond_8
    sget-object v1, Lcom/clevertap/android/sdk/m0/f;->q:Ljava/lang/Object;

    monitor-enter v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 25
    :try_start_3
    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->p:Ljava/lang/String;

    .line 26
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 27
    :try_start_4
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    .line 28
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "onUserLogin: queuing reset profile for "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " with Cached GUID "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;

    if-eqz v0, :cond_9

    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;

    goto :goto_0

    :cond_9
    const-string v0, "NULL"

    :goto_0
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 30
    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;

    invoke-virtual {p0, p1, v0, p2}, Lcom/clevertap/android/sdk/m0/f;->u(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_1

    :catchall_1
    move-exception p1

    .line 32
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw p1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :catchall_2
    move-exception p1

    .line 33
    iget-object p2, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p2

    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "onUserLogin failed"

    invoke-virtual {p2, v0, v1, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-void
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    return-object p0
.end method

.method static synthetic c(Lcom/clevertap/android/sdk/m0/f;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->a:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic d(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->e:Lcom/clevertap/android/sdk/d;

    return-object p0
.end method

.method static synthetic e(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/AnalyticsManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->b:Lcom/clevertap/android/sdk/AnalyticsManager;

    return-object p0
.end method

.method static synthetic f()Ljava/lang/Object;
    .locals 1

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/m0/f;->q:Ljava/lang/Object;

    return-object v0
.end method

.method static synthetic g(Lcom/clevertap/android/sdk/m0/f;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/m0/f;->p:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic h(Lcom/clevertap/android/sdk/m0/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/m0/f;->A()V

    return-void
.end method

.method static synthetic i(Lcom/clevertap/android/sdk/m0/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/m0/f;->z()V

    return-void
.end method

.method static synthetic j(Lcom/clevertap/android/sdk/m0/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/m0/f;->B()V

    return-void
.end method

.method static synthetic k(Lcom/clevertap/android/sdk/m0/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/m0/f;->y()V

    return-void
.end method

.method static synthetic l(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    return-object p0
.end method

.method static synthetic m(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->i:Lcom/clevertap/android/sdk/s;

    return-object p0
.end method

.method static synthetic n(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/pushnotification/k;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->m:Lcom/clevertap/android/sdk/pushnotification/k;

    return-object p0
.end method

.method static synthetic o(Lcom/clevertap/android/sdk/m0/f;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->g:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic p(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/events/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->c:Lcom/clevertap/android/sdk/events/a;

    return-object p0
.end method

.method static synthetic q(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/db/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->j:Lcom/clevertap/android/sdk/db/a;

    return-object p0
.end method

.method static synthetic r(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/b0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->l:Lcom/clevertap/android/sdk/b0;

    return-object p0
.end method

.method static synthetic s(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/f0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->n:Lcom/clevertap/android/sdk/f0;

    return-object p0
.end method

.method static synthetic t(Lcom/clevertap/android/sdk/m0/f;)Lcom/clevertap/android/sdk/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    return-object p0
.end method

.method private v(Ljava/lang/String;)Z
    .locals 2

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/m0/f;->q:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->p:Ljava/lang/String;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->p:Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-exit v0

    return p1

    :catchall_0
    move-exception p1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->c()Lcom/clevertap/android/sdk/displayunits/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/displayunits/a;->c()V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DisplayUnit : Can\'t reset Display Units, DisplayUnitcontroller is null"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method private z()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->h:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->d()Lcom/clevertap/android/sdk/k0/a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/k0/a;->n()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/k0/a;->p(Ljava/lang/String;)V

    .line 4
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/k0/a;->e()V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DisplayUnit : Can\'t reset Display Units, CTFeatureFlagsController is null"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public u(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/m0/f$a;

    invoke-direct {v1, p0, p1, p2, p3}, Lcom/clevertap/android/sdk/m0/f$a;-><init>(Lcom/clevertap/android/sdk/m0/f;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "resetProfile"

    invoke-virtual {v0, p1, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public w(Ljava/util/Map;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    if-nez p2, :cond_1

    const-string v0, "CLEVERTAP_USE_CUSTOM_ID has been specified in the AndroidManifest.xml Please call onUserlogin() and pass a custom CleverTap ID"

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->j(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    if-eqz p2, :cond_1

    const-string v0, "CLEVERTAP_USE_CUSTOM_ID has not been specified in the AndroidManifest.xml Please call CleverTapAPI.defaultInstance() without a custom CleverTap ID"

    .line 3
    invoke-static {v0}, Lcom/clevertap/android/sdk/d0;->j(Ljava/lang/String;)V

    .line 4
    :cond_1
    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/clevertap/android/sdk/m0/f;->a(Ljava/util/Map;Ljava/lang/String;)V

    return-void
.end method

.method public x()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/f;->k:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->O()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/clevertap/android/sdk/validation/b;

    .line 2
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/f;->o:Lcom/clevertap/android/sdk/validation/d;

    invoke-virtual {v2, v1}, Lcom/clevertap/android/sdk/validation/d;->b(Lcom/clevertap/android/sdk/validation/b;)V

    goto :goto_0

    :cond_0
    return-void
.end method
