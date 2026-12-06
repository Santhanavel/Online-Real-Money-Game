.class final Lcom/google/android/gms/common/api/internal/o2;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/google/android/gms/common/api/i;

.field final synthetic b:Lcom/google/android/gms/common/api/internal/r2;


# direct methods
.method constructor <init>(Lcom/google/android/gms/common/api/internal/r2;Lcom/google/android/gms/common/api/i;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    iput-object p2, p0, Lcom/google/android/gms/common/api/internal/o2;->a:Lcom/google/android/gms/common/api/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    :try_start_0
    sget-object v0, Lcom/google/android/gms/common/api/internal/BasePendingResult;->p:Ljava/lang/ThreadLocal;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    invoke-static {v0}, Lcom/google/android/gms/common/api/internal/r2;->b(Lcom/google/android/gms/common/api/internal/r2;)Lcom/google/android/gms/common/api/l;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lcom/google/android/gms/common/internal/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/common/api/l;

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->a:Lcom/google/android/gms/common/api/i;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/l;->b(Lcom/google/android/gms/common/api/i;)Lcom/google/android/gms/common/api/e;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    invoke-static {v1}, Lcom/google/android/gms/common/api/internal/r2;->c(Lcom/google/android/gms/common/api/internal/r2;)Lcom/google/android/gms/common/api/internal/p2;

    move-result-object v2

    invoke-static {v1}, Lcom/google/android/gms/common/api/internal/r2;->c(Lcom/google/android/gms/common/api/internal/r2;)Lcom/google/android/gms/common/api/internal/p2;

    move-result-object v1

    const/4 v3, 0x0

    .line 3
    invoke-virtual {v1, v3, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    .line 4
    invoke-virtual {v2, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sget-object v0, Lcom/google/android/gms/common/api/internal/BasePendingResult;->p:Ljava/lang/ThreadLocal;

    .line 5
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->a:Lcom/google/android/gms/common/api/i;

    .line 6
    invoke-static {v0, v1}, Lcom/google/android/gms/common/api/internal/r2;->e(Lcom/google/android/gms/common/api/internal/r2;Lcom/google/android/gms/common/api/i;)V

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    invoke-static {v0}, Lcom/google/android/gms/common/api/internal/r2;->d(Lcom/google/android/gms/common/api/internal/r2;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/common/api/d;

    if-eqz v0, :cond_0

    :goto_0
    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    .line 8
    invoke-virtual {v0, v1}, Lcom/google/android/gms/common/api/d;->r(Lcom/google/android/gms/common/api/internal/r2;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_1
    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    invoke-static {v1}, Lcom/google/android/gms/common/api/internal/r2;->c(Lcom/google/android/gms/common/api/internal/r2;)Lcom/google/android/gms/common/api/internal/p2;

    move-result-object v2

    invoke-static {v1}, Lcom/google/android/gms/common/api/internal/r2;->c(Lcom/google/android/gms/common/api/internal/r2;)Lcom/google/android/gms/common/api/internal/p2;

    move-result-object v1

    const/4 v3, 0x1

    .line 9
    invoke-virtual {v1, v3, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    .line 10
    invoke-virtual {v2, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 11
    sget-object v0, Lcom/google/android/gms/common/api/internal/BasePendingResult;->p:Ljava/lang/ThreadLocal;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->a:Lcom/google/android/gms/common/api/i;

    .line 12
    invoke-static {v0, v1}, Lcom/google/android/gms/common/api/internal/r2;->e(Lcom/google/android/gms/common/api/internal/r2;Lcom/google/android/gms/common/api/i;)V

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    invoke-static {v0}, Lcom/google/android/gms/common/api/internal/r2;->d(Lcom/google/android/gms/common/api/internal/r2;)Ljava/lang/ref/WeakReference;

    move-result-object v0

    .line 13
    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/common/api/d;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    .line 14
    :goto_1
    sget-object v1, Lcom/google/android/gms/common/api/internal/BasePendingResult;->p:Ljava/lang/ThreadLocal;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    iget-object v2, p0, Lcom/google/android/gms/common/api/internal/o2;->a:Lcom/google/android/gms/common/api/i;

    .line 15
    invoke-static {v1, v2}, Lcom/google/android/gms/common/api/internal/r2;->e(Lcom/google/android/gms/common/api/internal/r2;Lcom/google/android/gms/common/api/i;)V

    iget-object v1, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    invoke-static {v1}, Lcom/google/android/gms/common/api/internal/r2;->d(Lcom/google/android/gms/common/api/internal/r2;)Ljava/lang/ref/WeakReference;

    move-result-object v1

    .line 16
    invoke-virtual {v1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/android/gms/common/api/d;

    if-nez v1, :cond_1

    goto :goto_2

    .line 17
    :cond_1
    iget-object v2, p0, Lcom/google/android/gms/common/api/internal/o2;->b:Lcom/google/android/gms/common/api/internal/r2;

    .line 18
    invoke-virtual {v1, v2}, Lcom/google/android/gms/common/api/d;->r(Lcom/google/android/gms/common/api/internal/r2;)V

    .line 19
    :goto_2
    throw v0
.end method
