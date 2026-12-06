.class final Lcom/google/android/gms/internal/measurement/x2;
.super Lcom/google/android/gms/internal/measurement/p2;
.source "com.google.android.gms:play-services-measurement-sdk-api@@21.0.0"


# instance fields
.field final synthetic e:Landroid/app/Activity;

.field final synthetic f:Lcom/google/android/gms/internal/measurement/a1;

.field final synthetic g:Lcom/google/android/gms/internal/measurement/z2;


# direct methods
.method constructor <init>(Lcom/google/android/gms/internal/measurement/z2;Landroid/app/Activity;Lcom/google/android/gms/internal/measurement/a1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/x2;->g:Lcom/google/android/gms/internal/measurement/z2;

    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/x2;->e:Landroid/app/Activity;

    iput-object p3, p0, Lcom/google/android/gms/internal/measurement/x2;->f:Lcom/google/android/gms/internal/measurement/a1;

    iget-object p1, p1, Lcom/google/android/gms/internal/measurement/z2;->a:Lcom/google/android/gms/internal/measurement/a3;

    const/4 p2, 0x1

    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/measurement/p2;-><init>(Lcom/google/android/gms/internal/measurement/a3;Z)V

    return-void
.end method


# virtual methods
.method final a()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/x2;->g:Lcom/google/android/gms/internal/measurement/z2;

    iget-object v0, v0, Lcom/google/android/gms/internal/measurement/z2;->a:Lcom/google/android/gms/internal/measurement/a3;

    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/a3;->v(Lcom/google/android/gms/internal/measurement/a3;)Lcom/google/android/gms/internal/measurement/e1;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/gms/common/internal/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/internal/measurement/e1;

    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/x2;->e:Landroid/app/Activity;

    .line 2
    invoke-static {v1}, Lcom/google/android/gms/dynamic/b;->x(Ljava/lang/Object;)Lcom/google/android/gms/dynamic/a;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/gms/internal/measurement/x2;->f:Lcom/google/android/gms/internal/measurement/a1;

    iget-wide v3, p0, Lcom/google/android/gms/internal/measurement/p2;->b:J

    .line 3
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/google/android/gms/internal/measurement/e1;->onActivitySaveInstanceState(Lcom/google/android/gms/dynamic/a;Lcom/google/android/gms/internal/measurement/h1;J)V

    return-void
.end method
