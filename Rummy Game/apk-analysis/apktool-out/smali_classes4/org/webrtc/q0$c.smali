.class Lorg/webrtc/q0$c;
.super Ljava/lang/Object;
.source "EglRenderer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/q0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field private a:Ljava/lang/Object;

.field final synthetic b:Lorg/webrtc/q0;


# direct methods
.method private constructor <init>(Lorg/webrtc/q0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/q0$c;->b:Lorg/webrtc/q0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lorg/webrtc/q0;Lorg/webrtc/q0$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lorg/webrtc/q0$c;-><init>(Lorg/webrtc/q0;)V

    return-void
.end method


# virtual methods
.method public declared-synchronized a(Ljava/lang/Object;)V
    .locals 0

    monitor-enter p0

    .line 1
    :try_start_0
    iput-object p1, p0, Lorg/webrtc/q0$c;->a:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized run()V
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lorg/webrtc/q0$c;->a:Ljava/lang/Object;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lorg/webrtc/q0$c;->b:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->b(Lorg/webrtc/q0;)Lorg/webrtc/m0;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lorg/webrtc/q0$c;->b:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->b(Lorg/webrtc/q0;)Lorg/webrtc/m0;

    move-result-object v0

    invoke-interface {v0}, Lorg/webrtc/m0;->k()Z

    move-result v0

    if-nez v0, :cond_2

    .line 2
    iget-object v0, p0, Lorg/webrtc/q0$c;->a:Ljava/lang/Object;

    instance-of v0, v0, Landroid/view/Surface;

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lorg/webrtc/q0$c;->b:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->b(Lorg/webrtc/q0;)Lorg/webrtc/m0;

    move-result-object v0

    iget-object v1, p0, Lorg/webrtc/q0$c;->a:Ljava/lang/Object;

    check-cast v1, Landroid/view/Surface;

    invoke-interface {v0, v1}, Lorg/webrtc/m0;->b(Landroid/view/Surface;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lorg/webrtc/q0$c;->a:Ljava/lang/Object;

    instance-of v0, v0, Landroid/graphics/SurfaceTexture;

    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lorg/webrtc/q0$c;->b:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->b(Lorg/webrtc/q0;)Lorg/webrtc/m0;

    move-result-object v0

    iget-object v1, p0, Lorg/webrtc/q0$c;->a:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/SurfaceTexture;

    invoke-interface {v0, v1}, Lorg/webrtc/m0;->e(Landroid/graphics/SurfaceTexture;)V

    .line 6
    :goto_0
    iget-object v0, p0, Lorg/webrtc/q0$c;->b:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->b(Lorg/webrtc/q0;)Lorg/webrtc/m0;

    move-result-object v0

    invoke-interface {v0}, Lorg/webrtc/m0;->f()V

    const/16 v0, 0xcf5

    const/4 v1, 0x1

    .line 7
    invoke-static {v0, v1}, Landroid/opengl/GLES20;->glPixelStorei(II)V

    goto :goto_1

    .line 8
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Invalid surface: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lorg/webrtc/q0$c;->a:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    :cond_2
    :goto_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
