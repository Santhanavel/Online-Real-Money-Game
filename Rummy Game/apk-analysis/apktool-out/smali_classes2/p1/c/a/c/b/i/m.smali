.class final Lp1/c/a/c/b/i/m;
.super Lcom/google/android/gms/location/u;
.source "com.google.android.gms:play-services-location@@18.0.0"


# instance fields
.field private final a:Lcom/google/android/gms/common/api/internal/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/gms/common/api/internal/j<",
            "Lcom/google/android/gms/location/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/android/gms/common/api/internal/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/gms/common/api/internal/j<",
            "Lcom/google/android/gms/location/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/location/u;-><init>()V

    iput-object p1, p0, Lp1/c/a/c/b/i/m;->a:Lcom/google/android/gms/common/api/internal/j;

    return-void
.end method


# virtual methods
.method public final declared-synchronized E()V
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lp1/c/a/c/b/i/m;->a:Lcom/google/android/gms/common/api/internal/j;

    .line 1
    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/j;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final H(Lcom/google/android/gms/location/LocationResult;)V
    .locals 2

    iget-object v0, p0, Lp1/c/a/c/b/i/m;->a:Lcom/google/android/gms/common/api/internal/j;

    .line 1
    new-instance v1, Lp1/c/a/c/b/i/k;

    invoke-direct {v1, p0, p1}, Lp1/c/a/c/b/i/k;-><init>(Lp1/c/a/c/b/i/m;Lcom/google/android/gms/location/LocationResult;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/j;->c(Lcom/google/android/gms/common/api/internal/j$b;)V

    return-void
.end method

.method public final f0(Lcom/google/android/gms/location/LocationAvailability;)V
    .locals 2

    iget-object v0, p0, Lp1/c/a/c/b/i/m;->a:Lcom/google/android/gms/common/api/internal/j;

    .line 1
    new-instance v1, Lp1/c/a/c/b/i/l;

    invoke-direct {v1, p0, p1}, Lp1/c/a/c/b/i/l;-><init>(Lp1/c/a/c/b/i/m;Lcom/google/android/gms/location/LocationAvailability;)V

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/internal/j;->c(Lcom/google/android/gms/common/api/internal/j$b;)V

    return-void
.end method
