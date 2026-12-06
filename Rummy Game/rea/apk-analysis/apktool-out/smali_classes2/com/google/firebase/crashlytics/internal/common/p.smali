.class public Lcom/google/firebase/crashlytics/internal/common/p;
.super Ljava/lang/Object;
.source "CrashlyticsCore.java"


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/google/firebase/crashlytics/internal/common/v;

.field private final c:Lcom/google/firebase/crashlytics/internal/common/d0;

.field private final d:J

.field private e:Lcom/google/firebase/crashlytics/internal/common/q;

.field private f:Lcom/google/firebase/crashlytics/internal/common/q;

.field private g:Z

.field private h:Lcom/google/firebase/crashlytics/internal/common/o;

.field private final i:Lcom/google/firebase/crashlytics/internal/common/y;

.field private final j:Lcom/google/firebase/crashlytics/h/l/f;

.field public final k:Lcom/google/firebase/crashlytics/h/i/b;

.field private final l:Lcom/google/firebase/crashlytics/h/h/a;

.field private final m:Ljava/util/concurrent/ExecutorService;

.field private final n:Lcom/google/firebase/crashlytics/internal/common/n;

.field private final o:Lcom/google/firebase/crashlytics/h/c;


# direct methods
.method public constructor <init>(Lcom/google/firebase/h;Lcom/google/firebase/crashlytics/internal/common/y;Lcom/google/firebase/crashlytics/h/c;Lcom/google/firebase/crashlytics/internal/common/v;Lcom/google/firebase/crashlytics/h/i/b;Lcom/google/firebase/crashlytics/h/h/a;Lcom/google/firebase/crashlytics/h/l/f;Ljava/util/concurrent/ExecutorService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p4, p0, Lcom/google/firebase/crashlytics/internal/common/p;->b:Lcom/google/firebase/crashlytics/internal/common/v;

    .line 3
    invoke-virtual {p1}, Lcom/google/firebase/h;->j()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/p;->a:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lcom/google/firebase/crashlytics/internal/common/p;->i:Lcom/google/firebase/crashlytics/internal/common/y;

    .line 5
    iput-object p3, p0, Lcom/google/firebase/crashlytics/internal/common/p;->o:Lcom/google/firebase/crashlytics/h/c;

    .line 6
    iput-object p5, p0, Lcom/google/firebase/crashlytics/internal/common/p;->k:Lcom/google/firebase/crashlytics/h/i/b;

    .line 7
    iput-object p6, p0, Lcom/google/firebase/crashlytics/internal/common/p;->l:Lcom/google/firebase/crashlytics/h/h/a;

    .line 8
    iput-object p8, p0, Lcom/google/firebase/crashlytics/internal/common/p;->m:Ljava/util/concurrent/ExecutorService;

    .line 9
    iput-object p7, p0, Lcom/google/firebase/crashlytics/internal/common/p;->j:Lcom/google/firebase/crashlytics/h/l/f;

    .line 10
    new-instance p1, Lcom/google/firebase/crashlytics/internal/common/n;

    invoke-direct {p1, p8}, Lcom/google/firebase/crashlytics/internal/common/n;-><init>(Ljava/util/concurrent/Executor;)V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/p;->n:Lcom/google/firebase/crashlytics/internal/common/n;

    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    iput-wide p1, p0, Lcom/google/firebase/crashlytics/internal/common/p;->d:J

    .line 12
    new-instance p1, Lcom/google/firebase/crashlytics/internal/common/d0;

    invoke-direct {p1}, Lcom/google/firebase/crashlytics/internal/common/d0;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/p;->c:Lcom/google/firebase/crashlytics/internal/common/d0;

    return-void
.end method

.method static synthetic a(Lcom/google/firebase/crashlytics/internal/common/p;Lcom/google/firebase/crashlytics/internal/settings/h;)Lcom/google/android/gms/tasks/Task;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/google/firebase/crashlytics/internal/common/p;->i(Lcom/google/firebase/crashlytics/internal/settings/h;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0

    return-object p0
.end method

.method static synthetic b(Lcom/google/firebase/crashlytics/internal/common/p;)Lcom/google/firebase/crashlytics/internal/common/q;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->e:Lcom/google/firebase/crashlytics/internal/common/q;

    return-object p0
.end method

.method static synthetic c(Lcom/google/firebase/crashlytics/internal/common/p;)Lcom/google/firebase/crashlytics/internal/common/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    return-object p0
.end method

.method private d()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->n:Lcom/google/firebase/crashlytics/internal/common/n;

    new-instance v1, Lcom/google/firebase/crashlytics/internal/common/p$d;

    invoke-direct {v1, p0}, Lcom/google/firebase/crashlytics/internal/common/p$d;-><init>(Lcom/google/firebase/crashlytics/internal/common/p;)V

    .line 2
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/common/n;->h(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    .line 3
    :try_start_0
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/common/g0;->a(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->g:Z

    return-void

    :catch_0
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->g:Z

    return-void
.end method

.method private i(Lcom/google/firebase/crashlytics/internal/settings/h;)Lcom/google/android/gms/tasks/Task;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/crashlytics/internal/settings/h;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    const-string v0, "Collection of crash reports disabled in Crashlytics settings."

    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/p;->q()V

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/common/p;->k:Lcom/google/firebase/crashlytics/h/i/b;

    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/b;

    invoke-direct {v2, p0}, Lcom/google/firebase/crashlytics/internal/common/b;-><init>(Lcom/google/firebase/crashlytics/internal/common/p;)V

    invoke-interface {v1, v2}, Lcom/google/firebase/crashlytics/h/i/b;->a(Lcom/google/firebase/crashlytics/h/i/a;)V

    .line 3
    invoke-interface {p1}, Lcom/google/firebase/crashlytics/internal/settings/h;->b()Lcom/google/firebase/crashlytics/internal/settings/d;

    move-result-object v1

    .line 4
    iget-object v1, v1, Lcom/google/firebase/crashlytics/internal/settings/d;->b:Lcom/google/firebase/crashlytics/internal/settings/d$a;

    iget-boolean v1, v1, Lcom/google/firebase/crashlytics/internal/settings/d$a;->a:Z

    if-nez v1, :cond_0

    .line 5
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p1

    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 6
    new-instance p1, Ljava/lang/RuntimeException;

    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lcom/google/android/gms/tasks/h;->e(Ljava/lang/Exception;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/p;->p()V

    return-object p1

    .line 8
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/o;->A(Lcom/google/firebase/crashlytics/internal/settings/h;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 9
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Previous sessions could not be finalized."

    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/h/f;->k(Ljava/lang/String;)V

    .line 10
    :cond_1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-interface {p1}, Lcom/google/firebase/crashlytics/internal/settings/h;->a()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/o;->T(Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/p;->p()V

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    .line 12
    :try_start_2
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Crashlytics encountered a problem during asynchronous initialization."

    .line 13
    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/h/f;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    invoke-static {p1}, Lcom/google/android/gms/tasks/h;->e(Ljava/lang/Exception;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 15
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/p;->p()V

    return-object p1

    :goto_0
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/common/p;->p()V

    .line 16
    throw p1
.end method

.method private k(Lcom/google/firebase/crashlytics/internal/settings/h;)V
    .locals 3

    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/internal/common/p$b;

    invoke-direct {v0, p0, p1}, Lcom/google/firebase/crashlytics/internal/common/p$b;-><init>(Lcom/google/firebase/crashlytics/internal/common/p;Lcom/google/firebase/crashlytics/internal/settings/h;)V

    .line 2
    iget-object p1, p0, Lcom/google/firebase/crashlytics/internal/common/p;->m:Ljava/util/concurrent/ExecutorService;

    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object p1

    .line 3
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously."

    .line 4
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    const-wide/16 v0, 0x4

    .line 5
    :try_start_0
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {p1, v0, v1, v2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 6
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Crashlytics timed out during initialization."

    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/h/f;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catch_1
    move-exception p1

    .line 7
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Crashlytics encountered a problem during initialization."

    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/h/f;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catch_2
    move-exception p1

    .line 8
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Crashlytics was interrupted during initialization."

    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/h/f;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public static l()Ljava/lang/String;
    .locals 1

    const-string v0, "18.2.11"

    return-object v0
.end method

.method static m(Ljava/lang/String;Z)Z
    .locals 2

    const/4 v0, 0x1

    if-nez p1, :cond_0

    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p0

    const-string p1, "Configured not to require a build ID."

    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/h/f;->i(Ljava/lang/String;)V

    return v0

    .line 2
    :cond_0
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p0

    if-nez p0, :cond_1

    return v0

    :cond_1
    const-string p0, "FirebaseCrashlytics"

    const-string p1, "."

    .line 3
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, ".     |  | "

    .line 4
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v0, ".     |  |"

    .line 5
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".   \\ |  | /"

    .line 7
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".    \\    /"

    .line 8
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".     \\  /"

    .line 9
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".      \\/"

    .line 10
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 11
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app\'s build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account."

    .line 12
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 13
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".      /\\"

    .line 14
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".     /  \\"

    .line 15
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".    /    \\"

    .line 16
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const-string v1, ".   / |  | \\"

    .line 17
    invoke-static {p0, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 18
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 19
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 20
    invoke-static {p0, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 21
    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public e()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/o;->n()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method public f()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/o;->s()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method public g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->g:Z

    return v0
.end method

.method h()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->e:Lcom/google/firebase/crashlytics/internal/common/q;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/q;->c()Z

    move-result v0

    return v0
.end method

.method public j(Lcom/google/firebase/crashlytics/internal/settings/h;)Lcom/google/android/gms/tasks/Task;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/crashlytics/internal/settings/h;",
            ")",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->m:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lcom/google/firebase/crashlytics/internal/common/p$a;

    invoke-direct {v1, p0, p1}, Lcom/google/firebase/crashlytics/internal/common/p$a;-><init>(Lcom/google/firebase/crashlytics/internal/common/p;Lcom/google/firebase/crashlytics/internal/settings/h;)V

    invoke-static {v0, v1}, Lcom/google/firebase/crashlytics/internal/common/g0;->b(Ljava/util/concurrent/Executor;Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method public n(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/google/firebase/crashlytics/internal/common/p;->d:J

    sub-long/2addr v0, v2

    .line 2
    iget-object v2, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v2, v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/common/o;->X(JLjava/lang/String;)V

    return-void
.end method

.method public o(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/common/o;->W(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method

.method p()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->n:Lcom/google/firebase/crashlytics/internal/common/n;

    new-instance v1, Lcom/google/firebase/crashlytics/internal/common/p$c;

    invoke-direct {v1, p0}, Lcom/google/firebase/crashlytics/internal/common/p$c;-><init>(Lcom/google/firebase/crashlytics/internal/common/p;)V

    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/common/n;->h(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    return-void
.end method

.method q()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->n:Lcom/google/firebase/crashlytics/internal/common/n;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/n;->b()V

    .line 2
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->e:Lcom/google/firebase/crashlytics/internal/common/q;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/q;->a()Z

    .line 3
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Initialization marker file was created."

    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/h/f;->i(Ljava/lang/String;)V

    return-void
.end method

.method public r(Lcom/google/firebase/crashlytics/internal/common/h;Lcom/google/firebase/crashlytics/internal/settings/h;)Z
    .locals 26

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    .line 1
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->a:Landroid/content/Context;

    const-string v3, "com.crashlytics.RequireBuildId"

    const/4 v11, 0x1

    .line 2
    invoke-static {v2, v3, v11}, Lcom/google/firebase/crashlytics/internal/common/CommonUtils;->k(Landroid/content/Context;Ljava/lang/String;Z)Z

    move-result v2

    move-object/from16 v15, p1

    .line 3
    iget-object v3, v15, Lcom/google/firebase/crashlytics/internal/common/h;->b:Ljava/lang/String;

    invoke-static {v3, v2}, Lcom/google/firebase/crashlytics/internal/common/p;->m(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 4
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/m;

    iget-object v3, v1, Lcom/google/firebase/crashlytics/internal/common/p;->i:Lcom/google/firebase/crashlytics/internal/common/y;

    invoke-direct {v2, v3}, Lcom/google/firebase/crashlytics/internal/common/m;-><init>(Lcom/google/firebase/crashlytics/internal/common/y;)V

    invoke-virtual {v2}, Lcom/google/firebase/crashlytics/internal/common/m;->toString()Ljava/lang/String;

    move-result-object v14

    const/16 v25, 0x0

    .line 5
    :try_start_0
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/q;

    const-string v3, "crash_marker"

    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/p;->j:Lcom/google/firebase/crashlytics/h/l/f;

    invoke-direct {v2, v3, v4}, Lcom/google/firebase/crashlytics/internal/common/q;-><init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/h/l/f;)V

    iput-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->f:Lcom/google/firebase/crashlytics/internal/common/q;

    .line 6
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/q;

    const-string v3, "initialization_marker"

    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/p;->j:Lcom/google/firebase/crashlytics/h/l/f;

    invoke-direct {v2, v3, v4}, Lcom/google/firebase/crashlytics/internal/common/q;-><init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/h/l/f;)V

    iput-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->e:Lcom/google/firebase/crashlytics/internal/common/q;

    .line 7
    new-instance v13, Lcom/google/firebase/crashlytics/h/j/i;

    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->j:Lcom/google/firebase/crashlytics/h/l/f;

    iget-object v3, v1, Lcom/google/firebase/crashlytics/internal/common/p;->n:Lcom/google/firebase/crashlytics/internal/common/n;

    invoke-direct {v13, v14, v2, v3}, Lcom/google/firebase/crashlytics/h/j/i;-><init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/h/l/f;Lcom/google/firebase/crashlytics/internal/common/n;)V

    .line 8
    new-instance v12, Lcom/google/firebase/crashlytics/h/j/e;

    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->j:Lcom/google/firebase/crashlytics/h/l/f;

    invoke-direct {v12, v2}, Lcom/google/firebase/crashlytics/h/j/e;-><init>(Lcom/google/firebase/crashlytics/h/l/f;)V

    .line 9
    new-instance v8, Lcom/google/firebase/crashlytics/h/n/a;

    const/16 v2, 0x400

    new-array v3, v11, [Lcom/google/firebase/crashlytics/h/n/d;

    new-instance v4, Lcom/google/firebase/crashlytics/h/n/c;

    const/16 v5, 0xa

    invoke-direct {v4, v5}, Lcom/google/firebase/crashlytics/h/n/c;-><init>(I)V

    aput-object v4, v3, v25

    invoke-direct {v8, v2, v3}, Lcom/google/firebase/crashlytics/h/n/a;-><init>(I[Lcom/google/firebase/crashlytics/h/n/d;)V

    .line 10
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->a:Landroid/content/Context;

    iget-object v3, v1, Lcom/google/firebase/crashlytics/internal/common/p;->i:Lcom/google/firebase/crashlytics/internal/common/y;

    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/p;->j:Lcom/google/firebase/crashlytics/h/l/f;

    iget-object v10, v1, Lcom/google/firebase/crashlytics/internal/common/p;->c:Lcom/google/firebase/crashlytics/internal/common/d0;

    move-object/from16 v5, p1

    move-object v6, v12

    move-object v7, v13

    move-object/from16 v9, p2

    .line 11
    invoke-static/range {v2 .. v10}, Lcom/google/firebase/crashlytics/internal/common/e0;->e(Landroid/content/Context;Lcom/google/firebase/crashlytics/internal/common/y;Lcom/google/firebase/crashlytics/h/l/f;Lcom/google/firebase/crashlytics/internal/common/h;Lcom/google/firebase/crashlytics/h/j/e;Lcom/google/firebase/crashlytics/h/j/i;Lcom/google/firebase/crashlytics/h/n/d;Lcom/google/firebase/crashlytics/internal/settings/h;Lcom/google/firebase/crashlytics/internal/common/d0;)Lcom/google/firebase/crashlytics/internal/common/e0;

    move-result-object v22

    .line 12
    new-instance v2, Lcom/google/firebase/crashlytics/internal/common/o;

    iget-object v3, v1, Lcom/google/firebase/crashlytics/internal/common/p;->a:Landroid/content/Context;

    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/p;->n:Lcom/google/firebase/crashlytics/internal/common/n;

    iget-object v5, v1, Lcom/google/firebase/crashlytics/internal/common/p;->i:Lcom/google/firebase/crashlytics/internal/common/y;

    iget-object v6, v1, Lcom/google/firebase/crashlytics/internal/common/p;->b:Lcom/google/firebase/crashlytics/internal/common/v;

    iget-object v7, v1, Lcom/google/firebase/crashlytics/internal/common/p;->j:Lcom/google/firebase/crashlytics/h/l/f;

    iget-object v8, v1, Lcom/google/firebase/crashlytics/internal/common/p;->f:Lcom/google/firebase/crashlytics/internal/common/q;

    iget-object v9, v1, Lcom/google/firebase/crashlytics/internal/common/p;->o:Lcom/google/firebase/crashlytics/h/c;

    iget-object v10, v1, Lcom/google/firebase/crashlytics/internal/common/p;->l:Lcom/google/firebase/crashlytics/h/h/a;

    move-object/from16 v21, v12

    move-object v12, v2

    move-object/from16 v20, v13

    move-object v13, v3

    move-object v3, v14

    move-object v14, v4

    move-object v15, v5

    move-object/from16 v16, v6

    move-object/from16 v17, v7

    move-object/from16 v18, v8

    move-object/from16 v19, p1

    move-object/from16 v23, v9

    move-object/from16 v24, v10

    invoke-direct/range {v12 .. v24}, Lcom/google/firebase/crashlytics/internal/common/o;-><init>(Landroid/content/Context;Lcom/google/firebase/crashlytics/internal/common/n;Lcom/google/firebase/crashlytics/internal/common/y;Lcom/google/firebase/crashlytics/internal/common/v;Lcom/google/firebase/crashlytics/h/l/f;Lcom/google/firebase/crashlytics/internal/common/q;Lcom/google/firebase/crashlytics/internal/common/h;Lcom/google/firebase/crashlytics/h/j/i;Lcom/google/firebase/crashlytics/h/j/e;Lcom/google/firebase/crashlytics/internal/common/e0;Lcom/google/firebase/crashlytics/h/c;Lcom/google/firebase/crashlytics/h/h/a;)V

    iput-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    .line 13
    invoke-virtual/range {p0 .. p0}, Lcom/google/firebase/crashlytics/internal/common/p;->h()Z

    move-result v2

    .line 14
    invoke-direct/range {p0 .. p0}, Lcom/google/firebase/crashlytics/internal/common/p;->d()V

    .line 15
    iget-object v4, v1, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    .line 16
    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v5

    .line 17
    invoke-virtual {v4, v3, v5, v0}, Lcom/google/firebase/crashlytics/internal/common/o;->y(Ljava/lang/String;Ljava/lang/Thread$UncaughtExceptionHandler;Lcom/google/firebase/crashlytics/internal/settings/h;)V

    if-eqz v2, :cond_0

    .line 18
    iget-object v2, v1, Lcom/google/firebase/crashlytics/internal/common/p;->a:Landroid/content/Context;

    invoke-static {v2}, Lcom/google/firebase/crashlytics/internal/common/CommonUtils;->c(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 19
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v2

    const-string v3, "Crashlytics did not finish previous background initialization. Initializing synchronously."

    .line 20
    invoke-virtual {v2, v3}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 21
    invoke-direct {v1, v0}, Lcom/google/firebase/crashlytics/internal/common/p;->k(Lcom/google/firebase/crashlytics/internal/settings/h;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v25

    .line 22
    :cond_0
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v2, "Successfully configured exception handler."

    invoke-virtual {v0, v2}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    return v11

    :catch_0
    move-exception v0

    .line 23
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v2

    const-string v3, "Crashlytics was not started due to an exception during initialization"

    .line 24
    invoke-virtual {v2, v3, v0}, Lcom/google/firebase/crashlytics/h/f;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    .line 25
    iput-object v0, v1, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    return v25

    .line 26
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "The Crashlytics build ID is missing. This occurs when Crashlytics tooling is absent from your app\'s build configuration. Please review Crashlytics onboarding instructions and ensure you have a valid Crashlytics account."

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public s()Lcom/google/android/gms/tasks/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/android/gms/tasks/Task<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/common/o;->P()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method public t(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->b:Lcom/google/firebase/crashlytics/internal/common/v;

    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/v;->g(Ljava/lang/Boolean;)V

    return-void
.end method

.method public u(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/internal/common/o;->Q(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public v(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/o;->R(Ljava/util/Map;)V

    return-void
.end method

.method public w(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/common/p;->h:Lcom/google/firebase/crashlytics/internal/common/o;

    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/common/o;->S(Ljava/lang/String;)V

    return-void
.end method
