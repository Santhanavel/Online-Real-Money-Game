.class abstract Lcom/google/android/gms/internal/crash/c;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final a:Lcom/google/firebase/crash/FirebaseCrash$a;

.field private final b:Landroid/content/Context;

.field private final c:Lcom/google/android/gms/tasks/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/tasks/f<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/google/firebase/crash/FirebaseCrash$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/google/android/gms/internal/crash/c;->a:Lcom/google/firebase/crash/FirebaseCrash$a;

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/gms/internal/crash/c;->b:Landroid/content/Context;

    .line 4
    new-instance p1, Lcom/google/android/gms/tasks/f;

    invoke-direct {p1}, Lcom/google/android/gms/tasks/f;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/crash/c;->c:Lcom/google/android/gms/tasks/f;

    return-void
.end method


# virtual methods
.method protected abstract a()Ljava/lang/String;
.end method

.method public b()Lcom/google/android/gms/tasks/Task;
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
    iget-object v0, p0, Lcom/google/android/gms/internal/crash/c;->c:Lcom/google/android/gms/tasks/f;

    invoke-virtual {v0}, Lcom/google/android/gms/tasks/f;->a()Lcom/google/android/gms/tasks/Task;

    move-result-object v0

    return-object v0
.end method

.method protected abstract c(Lcom/google/android/gms/internal/crash/k;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation
.end method

.method protected d()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/crash/c;->a:Lcom/google/firebase/crash/FirebaseCrash$a;

    invoke-interface {v0}, Lcom/google/firebase/crash/FirebaseCrash$a;->g()Lcom/google/android/gms/internal/crash/k;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 2
    invoke-interface {v0}, Lcom/google/android/gms/internal/crash/k;->F()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/crash/c;->d()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Firebase Crash reporting is not enabled"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 4
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lcom/google/android/gms/internal/crash/c;->c(Lcom/google/android/gms/internal/crash/k;)V

    .line 5
    iget-object v0, p0, Lcom/google/android/gms/internal/crash/c;->c:Lcom/google/android/gms/tasks/f;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/google/android/gms/tasks/f;->c(Ljava/lang/Object;)V

    return-void

    .line 6
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Firebase Crash api is not available"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    .line 7
    :goto_1
    iget-object v1, p0, Lcom/google/android/gms/internal/crash/c;->b:Landroid/content/Context;

    invoke-static {v1, v0}, Lcom/google/android/gms/common/util/h;->a(Landroid/content/Context;Ljava/lang/Throwable;)Z

    .line 8
    invoke-virtual {p0}, Lcom/google/android/gms/internal/crash/c;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, "FirebaseCrash"

    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 9
    iget-object v1, p0, Lcom/google/android/gms/internal/crash/c;->c:Lcom/google/android/gms/tasks/f;

    invoke-virtual {v1, v0}, Lcom/google/android/gms/tasks/f;->b(Ljava/lang/Exception;)V

    return-void
.end method
