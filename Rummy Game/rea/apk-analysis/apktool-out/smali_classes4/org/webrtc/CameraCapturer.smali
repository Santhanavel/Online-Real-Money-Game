.class abstract Lorg/webrtc/CameraCapturer;
.super Ljava/lang/Object;
.source "CameraCapturer.java"

# interfaces
.implements Lorg/webrtc/g0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/CameraCapturer$SwitchState;
    }
.end annotation


# instance fields
.field private final a:Lorg/webrtc/e0;

.field private final b:Lorg/webrtc/g0$a;

.field private final c:Landroid/os/Handler;

.field private final d:Lorg/webrtc/CameraSession$a;

.field private final e:Lorg/webrtc/CameraSession$b;

.field private final f:Ljava/lang/Runnable;

.field private g:Landroid/os/Handler;

.field private h:Landroid/content/Context;

.field private i:Lorg/webrtc/h0;

.field private j:Lorg/webrtc/u1;

.field private final k:Ljava/lang/Object;

.field private l:Z

.field private m:Lorg/webrtc/CameraSession;

.field private n:Ljava/lang/String;

.field private o:Ljava/lang/String;

.field private p:I

.field private q:I

.field private r:I

.field private s:I

.field private t:Lorg/webrtc/CameraCapturer$SwitchState;

.field private u:Lorg/webrtc/g0$c;

.field private v:Lorg/webrtc/g0$b;

