.class final Lcom/google/firebase/crash/h;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final synthetic a:Ljava/util/concurrent/Future;

.field private final synthetic b:J

.field private final synthetic c:Lcom/google/firebase/crash/j;

.field private final synthetic d:Lcom/google/firebase/crash/f;


# direct methods
.method constructor <init>(Lcom/google/firebase/crash/f;Ljava/util/concurrent/Future;JLcom/google/firebase/crash/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/firebase/crash/h;->d:Lcom/google/firebase/crash/f;

    iput-object p2, p0, Lcom/google/firebase/crash/h;->a:Ljava/util/concurrent/Future;

    const-wide/16 p1, 0x2710

    iput-wide p1, p0, Lcom/google/firebase/crash/h;->b:J

    iput-object p5, p0, Lcom/google/firebase/crash/h;->c:Lcom/google/firebase/crash/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    const-string v0, "FirebaseCrash"

    const/4 v1, 0x1

    .line 1
    :try_start_0
    iget-object v2, p0, Lcom/google/firebase/crash/h;->a:Ljava/util/concurrent/Future;

    iget-wide v3, p0, Lcom/google/firebase/crash/h;->b:J

    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-interface {v2, v3, v4, v5}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/android/gms/internal/crash/k;
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v2

    goto :goto_0

    :catch_1
    move-exception v2

    goto :goto_0

    :catch_2
    move-exception v2

    :goto_0
    const-string v3, "Failed to load crash reporting in time"

    .line 2
    invoke-static {v0, v3, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 3
    iget-object v2, p0, Lcom/google/firebase/crash/h;->a:Ljava/util/concurrent/Future;

    invoke-interface {v2, v1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    const/4 v2, 0x0

    :goto_1
    if-nez v2, :cond_0

    .line 4
    iget-object v0, p0, Lcom/google/firebase/crash/h;->c:Lcom/google/firebase/crash/j;

    invoke-interface {v0}, Lcom/google/firebase/crash/j;->h()V

    return-void

    .line 5
    :cond_0
    :try_start_1
    iget-object v3, p0, Lcom/google/firebase/crash/h;->d:Lcom/google/firebase/crash/f;

    invoke-static {v3}, Lcom/google/firebase/crash/f;->a(Lcom/google/firebase/crash/f;)Lcom/google/firebase/h;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/firebase/h;->o()Lcom/google/firebase/j;

    move-result-object v3

    .line 6
    new-instance v4, Lcom/google/android/gms/internal/crash/i;

    .line 7
    invoke-virtual {v3}, Lcom/google/firebase/j;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3}, Lcom/google/firebase/j;->b()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v4, v5, v3}, Lcom/google/android/gms/internal/crash/i;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object v3, p0, Lcom/google/firebase/crash/h;->d:Lcom/google/firebase/crash/f;

    invoke-static {v3}, Lcom/google/firebase/crash/f;->b(Lcom/google/firebase/crash/f;)Landroid/content/Context;

    move-result-object v3

    invoke-static {v3}, Lcom/google/android/gms/dynamic/b;->x(Ljava/lang/Object;)Lcom/google/android/gms/dynamic/a;

    move-result-object v3

    invoke-interface {v2, v3, v4}, Lcom/google/android/gms/internal/crash/k;->O1(Lcom/google/android/gms/dynamic/a;Lcom/google/android/gms/internal/crash/i;)V

    .line 9
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2, v3}, Lcom/google/android/gms/internal/crash/k;->m0(Ljava/util/List;)V

    .line 10
    iget-object v3, p0, Lcom/google/firebase/crash/h;->d:Lcom/google/firebase/crash/f;

    invoke-static {v3}, Lcom/google/firebase/crash/f;->b(Lcom/google/firebase/crash/f;)Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, Landroid/app/Application;

    invoke-static {v3}, Lcom/google/android/gms/common/api/internal/c;->c(Landroid/app/Application;)V

    .line 11
    invoke-static {}, Lcom/google/android/gms/common/api/internal/c;->b()Lcom/google/android/gms/common/api/internal/c;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/android/gms/common/api/internal/c;->d()Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_2

    :cond_1
    const/4 v1, 0x0

    :goto_2
    invoke-interface {v2, v1}, Lcom/google/android/gms/internal/crash/k;->l1(Z)V

    .line 12
    invoke-static {}, Lcom/google/android/gms/common/api/internal/c;->b()Lcom/google/android/gms/common/api/internal/c;

    move-result-object v1

    new-instance v3, Lcom/google/firebase/crash/i;

    invoke-direct {v3, p0}, Lcom/google/firebase/crash/i;-><init>(Lcom/google/firebase/crash/h;)V

    .line 13
    invoke-virtual {v1, v3}, Lcom/google/android/gms/common/api/internal/c;->a(Lcom/google/android/gms/common/api/internal/c$a;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    .line 14
    invoke-static {}, Lcom/google/android/gms/internal/crash/m;->b()Lcom/google/android/gms/internal/crash/m;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, 0x24

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "FirebaseCrash reporting initialized "

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 15
    iget-object v0, p0, Lcom/google/firebase/crash/h;->c:Lcom/google/firebase/crash/j;

    invoke-interface {v0, v2}, Lcom/google/firebase/crash/j;->a(Lcom/google/android/gms/internal/crash/k;)V

    return-void

    :catch_3
    move-exception v1

    const-string v2, "Failed to initialize crash reporting"

    .line 16
    invoke-static {v0, v2, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 17
    iget-object v0, p0, Lcom/google/firebase/crash/h;->d:Lcom/google/firebase/crash/f;

    invoke-static {v0}, Lcom/google/firebase/crash/f;->b(Lcom/google/firebase/crash/f;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v1}, Lcom/google/android/gms/common/util/h;->a(Landroid/content/Context;Ljava/lang/Throwable;)Z

    .line 18
    iget-object v0, p0, Lcom/google/firebase/crash/h;->c:Lcom/google/firebase/crash/j;

    invoke-interface {v0}, Lcom/google/firebase/crash/j;->h()V

    return-void
.end method
