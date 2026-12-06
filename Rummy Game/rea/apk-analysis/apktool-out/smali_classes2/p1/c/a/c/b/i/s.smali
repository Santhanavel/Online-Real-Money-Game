.class public final Lp1/c/a/c/b/i/s;
.super Lp1/c/a/c/b/i/c0;
.source "com.google.android.gms:play-services-location@@18.0.0"


# instance fields
.field private final I:Lp1/c/a/c/b/i/q;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/os/Looper;Lcom/google/android/gms/common/api/d$b;Lcom/google/android/gms/common/api/d$c;Ljava/lang/String;Lcom/google/android/gms/common/internal/e;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p6}, Lp1/c/a/c/b/i/c0;-><init>(Landroid/content/Context;Landroid/os/Looper;Lcom/google/android/gms/common/api/d$b;Lcom/google/android/gms/common/api/d$c;Ljava/lang/String;Lcom/google/android/gms/common/internal/e;)V

    new-instance p2, Lp1/c/a/c/b/i/q;

    iget-object p3, p0, Lp1/c/a/c/b/i/c0;->H:Lp1/c/a/c/b/i/y;

    .line 2
    invoke-direct {p2, p1, p3}, Lp1/c/a/c/b/i/q;-><init>(Landroid/content/Context;Lp1/c/a/c/b/i/y;)V

    iput-object p2, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    return-void
.end method


# virtual methods
.method public final W()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final b()V
    .locals 4

    iget-object v0, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 1
    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/google/android/gms/common/internal/c;->isConnected()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    :try_start_1
    iget-object v1, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 3
    invoke-virtual {v1}, Lp1/c/a/c/b/i/q;->f()V

    iget-object v1, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 4
    invoke-virtual {v1}, Lp1/c/a/c/b/i/q;->g()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    move-exception v1

    :try_start_2
    const-string v2, "LocationClientImpl"

    const-string v3, "Client disconnected before listeners could be cleaned up"

    .line 5
    invoke-static {v2, v3, v1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 6
    :cond_0
    :goto_0
    invoke-super {p0}, Lcom/google/android/gms/common/internal/c;->b()V

    .line 7
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method public final r0(Lp1/c/a/c/b/i/u;Lcom/google/android/gms/common/api/internal/j;Lp1/c/a/c/b/i/f;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/c/a/c/b/i/u;",
            "Lcom/google/android/gms/common/api/internal/j<",
            "Lcom/google/android/gms/location/b;",
            ">;",
            "Lp1/c/a/c/b/i/f;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 1
    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 2
    invoke-virtual {v1, p1, p2, p3}, Lp1/c/a/c/b/i/q;->c(Lp1/c/a/c/b/i/u;Lcom/google/android/gms/common/api/internal/j;Lp1/c/a/c/b/i/f;)V

    .line 3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public final s0(Lcom/google/android/gms/common/api/internal/j$a;Lp1/c/a/c/b/i/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/common/api/internal/j$a<",
            "Lcom/google/android/gms/location/b;",
            ">;",
            "Lp1/c/a/c/b/i/f;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 1
    invoke-virtual {v0, p1, p2}, Lp1/c/a/c/b/i/q;->d(Lcom/google/android/gms/common/api/internal/j$a;Lp1/c/a/c/b/i/f;)V

    return-void
.end method

.method public final t0(Lcom/google/android/gms/location/e;Lcom/google/android/gms/common/api/internal/e;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/location/e;",
            "Lcom/google/android/gms/common/api/internal/e<",
            "Lcom/google/android/gms/location/g;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/common/internal/c;->v()V

    const/4 p3, 0x1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "locationSettingsRequest can\'t be null nor empty."

    .line 2
    invoke-static {v1, v2}, Lcom/google/android/gms/common/internal/r;->b(ZLjava/lang/Object;)V

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    const/4 p3, 0x0

    :goto_1
    const-string v0, "listener can\'t be null."

    .line 3
    invoke-static {p3, v0}, Lcom/google/android/gms/common/internal/r;->b(ZLjava/lang/Object;)V

    new-instance p3, Lp1/c/a/c/b/i/r;

    .line 4
    invoke-direct {p3, p2}, Lp1/c/a/c/b/i/r;-><init>(Lcom/google/android/gms/common/api/internal/e;)V

    .line 5
    invoke-virtual {p0}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object p2

    check-cast p2, Lp1/c/a/c/b/i/h;

    const/4 v0, 0x0

    invoke-interface {p2, p1, p3, v0}, Lp1/c/a/c/b/i/h;->n(Lcom/google/android/gms/location/e;Lp1/c/a/c/b/i/j;Ljava/lang/String;)V

    return-void
.end method

.method public final u0(Ljava/lang/String;)Landroid/location/Location;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/common/internal/c;->n()[Lcom/google/android/gms/common/d;

    move-result-object v0

    .line 2
    sget-object v1, Lcom/google/android/gms/location/o0;->c:Lcom/google/android/gms/common/d;

    invoke-static {v0, v1}, Lcom/google/android/gms/common/util/b;->c([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 3
    invoke-virtual {v0, p1}, Lp1/c/a/c/b/i/q;->a(Ljava/lang/String;)Landroid/location/Location;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object p1, p0, Lp1/c/a/c/b/i/s;->I:Lp1/c/a/c/b/i/q;

    .line 4
    invoke-virtual {p1}, Lp1/c/a/c/b/i/q;->b()Landroid/location/Location;

    move-result-object p1

    return-object p1
.end method