.field private w:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lorg/webrtc/g0$a;Lorg/webrtc/e0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lorg/webrtc/CameraCapturer$a;

    invoke-direct {v0, p0}, Lorg/webrtc/CameraCapturer$a;-><init>(Lorg/webrtc/CameraCapturer;)V

    iput-object v0, p0, Lorg/webrtc/CameraCapturer;->d:Lorg/webrtc/CameraSession$a;

    .line 3
    new-instance v0, Lorg/webrtc/CameraCapturer$b;

    invoke-direct {v0, p0}, Lorg/webrtc/CameraCapturer$b;-><init>(Lorg/webrtc/CameraCapturer;)V

    iput-object v0, p0, Lorg/webrtc/CameraCapturer;->e:Lorg/webrtc/CameraSession$b;

    .line 4
    new-instance v0, Lorg/webrtc/CameraCapturer$c;

    invoke-direct {v0, p0}, Lorg/webrtc/CameraCapturer$c;-><init>(Lorg/webrtc/CameraCapturer;)V

    iput-object v0, p0, Lorg/webrtc/CameraCapturer;->f:Ljava/lang/Runnable;

    .line 5
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/CameraCapturer;->k:Ljava/lang/Object;

    .line 6
    sget-object v0, Lorg/webrtc/CameraCapturer$SwitchState;->IDLE:Lorg/webrtc/CameraCapturer$SwitchState;

    iput-object v0, p0, Lorg/webrtc/CameraCapturer;->t:Lorg/webrtc/CameraCapturer$SwitchState;

    if-nez p2, :cond_0

    .line 7
    new-instance p2, Lorg/webrtc/CameraCapturer$d;

    invoke-direct {p2, p0}, Lorg/webrtc/CameraCapturer$d;-><init>(Lorg/webrtc/CameraCapturer;)V

    .line 8
    :cond_0
    iput-object p2, p0, Lorg/webrtc/CameraCapturer;->b:Lorg/webrtc/g0$a;

    .line 9
    iput-object p3, p0, Lorg/webrtc/CameraCapturer;->a:Lorg/webrtc/e0;

    .line 10
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->n:Ljava/lang/String;

    .line 11
    invoke-interface {p3}, Lorg/webrtc/e0;->a()[Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 12
    new-instance p2, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object p3

    invoke-direct {p2, p3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object p2, p0, Lorg/webrtc/CameraCapturer;->c:Landroid/os/Handler;

    .line 13
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_2

    .line 14
    iget-object p2, p0, Lorg/webrtc/CameraCapturer;->n:Ljava/lang/String;

    invoke-interface {p1, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    .line 15
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Camera name "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p3, p0, Lorg/webrtc/CameraCapturer;->n:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " does not match any known camera device."

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 16
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "No cameras attached."

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static synthetic A(Lorg/webrtc/CameraCapturer;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/CameraCapturer;->q:I

    return p0
.end method

.method static synthetic B(Lorg/webrtc/CameraCapturer;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/CameraCapturer;->r:I

    return p0
.end method

.method static synthetic C(Lorg/webrtc/CameraCapturer;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->c:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic D(Lorg/webrtc/CameraCapturer;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->k:Ljava/lang/Object;

    return-object p0
.end method

.method static synthetic E(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/h0;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->i:Lorg/webrtc/h0;

    return-object p0
.end method

.method static synthetic F(Lorg/webrtc/CameraCapturer;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/webrtc/CameraCapturer;->l:Z

    return p1
.end method

.method static synthetic G(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/CameraSession;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    return-object p0
.end method

.method static synthetic H(Lorg/webrtc/CameraCapturer;Lorg/webrtc/CameraSession;)Lorg/webrtc/CameraSession;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    return-object p1
.end method

.method static synthetic I(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/g0$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->v:Lorg/webrtc/g0$b;

    return-object p0
.end method

.method static synthetic J(Lorg/webrtc/CameraCapturer;Lorg/webrtc/g0$b;)Lorg/webrtc/g0$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->v:Lorg/webrtc/g0$b;

    return-object p1
.end method

.method static synthetic K(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/u1;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->j:Lorg/webrtc/u1;

    return-object p0
.end method

.method private L()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->g:Landroid/os/Handler;

    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    const-string v0, "CameraCapturer"

    const-string v1, "Check is on camera thread failed."

    .line 2
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Not on camera thread."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private N(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->c:Landroid/os/Handler;

    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->f:Ljava/lang/Runnable;

    add-int/lit16 v2, p1, 0x2710

    int-to-long v2, v2

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 2
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->g:Landroid/os/Handler;

    new-instance v1, Lorg/webrtc/CameraCapturer$e;

    invoke-direct {v1, p0}, Lorg/webrtc/CameraCapturer$e;-><init>(Lorg/webrtc/CameraCapturer;)V

    int-to-long v2, p1

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private O(Ljava/lang/String;Lorg/webrtc/g0$c;)V
    .locals 1

    const-string v0, "CameraCapturer"

    .line 1
    invoke-static {v0, p1}, Lorg/webrtc/Logging;->d(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    .line 2
    invoke-interface {p2, p1}, Lorg/webrtc/g0$c;->b(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method private P(Lorg/webrtc/g0$c;Ljava/lang/String;)V
    .locals 4

    const-string v0, "CameraCapturer"

    const-string v1, "switchCamera internal"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->a:Lorg/webrtc/e0;

    invoke-interface {v0}, Lorg/webrtc/e0;->a()[Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Attempted to switch to unknown camera device "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2, p1}, Lorg/webrtc/CameraCapturer;->O(Ljava/lang/String;Lorg/webrtc/g0$c;)V

    return-void

    .line 5
    :cond_0
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->k:Ljava/lang/Object;

    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->t:Lorg/webrtc/CameraCapturer$SwitchState;

    sget-object v2, Lorg/webrtc/CameraCapturer$SwitchState;->IDLE:Lorg/webrtc/CameraCapturer$SwitchState;

    if-eq v1, v2, :cond_1

    const-string p2, "Camera switch already in progress."

    .line 7
    invoke-direct {p0, p2, p1}, Lorg/webrtc/CameraCapturer;->O(Ljava/lang/String;Lorg/webrtc/g0$c;)V

    .line 8
    monitor-exit v0

    return-void

    .line 9
    :cond_1
    iget-boolean v1, p0, Lorg/webrtc/CameraCapturer;->l:Z

    if-nez v1, :cond_2

    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    if-nez v1, :cond_2

    const-string p2, "switchCamera: camera is not running."

    .line 10
    invoke-direct {p0, p2, p1}, Lorg/webrtc/CameraCapturer;->O(Ljava/lang/String;Lorg/webrtc/g0$c;)V

    .line 11
    monitor-exit v0

    return-void

    .line 12
    :cond_2
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->u:Lorg/webrtc/g0$c;

    .line 13
    iget-boolean p1, p0, Lorg/webrtc/CameraCapturer;->l:Z

    if-eqz p1, :cond_3

    .line 14
    sget-object p1, Lorg/webrtc/CameraCapturer$SwitchState;->PENDING:Lorg/webrtc/CameraCapturer$SwitchState;

    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->t:Lorg/webrtc/CameraCapturer$SwitchState;

    .line 15
    iput-object p2, p0, Lorg/webrtc/CameraCapturer;->o:Ljava/lang/String;

    .line 16
    monitor-exit v0

    return-void

    .line 17
    :cond_3
    sget-object p1, Lorg/webrtc/CameraCapturer$SwitchState;->IN_PROGRESS:Lorg/webrtc/CameraCapturer$SwitchState;

    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->t:Lorg/webrtc/CameraCapturer$SwitchState;

    const-string p1, "CameraCapturer"

    const-string v1, "switchCamera: Stopping session"

    .line 18
    invoke-static {p1, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    iget-object p1, p0, Lorg/webrtc/CameraCapturer;->v:Lorg/webrtc/g0$b;

    invoke-virtual {p1}, Lorg/webrtc/g0$b;->j()V

    const/4 p1, 0x0

    .line 20
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->v:Lorg/webrtc/g0$b;

    .line 21
    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    .line 22
    iget-object v2, p0, Lorg/webrtc/CameraCapturer;->g:Landroid/os/Handler;

    new-instance v3, Lorg/webrtc/CameraCapturer$h;

    invoke-direct {v3, p0, v1}, Lorg/webrtc/CameraCapturer$h;-><init>(Lorg/webrtc/CameraCapturer;Lorg/webrtc/CameraSession;)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 23
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    .line 24
    iput-object p2, p0, Lorg/webrtc/CameraCapturer;->n:Ljava/lang/String;

    const/4 p1, 0x1

    .line 25
    iput-boolean p1, p0, Lorg/webrtc/CameraCapturer;->l:Z

    .line 26
    iput p1, p0, Lorg/webrtc/CameraCapturer;->s:I

    const/4 p1, 0x0

    .line 27
    invoke-direct {p0, p1}, Lorg/webrtc/CameraCapturer;->N(I)V

    .line 28
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string p1, "CameraCapturer"

    const-string p2, "switchCamera done"

    .line 29
    invoke-static {p1, p2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method static synthetic a(Lorg/webrtc/CameraCapturer;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/CameraCapturer;->L()V

    return-void
.end method

.method static synthetic g(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/CameraCapturer$SwitchState;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->t:Lorg/webrtc/CameraCapturer$SwitchState;

    return-object p0
.end method

.method static synthetic h(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/g0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->b:Lorg/webrtc/g0$a;

    return-object p0
.end method

.method static synthetic i(Lorg/webrtc/CameraCapturer;Lorg/webrtc/CameraCapturer$SwitchState;)Lorg/webrtc/CameraCapturer$SwitchState;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->t:Lorg/webrtc/CameraCapturer$SwitchState;

    return-object p1
.end method

.method static synthetic j(Lorg/webrtc/CameraCapturer;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lorg/webrtc/CameraCapturer;->w:Z

    return p0
.end method

.method static synthetic k(Lorg/webrtc/CameraCapturer;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/webrtc/CameraCapturer;->w:Z

    return p1
.end method

.method static synthetic l(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/g0$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->u:Lorg/webrtc/g0$c;

    return-object p0
.end method

.method static synthetic m(Lorg/webrtc/CameraCapturer;Lorg/webrtc/g0$c;)Lorg/webrtc/g0$c;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->u:Lorg/webrtc/g0$c;

    return-object p1
.end method

.method static synthetic n(Lorg/webrtc/CameraCapturer;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->n:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic o(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/e0;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->a:Lorg/webrtc/e0;

    return-object p0
.end method

.method static synthetic p(Lorg/webrtc/CameraCapturer;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->o:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic q(Lorg/webrtc/CameraCapturer;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->o:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic r(Lorg/webrtc/CameraCapturer;Lorg/webrtc/g0$c;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lorg/webrtc/CameraCapturer;->P(Lorg/webrtc/g0$c;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic s(Lorg/webrtc/CameraCapturer;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/CameraCapturer;->s:I

    return p0
.end method

.method static synthetic t(Lorg/webrtc/CameraCapturer;)I
    .locals 2

    .line 1
    iget v0, p0, Lorg/webrtc/CameraCapturer;->s:I

    add-int/lit8 v1, v0, -0x1

    iput v1, p0, Lorg/webrtc/CameraCapturer;->s:I

    return v0
.end method

.method static synthetic u(Lorg/webrtc/CameraCapturer;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/CameraCapturer;->N(I)V

    return-void
.end method

.method static synthetic v(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/CameraSession$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->d:Lorg/webrtc/CameraSession$a;

    return-object p0
.end method

.method static synthetic w(Lorg/webrtc/CameraCapturer;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->f:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic x(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/CameraSession$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->e:Lorg/webrtc/CameraSession$b;

    return-object p0
.end method

.method static synthetic y(Lorg/webrtc/CameraCapturer;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/CameraCapturer;->h:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic z(Lorg/webrtc/CameraCapturer;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/CameraCapturer;->p:I

    return p0
.end method


# virtual methods
.method protected abstract M(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Lorg/webrtc/u1;Ljava/lang/String;III)V
.end method

.method public b(Lorg/webrtc/g0$c;Ljava/lang/String;)V
    .locals 2

    const-string v0, "CameraCapturer"

    const-string v1, "switchCamera"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->g:Landroid/os/Handler;

    new-instance v1, Lorg/webrtc/CameraCapturer$g;

    invoke-direct {v1, p0, p1, p2}, Lorg/webrtc/CameraCapturer$g;-><init>(Lorg/webrtc/CameraCapturer;Lorg/webrtc/g0$c;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public c(III)V
    .locals 3

    const-string v0, "CameraCapturer"

    .line 1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "changeCaptureFormat: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "@"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->k:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    invoke-virtual {p0}, Lorg/webrtc/CameraCapturer;->d()V

    .line 4
    invoke-virtual {p0, p1, p2, p3}, Lorg/webrtc/CameraCapturer;->e(III)V

    .line 5
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public d()V
    .locals 5

    const-string v0, "CameraCapturer"

    const-string v1, "Stop capture"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->k:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :goto_0
    :try_start_0
    iget-boolean v1, p0, Lorg/webrtc/CameraCapturer;->l:Z

    if-eqz v1, :cond_0

    const-string v1, "CameraCapturer"

    const-string v2, "Stop capture: Waiting for session to open"

    .line 4
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    :try_start_1
    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->k:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/lang/Object;->wait()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catch_0
    :try_start_2
    const-string v1, "CameraCapturer"

    const-string v2, "Stop capture interrupted while waiting for the session to open."

    .line 6
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    .line 8
    monitor-exit v0

    return-void

    .line 9
    :cond_0
    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    if-eqz v1, :cond_1

    const-string v1, "CameraCapturer"

    const-string v2, "Stop capture: Nulling session"

    .line 10
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->v:Lorg/webrtc/g0$b;

    invoke-virtual {v1}, Lorg/webrtc/g0$b;->j()V

    const/4 v1, 0x0

    .line 12
    iput-object v1, p0, Lorg/webrtc/CameraCapturer;->v:Lorg/webrtc/g0$b;

    .line 13
    iget-object v2, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    .line 14
    iget-object v3, p0, Lorg/webrtc/CameraCapturer;->g:Landroid/os/Handler;

    new-instance v4, Lorg/webrtc/CameraCapturer$f;

    invoke-direct {v4, p0, v2}, Lorg/webrtc/CameraCapturer$f;-><init>(Lorg/webrtc/CameraCapturer;Lorg/webrtc/CameraSession;)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    iput-object v1, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    .line 16
    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->i:Lorg/webrtc/h0;

    invoke-interface {v1}, Lorg/webrtc/h0;->c()V

    goto :goto_1

    :cond_1
    const-string v1, "CameraCapturer"

    const-string v2, "Stop capture: No session open"

    .line 17
    invoke-static {v1, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v0, "CameraCapturer"

    const-string v1, "Stop capture done"

    .line 19
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception v1

    .line 20
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v1
.end method

.method public e(III)V
    .locals 3

    const-string v0, "CameraCapturer"

    .line 1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "startCapture: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "@"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->h:Landroid/content/Context;

    if-eqz v0, :cond_2

    .line 3
    iget-object v0, p0, Lorg/webrtc/CameraCapturer;->k:Ljava/lang/Object;

    monitor-enter v0

    .line 4
    :try_start_0
    iget-boolean v1, p0, Lorg/webrtc/CameraCapturer;->l:Z

    if-nez v1, :cond_1

    iget-object v1, p0, Lorg/webrtc/CameraCapturer;->m:Lorg/webrtc/CameraSession;

    if-eqz v1, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    iput p1, p0, Lorg/webrtc/CameraCapturer;->p:I

    .line 6
    iput p2, p0, Lorg/webrtc/CameraCapturer;->q:I

    .line 7
    iput p3, p0, Lorg/webrtc/CameraCapturer;->r:I

    const/4 p1, 0x1

    .line 8
    iput-boolean p1, p0, Lorg/webrtc/CameraCapturer;->l:Z

    const/4 p1, 0x3

    .line 9
    iput p1, p0, Lorg/webrtc/CameraCapturer;->s:I

    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lorg/webrtc/CameraCapturer;->N(I)V

    .line 11
    monitor-exit v0

    return-void

    :cond_1
    :goto_0
    const-string p1, "CameraCapturer"

    const-string p2, "Session already open"

    .line 12
    invoke-static {p1, p2}, Lorg/webrtc/Logging;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    .line 14
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 15
    :cond_2
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "CameraCapturer must be initialized before calling startCapture."

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f(Lorg/webrtc/u1;Landroid/content/Context;Lorg/webrtc/h0;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lorg/webrtc/CameraCapturer;->h:Landroid/content/Context;

    .line 2
    iput-object p3, p0, Lorg/webrtc/CameraCapturer;->i:Lorg/webrtc/h0;

    .line 3
    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->j:Lorg/webrtc/u1;

    .line 4
    invoke-virtual {p1}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, Lorg/webrtc/CameraCapturer;->g:Landroid/os/Handler;

    return-void
.end method
