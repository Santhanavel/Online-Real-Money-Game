.class public Lcom/clevertap/android/sdk/r;
.super Ljava/lang/Object;
.source "ControllerManager.java"


# instance fields
.field private a:Lcom/clevertap/android/sdk/x;

.field private final b:Lcom/clevertap/android/sdk/db/a;

.field private c:Lcom/clevertap/android/sdk/displayunits/a;

.field private d:Lcom/clevertap/android/sdk/k0/a;

.field private e:Lcom/clevertap/android/sdk/inbox/g;

.field private final f:Lcom/clevertap/android/sdk/j;

.field private g:Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

.field private final h:Lcom/clevertap/android/sdk/d;

.field private final i:Lcom/clevertap/android/sdk/n;

.field private final j:Landroid/content/Context;

.field private final k:Lcom/clevertap/android/sdk/u;

.field private l:Lcom/clevertap/android/sdk/inapp/InAppController;

.field private m:Lcom/clevertap/android/sdk/pushnotification/k;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/db/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/clevertap/android/sdk/r;->i:Lcom/clevertap/android/sdk/n;

    .line 3
    iput-object p3, p0, Lcom/clevertap/android/sdk/r;->f:Lcom/clevertap/android/sdk/j;

    .line 4
    iput-object p4, p0, Lcom/clevertap/android/sdk/r;->h:Lcom/clevertap/android/sdk/d;

    .line 5
    iput-object p5, p0, Lcom/clevertap/android/sdk/r;->k:Lcom/clevertap/android/sdk/u;

    .line 6
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->j:Landroid/content/Context;

    .line 7
    iput-object p6, p0, Lcom/clevertap/android/sdk/r;->b:Lcom/clevertap/android/sdk/db/a;

    return-void
.end method

.method private a()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->f:Lcom/clevertap/android/sdk/j;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/j;->b()Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/r;->e()Lcom/clevertap/android/sdk/inbox/g;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/r;->h:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/d;->a()V

    .line 4
    monitor-exit v0

    return-void

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/r;->k:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 6
    new-instance v1, Lcom/clevertap/android/sdk/inbox/g;

    iget-object v3, p0, Lcom/clevertap/android/sdk/r;->i:Lcom/clevertap/android/sdk/n;

    iget-object v2, p0, Lcom/clevertap/android/sdk/r;->k:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v4

    iget-object v2, p0, Lcom/clevertap/android/sdk/r;->b:Lcom/clevertap/android/sdk/db/a;

    iget-object v5, p0, Lcom/clevertap/android/sdk/r;->j:Landroid/content/Context;

    .line 7
    invoke-virtual {v2, v5}, Lcom/clevertap/android/sdk/db/a;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v5

    iget-object v6, p0, Lcom/clevertap/android/sdk/r;->f:Lcom/clevertap/android/sdk/j;

    iget-object v7, p0, Lcom/clevertap/android/sdk/r;->h:Lcom/clevertap/android/sdk/d;

    sget-boolean v8, Lcom/clevertap/android/sdk/j0;->a:Z

    move-object v2, v1

    invoke-direct/range {v2 .. v8}, Lcom/clevertap/android/sdk/inbox/g;-><init>(Lcom/clevertap/android/sdk/n;Ljava/lang/String;Lcom/clevertap/android/sdk/db/DBAdapter;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/d;Z)V

    .line 8
    invoke-virtual {p0, v1}, Lcom/clevertap/android/sdk/r;->m(Lcom/clevertap/android/sdk/inbox/g;)V

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/r;->h:Lcom/clevertap/android/sdk/d;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/d;->a()V

    goto :goto_0

    .line 10
    :cond_1
    iget-object v1, p0, Lcom/clevertap/android/sdk/r;->i:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    const-string v2, "CRITICAL : No device ID found!"

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/d0;->l(Ljava/lang/String;)V

    .line 11
    :goto_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/r;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/r;->a()V

    return-void
.end method


# virtual methods
.method public c()Lcom/clevertap/android/sdk/displayunits/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->c:Lcom/clevertap/android/sdk/displayunits/a;

    return-object v0
.end method

.method public d()Lcom/clevertap/android/sdk/k0/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->d:Lcom/clevertap/android/sdk/k0/a;

    return-object v0
.end method

.method public e()Lcom/clevertap/android/sdk/inbox/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->e:Lcom/clevertap/android/sdk/inbox/g;

    return-object v0
.end method

.method public f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->g:Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    return-object v0
.end method

.method public g()Lcom/clevertap/android/sdk/inapp/InAppController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->l:Lcom/clevertap/android/sdk/inapp/InAppController;

    return-object v0
.end method

.method public h()Lcom/clevertap/android/sdk/x;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->a:Lcom/clevertap/android/sdk/x;

    return-object v0
.end method

.method public i()Lcom/clevertap/android/sdk/pushnotification/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->m:Lcom/clevertap/android/sdk/pushnotification/k;

    return-object v0
.end method

.method public j()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->i:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->i:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/r;->i:Lcom/clevertap/android/sdk/n;

    .line 3
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Instance is analytics only, not initializing Notification Inbox"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/r;->i:Lcom/clevertap/android/sdk/n;

    invoke-static {v0}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 5
    new-instance v1, Lcom/clevertap/android/sdk/r$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/r$a;-><init>(Lcom/clevertap/android/sdk/r;)V

    const-string v2, "initializeInbox"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-void
.end method

.method public k(Lcom/clevertap/android/sdk/displayunits/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->c:Lcom/clevertap/android/sdk/displayunits/a;

    return-void
.end method

.method public l(Lcom/clevertap/android/sdk/k0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->d:Lcom/clevertap/android/sdk/k0/a;

    return-void
.end method

.method public m(Lcom/clevertap/android/sdk/inbox/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->e:Lcom/clevertap/android/sdk/inbox/g;

    return-void
.end method

.method public n(Lcom/clevertap/android/sdk/product_config/CTProductConfigController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->g:Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    return-void
.end method

.method public o(Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->l:Lcom/clevertap/android/sdk/inapp/InAppController;

    return-void
.end method

.method public p(Lcom/clevertap/android/sdk/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->a:Lcom/clevertap/android/sdk/x;

    return-void
.end method

.method public q(Lcom/clevertap/android/sdk/pushnotification/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/r;->m:Lcom/clevertap/android/sdk/pushnotification/k;

    return-void
.end method
