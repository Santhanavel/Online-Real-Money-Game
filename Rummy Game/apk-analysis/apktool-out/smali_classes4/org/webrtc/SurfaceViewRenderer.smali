.class public Lorg/webrtc/SurfaceViewRenderer;
.super Landroid/view/SurfaceView;
.source "SurfaceViewRenderer.java"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;
.implements Lorg/webrtc/VideoSink;
.implements Lorg/webrtc/RendererCommon$c;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lorg/webrtc/RendererCommon$d;

.field private final c:Lorg/webrtc/t1;

.field private d:Lorg/webrtc/RendererCommon$c;

.field private e:I

.field private f:I

.field private g:Z

.field private h:I

.field private i:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance p1, Lorg/webrtc/RendererCommon$d;

    invoke-direct {p1}, Lorg/webrtc/RendererCommon$d;-><init>()V

    iput-object p1, p0, Lorg/webrtc/SurfaceViewRenderer;->b:Lorg/webrtc/RendererCommon$d;

    .line 3
    invoke-direct {p0}, Lorg/webrtc/SurfaceViewRenderer;->getResourceName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/webrtc/SurfaceViewRenderer;->a:Ljava/lang/String;

    .line 4
    new-instance v0, Lorg/webrtc/t1;

    invoke-direct {v0, p1}, Lorg/webrtc/t1;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    .line 5
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object p1

    invoke-interface {p1, p0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 6
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object p1

    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    invoke-interface {p1, v0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 7
    invoke-direct {p0, p1, p2}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 8
    new-instance p1, Lorg/webrtc/RendererCommon$d;

    invoke-direct {p1}, Lorg/webrtc/RendererCommon$d;-><init>()V

    iput-object p1, p0, Lorg/webrtc/SurfaceViewRenderer;->b:Lorg/webrtc/RendererCommon$d;

    .line 9
    invoke-direct {p0}, Lorg/webrtc/SurfaceViewRenderer;->getResourceName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lorg/webrtc/SurfaceViewRenderer;->a:Ljava/lang/String;

    .line 10
    new-instance p2, Lorg/webrtc/t1;

    invoke-direct {p2, p1}, Lorg/webrtc/t1;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    .line 11
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object p1

    invoke-interface {p1, p0}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    .line 12
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object p1

    iget-object p2, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    invoke-interface {p1, p2}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    return-void
.end method

.method private g(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lorg/webrtc/SurfaceViewRenderer;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "SurfaceViewRenderer"

    invoke-static {v0, p1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private getResourceName()Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getId()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceEntryName(I)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const-string v0, ""

    return-object v0
.end method

.method private h(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    .line 2
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Landroid/view/SurfaceView;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method

.method private j()V
    .locals 5

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    iget-boolean v0, p0, Lorg/webrtc/SurfaceViewRenderer;->g:Z

    if-eqz v0, :cond_2

    iget v0, p0, Lorg/webrtc/SurfaceViewRenderer;->e:I

    if-eqz v0, :cond_2

    iget v0, p0, Lorg/webrtc/SurfaceViewRenderer;->f:I

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getWidth()I

    move-result v0

    if-eqz v0, :cond_2

    .line 3
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHeight()I

    move-result v0

    if-eqz v0, :cond_2

    .line 4
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getWidth()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHeight()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v0, v1

    .line 5
    iget v1, p0, Lorg/webrtc/SurfaceViewRenderer;->e:I

    int-to-float v2, v1

    iget v3, p0, Lorg/webrtc/SurfaceViewRenderer;->f:I

    int-to-float v4, v3

    div-float/2addr v2, v4

    cmpl-float v2, v2, v0

    if-lez v2, :cond_0

    int-to-float v1, v3

    mul-float v1, v1, v0

    float-to-int v1, v1

    goto :goto_0

    :cond_0
    int-to-float v2, v1

    div-float/2addr v2, v0

    float-to-int v3, v2

    .line 6
    :goto_0
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getWidth()I

    move-result v0

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    .line 7
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHeight()I

    move-result v1

    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    move-result v1

    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "updateSurfaceSize. Layout size: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getWidth()I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "x"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHeight()I

    move-result v4

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ", frame size: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Lorg/webrtc/SurfaceViewRenderer;->e:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Lorg/webrtc/SurfaceViewRenderer;->f:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ", requested surface size: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ", old surface size: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Lorg/webrtc/SurfaceViewRenderer;->h:I

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, p0, Lorg/webrtc/SurfaceViewRenderer;->i:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lorg/webrtc/SurfaceViewRenderer;->g(Ljava/lang/String;)V

    .line 9
    iget v2, p0, Lorg/webrtc/SurfaceViewRenderer;->h:I

    if-ne v0, v2, :cond_1

    iget v2, p0, Lorg/webrtc/SurfaceViewRenderer;->i:I

    if-eq v1, v2, :cond_3

    .line 10
    :cond_1
    iput v0, p0, Lorg/webrtc/SurfaceViewRenderer;->h:I

    .line 11
    iput v1, p0, Lorg/webrtc/SurfaceViewRenderer;->i:I

    .line 12
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Landroid/view/SurfaceHolder;->setFixedSize(II)V

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    .line 13
    iput v0, p0, Lorg/webrtc/SurfaceViewRenderer;->i:I

    iput v0, p0, Lorg/webrtc/SurfaceViewRenderer;->h:I

    .line 14
    invoke-virtual {p0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/SurfaceHolder;->setSizeFromLayout()V

    :cond_3
    :goto_1
    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/VideoFrame;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    invoke-virtual {v0, p1}, Lorg/webrtc/t1;->a(Lorg/webrtc/VideoFrame;)V

    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->d:Lorg/webrtc/RendererCommon$c;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lorg/webrtc/RendererCommon$c;->b()V

    :cond_0
    return-void
.end method

.method public c(III)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->d:Lorg/webrtc/RendererCommon$c;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0, p1, p2, p3}, Lorg/webrtc/RendererCommon$c;->c(III)V

    :cond_0
    const/16 v0, 0xb4

    if-eqz p3, :cond_2

    if-ne p3, v0, :cond_1

    goto :goto_0

    :cond_1
    move v1, p2

    goto :goto_1

    :cond_2
    :goto_0
    move v1, p1

    :goto_1
    if-eqz p3, :cond_3

    if-ne p3, v0, :cond_4

    :cond_3
    move p1, p2

    .line 3
    :cond_4
    new-instance p2, Lorg/webrtc/q;

    invoke-direct {p2, p0, v1, p1}, Lorg/webrtc/q;-><init>(Lorg/webrtc/SurfaceViewRenderer;II)V

    invoke-direct {p0, p2}, Lorg/webrtc/SurfaceViewRenderer;->h(Ljava/lang/Runnable;)V

    return-void
.end method

.method public d(Lorg/webrtc/m0$b;Lorg/webrtc/RendererCommon$c;)V
    .locals 2

    .line 1
    sget-object v0, Lorg/webrtc/m0;->b:[I

    new-instance v1, Lorg/webrtc/s0;

    invoke-direct {v1}, Lorg/webrtc/s0;-><init>()V

    invoke-virtual {p0, p1, p2, v0, v1}, Lorg/webrtc/SurfaceViewRenderer;->e(Lorg/webrtc/m0$b;Lorg/webrtc/RendererCommon$c;[ILorg/webrtc/RendererCommon$b;)V

    return-void
.end method

.method public e(Lorg/webrtc/m0$b;Lorg/webrtc/RendererCommon$c;[ILorg/webrtc/RendererCommon$b;)V
    .locals 0

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    iput-object p2, p0, Lorg/webrtc/SurfaceViewRenderer;->d:Lorg/webrtc/RendererCommon$c;

    const/4 p2, 0x0

    .line 3
    iput p2, p0, Lorg/webrtc/SurfaceViewRenderer;->e:I

    .line 4
    iput p2, p0, Lorg/webrtc/SurfaceViewRenderer;->f:I

    .line 5
    iget-object p2, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    invoke-virtual {p2, p1, p0, p3, p4}, Lorg/webrtc/t1;->D(Lorg/webrtc/m0$b;Lorg/webrtc/RendererCommon$c;[ILorg/webrtc/RendererCommon$b;)V

    return-void
.end method

.method public synthetic f(II)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/webrtc/SurfaceViewRenderer;->e:I

    .line 2
    iput p2, p0, Lorg/webrtc/SurfaceViewRenderer;->f:I

    .line 3
    invoke-direct {p0}, Lorg/webrtc/SurfaceViewRenderer;->j()V

    .line 4
    invoke-virtual {p0}, Landroid/view/SurfaceView;->requestLayout()V

    return-void
.end method

.method public i()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    invoke-virtual {v0}, Lorg/webrtc/q0;->w()V

    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 0

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    iget-object p1, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    sub-int/2addr p4, p2

    int-to-float p2, p4

    sub-int/2addr p5, p3

    int-to-float p3, p5

    div-float/2addr p2, p3

    invoke-virtual {p1, p2}, Lorg/webrtc/q0;->B(F)V

    .line 3
    invoke-direct {p0}, Lorg/webrtc/SurfaceViewRenderer;->j()V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 3

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->b:Lorg/webrtc/RendererCommon$d;

    iget v1, p0, Lorg/webrtc/SurfaceViewRenderer;->e:I

    iget v2, p0, Lorg/webrtc/SurfaceViewRenderer;->f:I

    .line 3
    invoke-virtual {v0, p1, p2, v1, v2}, Lorg/webrtc/RendererCommon$d;->a(IIII)Landroid/graphics/Point;

    move-result-object p1

    .line 4
    iget p2, p1, Landroid/graphics/Point;->x:I

    iget v0, p1, Landroid/graphics/Point;->y:I

    invoke-virtual {p0, p2, v0}, Landroid/view/SurfaceView;->setMeasuredDimension(II)V

    .line 5
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "onMeasure(). New size: "

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v0, p1, Landroid/graphics/Point;->x:I

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "x"

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p1, Landroid/graphics/Point;->y:I

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Lorg/webrtc/SurfaceViewRenderer;->g(Ljava/lang/String;)V

    return-void
.end method

.method public setEnableHardwareScaler(Z)V
    .locals 0

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    iput-boolean p1, p0, Lorg/webrtc/SurfaceViewRenderer;->g:Z

    .line 3
    invoke-direct {p0}, Lorg/webrtc/SurfaceViewRenderer;->j()V

    return-void
.end method

.method public setFpsReduction(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    invoke-virtual {v0, p1}, Lorg/webrtc/t1;->A(F)V

    return-void
.end method

.method public setMirror(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->c:Lorg/webrtc/t1;

    invoke-virtual {v0, p1}, Lorg/webrtc/q0;->C(Z)V

    return-void
.end method

.method public setScalingType(Lorg/webrtc/RendererCommon$ScalingType;)V
    .locals 1

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/SurfaceViewRenderer;->b:Lorg/webrtc/RendererCommon$d;

    invoke-virtual {v0, p1}, Lorg/webrtc/RendererCommon$d;->b(Lorg/webrtc/RendererCommon$ScalingType;)V

    .line 3
    invoke-virtual {p0}, Landroid/view/SurfaceView;->requestLayout()V

    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 0

    .line 1
    invoke-static {}, Lorg/webrtc/w1;->b()V

    const/4 p1, 0x0

    .line 2
    iput p1, p0, Lorg/webrtc/SurfaceViewRenderer;->i:I

    iput p1, p0, Lorg/webrtc/SurfaceViewRenderer;->h:I

    .line 3
    invoke-direct {p0}, Lorg/webrtc/SurfaceViewRenderer;->j()V

    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 0

    return-void
.end method
