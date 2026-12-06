.class final Lp1/c/a/c/b/i/p;
.super Lcom/google/android/gms/location/x;
.source "com.google.android.gms:play-services-location@@18.0.0"


# instance fields
.field private final a:Lcom/google/android/gms/common/api/internal/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/common/api/internal/j<",
            "Lcom/google/android/gms/location/c;",
            ">;"
        }
    .end annotation
.end field


# virtual methods
.method public final declared-synchronized u(Landroid/location/Location;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lp1/c/a/c/b/i/p;->a:Lcom/google/android/gms/common/api/internal/j;

    .line 1
    new-instance v1, Lp1/c/a/c/b/i/o;

    invoke-direct {v1, p0, p1}, Lp1/c/a/c/b/i/o;-><init>(Lp1/c/a/c/b/i/p;Landroid/location/Location;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/j;->c(Lcom/google/android/gms/common/api/internal/j$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method
