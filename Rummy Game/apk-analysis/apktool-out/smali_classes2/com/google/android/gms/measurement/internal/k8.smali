.class final Lcom/google/android/gms/measurement/internal/k8;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement-impl@@21.0.0"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/google/android/gms/measurement/internal/d8;

.field final synthetic b:J

.field final synthetic c:Lcom/google/android/gms/measurement/internal/m8;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/m8;Lcom/google/android/gms/measurement/internal/d8;J)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/k8;->c:Lcom/google/android/gms/measurement/internal/m8;

    iput-object p2, p0, Lcom/google/android/gms/measurement/internal/k8;->a:Lcom/google/android/gms/measurement/internal/d8;

    iput-wide p3, p0, Lcom/google/android/gms/measurement/internal/k8;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/k8;->c:Lcom/google/android/gms/measurement/internal/m8;

    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/k8;->a:Lcom/google/android/gms/measurement/internal/d8;

    iget-wide v2, p0, Lcom/google/android/gms/measurement/internal/k8;->b:J

    const/4 v4, 0x0

    invoke-static {v0, v1, v4, v2, v3}, Lcom/google/android/gms/measurement/internal/m8;->y(Lcom/google/android/gms/measurement/internal/m8;Lcom/google/android/gms/measurement/internal/d8;ZJ)V

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/k8;->c:Lcom/google/android/gms/measurement/internal/m8;

    const/4 v1, 0x0

    iput-object v1, v0, Lcom/google/android/gms/measurement/internal/m8;->e:Lcom/google/android/gms/measurement/internal/d8;

    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/k6;->a:Lcom/google/android/gms/measurement/internal/q5;

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/q5;->L()Lcom/google/android/gms/measurement/internal/m9;

    move-result-object v0

    .line 3
    invoke-virtual {v0, v1}, Lcom/google/android/gms/measurement/internal/m9;->u(Lcom/google/android/gms/measurement/internal/d8;)V

    return-void
.end method
