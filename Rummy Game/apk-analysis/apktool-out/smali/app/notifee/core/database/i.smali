.class public Lapp/notifee/core/database/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static b:Lapp/notifee/core/database/i;


# instance fields
.field public a:Lc2$b/a/a/a/a/a/p;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, Lapp/notifee/core/database/NotifeeCoreDatabase;->A(Landroid/content/Context;)Lapp/notifee/core/database/NotifeeCoreDatabase;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Lapp/notifee/core/database/NotifeeCoreDatabase;->B()Lc2$b/a/a/a/a/a/p;

    move-result-object p1

    iput-object p1, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    return-void
.end method

.method public static a(Landroid/content/Context;)Lapp/notifee/core/database/i;
    .locals 2

    .line 1
    const-class v0, Lapp/notifee/core/database/i;

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v1, Lapp/notifee/core/database/i;->b:Lapp/notifee/core/database/i;

    if-nez v1, :cond_0

    .line 3
    new-instance v1, Lapp/notifee/core/database/i;

    invoke-direct {v1, p0}, Lapp/notifee/core/database/i;-><init>(Landroid/content/Context;)V

    sput-object v1, Lapp/notifee/core/database/i;->b:Lapp/notifee/core/database/i;

    .line 4
    :cond_0
    sget-object p0, Lapp/notifee/core/database/i;->b:Lapp/notifee/core/database/i;

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    .line 5
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0
.end method

.method private synthetic i(Ljava/lang/Boolean;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0, p1}, Lc2$b/a/a/a/a/a/p;->c(Ljava/lang/Boolean;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method private synthetic j(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0, p1}, Lc2$b/a/a/a/a/a/p;->a(Ljava/util/List;)V

    return-void
.end method

.method private synthetic k(Lc2$b/a/a/a/a/a/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0, p1}, Lc2$b/a/a/a/a/a/p;->d(Lc2$b/a/a/a/a/a/r;)V

    return-void
.end method

.method private synthetic l()V
    .locals 1

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0}, Lc2$b/a/a/a/a/a/p;->b()V

    return-void
.end method

.method private synthetic m(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0, p1}, Lc2$b/a/a/a/a/a/p;->a(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic n(Lc2$b/a/a/a/a/a/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0, p1}, Lc2$b/a/a/a/a/a/p;->e(Lc2$b/a/a/a/a/a/r;)V

    return-void
.end method

.method private synthetic o()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0}, Lc2$b/a/a/a/a/a/p;->a()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private synthetic p(Ljava/lang/String;)Lc2$b/a/a/a/a/a/r;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lapp/notifee/core/database/i;->a:Lc2$b/a/a/a/a/a/p;

    invoke-interface {v0, p1}, Lc2$b/a/a/a/a/a/p;->b(Ljava/lang/String;)Lc2$b/a/a/a/a/a/r;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic r(Lapp/notifee/core/database/i;)Ljava/util/List;
    .locals 0

    invoke-direct {p0}, Lapp/notifee/core/database/i;->o()Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic s(Lapp/notifee/core/database/i;Ljava/lang/Boolean;)Ljava/util/List;
    .locals 0

    invoke-direct {p0, p1}, Lapp/notifee/core/database/i;->i(Ljava/lang/Boolean;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic t(Lapp/notifee/core/database/i;Ljava/lang/String;)Lc2$b/a/a/a/a/a/r;
    .locals 0

    invoke-direct {p0, p1}, Lapp/notifee/core/database/i;->p(Ljava/lang/String;)Lc2$b/a/a/a/a/a/r;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic u(Lapp/notifee/core/database/i;)V
    .locals 0

    invoke-direct {p0}, Lapp/notifee/core/database/i;->l()V

    return-void
.end method

.method public static synthetic v(Lapp/notifee/core/database/i;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0, p1}, Lapp/notifee/core/database/i;->j(Ljava/util/List;)V

    return-void
.end method

.method public static synthetic w(Lapp/notifee/core/database/i;Lc2$b/a/a/a/a/a/r;)V
    .locals 0

    invoke-direct {p0, p1}, Lapp/notifee/core/database/i;->k(Lc2$b/a/a/a/a/a/r;)V

    return-void
.end method

.method public static synthetic x(Lapp/notifee/core/database/i;Lc2$b/a/a/a/a/a/r;)V
    .locals 0

    invoke-direct {p0, p1}, Lapp/notifee/core/database/i;->n(Lc2$b/a/a/a/a/a/r;)V

    return-void
.end method

.method public static synthetic y(Lapp/notifee/core/database/i;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lapp/notifee/core/database/i;->m(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public b(Ljava/lang/Boolean;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Boolean;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/util/List<",
            "Lc2$b/a/a/a/a/a/r;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/b;

    invoke-direct {v1, p0, p1}, Lapp/notifee/core/database/b;-><init>(Lapp/notifee/core/database/i;Ljava/lang/Boolean;)V

    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method public c()V
    .locals 2

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/d;

    invoke-direct {v1, p0}, Lapp/notifee/core/database/d;-><init>(Lapp/notifee/core/database/i;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public d(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/h;

    invoke-direct {v1, p0, p1}, Lapp/notifee/core/database/h;-><init>(Lapp/notifee/core/database/i;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public e(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/e;

    invoke-direct {v1, p0, p1}, Lapp/notifee/core/database/e;-><init>(Lapp/notifee/core/database/i;Ljava/util/List;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public f(Lc2$b/a/a/a/a/a/r;)V
    .locals 2

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/f;

    invoke-direct {v1, p0, p1}, Lapp/notifee/core/database/f;-><init>(Lapp/notifee/core/database/i;Lc2$b/a/a/a/a/a/r;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public g()Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/util/List<",
            "Lc2$b/a/a/a/a/a/r;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/a;

    invoke-direct {v1, p0}, Lapp/notifee/core/database/a;-><init>(Lapp/notifee/core/database/i;)V

    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method public h(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Lc2$b/a/a/a/a/a/r;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/c;

    invoke-direct {v1, p0, p1}, Lapp/notifee/core/database/c;-><init>(Lapp/notifee/core/database/i;Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/google/android/gms/tasks/h;->d(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method public q(Lc2$b/a/a/a/a/a/r;)V
    .locals 2

    .line 1
    sget-object v0, Lapp/notifee/core/database/NotifeeCoreDatabase;->o:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lapp/notifee/core/database/g;

    invoke-direct {v1, p0, p1}, Lapp/notifee/core/database/g;-><init>(Lapp/notifee/core/database/i;Lc2$b/a/a/a/a/a/r;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
