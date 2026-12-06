.class public Lorg/webrtc/t1;
.super Lorg/webrtc/q0;
.source "SurfaceEglRenderer.java"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;


# instance fields
.field private S:Lorg/webrtc/RendererCommon$c;

.field private final T:Ljava/lang/Object;

.field private U:Z

.field private V:Z

.field private W:I

.field private X:I

.field private Y:I


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/q0;-><init>(Ljava/lang/String;)V

    .line 2
    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/t1;->T:Ljava/lang/Object;

    return-void
.end method

.method private E(Lorg/webrtc/VideoFrame;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lorg/webrtc/t1;->T:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-boolean v1, p0, Lorg/webrtc/t1;->U:Z

    if-eqz v1, :cond_0

    .line 3
    monitor-exit v0

    return-void

    .line 4
    :cond_0
    iget-boolean v1, p0, Lorg/webrtc/t1;->V:Z

    if-nez v1, :cond_1

    const/4 v1, 0x1

    .line 5
    iput-boolean v1, p0, Lorg/webrtc/t1;->V:Z

    const-string v1, "Reporting first rendered frame."

    .line 6
    invoke-direct {p0, v1}, Lorg/webrtc/t1;->r(Ljava/lang/String;)V

    .line 7
    iget-object v1, p0, Lorg/webrtc/t1;->S:Lorg/webrtc/RendererCommon$c;

    if-eqz v1, :cond_1

    .line 8
    iget-object v1, p0, Lorg/webrtc/t1;->S:Lorg/webrtc/RendererCommon$c;

    invoke-interface {v1}, Lorg/webrtc/RendererCommon$c;->b()V

    .line 9
    :cond_1
    iget v1, p0, Lorg/webrtc/t1;->W:I

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->c()I

    move-result v2

    if-ne v1, v2, :cond_2

    iget v1, p0, Lorg/webrtc/t1;->X:I

    .line 10
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->b()I

    move-result v2

    if-ne v1, v2, :cond_2

    iget v1, p0, Lorg/webrtc/t1;->Y:I

    .line 11
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->d()I

    move-result v2

    if-eq v1, v2, :cond_4

    .line 12
    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Reporting frame resolution changed to "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v2

    invoke-interface {v2}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v2

    invoke-interface {v2}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " with rotation "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->d()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 14
    invoke-direct {p0, v1}, Lorg/webrtc/t1;->r(Ljava/lang/String;)V

    .line 15
    iget-object v1, p0, Lorg/webrtc/t1;->S:Lorg/webrtc/RendererCommon$c;

    if-eqz v1, :cond_3

    .line 16
    iget-object v1, p0, Lorg/webrtc/t1;->S:Lorg/webrtc/RendererCommon$c;

    .line 17
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v2

    invoke-interface {v2}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v2

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v3

    invoke-interface {v3}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v3

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->d()I

    move-result v4

    .line 18
    invoke-interface {v1, v2, v3, v4}, Lorg/webrtc/RendererCommon$c;->c(III)V

    .line 19
    :cond_3
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->c()I

    move-result v1

    iput v1, p0, Lorg/webrtc/t1;->W:I

    .line 20
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->b()I

    move-result v1

    iput v1, p0, Lorg/webrtc/t1;->X:I

    .line 21
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->d()I

    move-result p1

    iput p1, p0, Lorg/webrtc/t1;->Y:I

    .line 22
    :cond_4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private r(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lorg/webrtc/q0;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "SurfaceEglRenderer"

    invoke-static {v0, p1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public A(F)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/t1;->T:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x0

    cmpl-float v1, p1, v1

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 2
    :goto_0
    :try_start_0
    iput-boolean v1, p0, Lorg/webrtc/t1;->U:Z

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-super {p0, p1}, Lorg/webrtc/q0;->A(F)V

    return-void

    :catchall_0
    move-exception p1

    .line 5
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public D(Lorg/webrtc/m0$b;Lorg/webrtc/RendererCommon$c;[ILorg/webrtc/RendererCommon$b;)V
    .locals 1

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    iput-object p2, p0, Lorg/webrtc/t1;->S:Lorg/webrtc/RendererCommon$c;

    .line 3
    iget-object p2, p0, Lorg/webrtc/t1;->T:Ljava/lang/Object;

    monitor-enter p2

    const/4 v0, 0x0

    .line 4
    :try_start_0
    iput-boolean v0, p0, Lorg/webrtc/t1;->V:Z

    .line 5
    iput v0, p0, Lorg/webrtc/t1;->W:I

    .line 6
    iput v0, p0, Lorg/webrtc/t1;->X:I

    .line 7
    iput v0, p0, Lorg/webrtc/t1;->Y:I

    .line 8
    monitor-exit p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-super {p0, p1, p3, p4}, Lorg/webrtc/q0;->k(Lorg/webrtc/m0$b;[ILorg/webrtc/RendererCommon$b;)V

    return-void

    :catchall_0
    move-exception p1

    .line 10
    :try_start_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public a(Lorg/webrtc/VideoFrame;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/t1;->E(Lorg/webrtc/VideoFrame;)V

    .line 2
    invoke-super {p0, p1}, Lorg/webrtc/q0;->a(Lorg/webrtc/VideoFrame;)V

    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 1

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "surfaceChanged: format: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " size: "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "x"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/webrtc/t1;->r(Ljava/lang/String;)V

    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 0

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object p1

    invoke-virtual {p0, p1}, Lorg/webrtc/q0;->i(Landroid/view/Surface;)V

    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 1

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 3
    new-instance v0, Lorg/webrtc/a;

    invoke-direct {v0, p1}, Lorg/webrtc/a;-><init>(Ljava/util/concurrent/CountDownLatch;)V

    invoke-virtual {p0, v0}, Lorg/webrtc/q0;->x(Ljava/lang/Runnable;)V

    .line 4
    invoke-static {p1}, Lorg/webrtc/w1;->a(Ljava/util/concurrent/CountDownLatch;)V

    return-void
.end method
