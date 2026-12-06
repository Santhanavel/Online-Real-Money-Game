.class final Lcom/google/android/gms/location/k;
.super Lcom/google/android/gms/location/p;
.source "com.google.android.gms:play-services-location@@18.0.0"


# instance fields
.field final synthetic b:Lcom/google/android/gms/common/api/internal/j;

.field final synthetic c:Lcom/google/android/gms/location/a;


# direct methods
.method constructor <init>(Lcom/google/android/gms/location/a;Lcom/google/android/gms/common/api/internal/j;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/location/k;->c:Lcom/google/android/gms/location/a;

    iput-object p2, p0, Lcom/google/android/gms/location/k;->b:Lcom/google/android/gms/common/api/internal/j;

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/location/p;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    check-cast p1, Lp1/c/a/c/b/i/s;

    check-cast p2, Lcom/google/android/gms/tasks/f;

    invoke-virtual {p0}, Lcom/google/android/gms/location/p;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/location/k;->c:Lcom/google/android/gms/location/a;

    new-instance v1, Lcom/google/android/gms/location/l;

    .line 2
    invoke-direct {v1, v0, p2}, Lcom/google/android/gms/location/l;-><init>(Lcom/google/android/gms/location/a;Lcom/google/android/gms/tasks/f;)V

    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/location/k;->b:Lcom/google/android/gms/common/api/internal/j;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/common/api/internal/j;->b()Lcom/google/android/gms/common/api/internal/j$a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {p1, v0, v1}, Lp1/c/a/c/b/i/s;->s0(Lcom/google/android/gms/common/api/internal/j$a;Lp1/c/a/c/b/i/f;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 5
    invoke-virtual {p2, p1}, Lcom/google/android/gms/tasks/f;->d(Ljava/lang/Exception;)Z

    :cond_0
    return-void
.end method
