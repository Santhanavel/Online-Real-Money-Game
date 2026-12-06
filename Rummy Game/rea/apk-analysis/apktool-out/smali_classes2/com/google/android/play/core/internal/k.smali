.class final Lcom/google/android/play/core/internal/k;
.super Lcom/google/android/play/core/internal/h;


# instance fields
.field final synthetic b:Lcom/google/android/play/core/internal/q;


# direct methods
.method constructor <init>(Lcom/google/android/play/core/internal/q;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    invoke-direct {p0}, Lcom/google/android/play/core/internal/h;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    invoke-static {v0}, Lcom/google/android/play/core/internal/q;->e(Lcom/google/android/play/core/internal/q;)Landroid/os/IInterface;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    invoke-static {v0}, Lcom/google/android/play/core/internal/q;->f(Lcom/google/android/play/core/internal/q;)Lcom/google/android/play/core/internal/g;

    move-result-object v0

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "Unbind from service."

    invoke-virtual {v0, v2, v1}, Lcom/google/android/play/core/internal/g;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    invoke-static {v0}, Lcom/google/android/play/core/internal/q;->h(Lcom/google/android/play/core/internal/q;)Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    invoke-static {v1}, Lcom/google/android/play/core/internal/q;->g(Lcom/google/android/play/core/internal/q;)Landroid/content/ServiceConnection;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    iget-object v0, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    invoke-static {v0}, Lcom/google/android/play/core/internal/q;->q(Lcom/google/android/play/core/internal/q;)V

    iget-object v0, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/google/android/play/core/internal/q;->o(Lcom/google/android/play/core/internal/q;Landroid/os/IInterface;)V

    iget-object v0, p0, Lcom/google/android/play/core/internal/k;->b:Lcom/google/android/play/core/internal/q;

    invoke-static {v0}, Lcom/google/android/play/core/internal/q;->p(Lcom/google/android/play/core/internal/q;)V

    :cond_0
    return-void
.end method
