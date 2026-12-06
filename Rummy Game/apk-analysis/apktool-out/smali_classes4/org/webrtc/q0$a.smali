.class Lorg/webrtc/q0$a;
.super Ljava/lang/Object;
.source "EglRenderer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/q0;


# direct methods
.method constructor <init>(Lorg/webrtc/q0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->c(Lorg/webrtc/q0;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->d(Lorg/webrtc/q0;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    invoke-static {v1}, Lorg/webrtc/q0;->e(Lorg/webrtc/q0;)Landroid/os/Handler;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 4
    iget-object v1, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    invoke-static {v1}, Lorg/webrtc/q0;->e(Lorg/webrtc/q0;)Landroid/os/Handler;

    move-result-object v1

    iget-object v2, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    invoke-static {v2}, Lorg/webrtc/q0;->g(Lorg/webrtc/q0;)Ljava/lang/Runnable;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 5
    iget-object v1, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    invoke-static {v1}, Lorg/webrtc/q0;->e(Lorg/webrtc/q0;)Landroid/os/Handler;

    move-result-object v1

    iget-object v2, p0, Lorg/webrtc/q0$a;->a:Lorg/webrtc/q0;

    .line 6
    invoke-static {v2}, Lorg/webrtc/q0;->g(Lorg/webrtc/q0;)Ljava/lang/Runnable;

    move-result-object v2

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x4

    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v3

    .line 7
    invoke-virtual {v1, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 8
    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
