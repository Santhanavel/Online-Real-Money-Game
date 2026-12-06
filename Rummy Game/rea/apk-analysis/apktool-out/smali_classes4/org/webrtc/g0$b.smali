.class public Lorg/webrtc/g0$b;
.super Ljava/lang/Object;
.source "CameraVideoCapturer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private final a:Lorg/webrtc/u1;

.field private final b:Lorg/webrtc/g0$a;

.field private c:I

.field private d:I

.field private final e:Ljava/lang/Runnable;


# direct methods
.method public constructor <init>(Lorg/webrtc/u1;Lorg/webrtc/g0$a;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lorg/webrtc/g0$b$a;

    invoke-direct {v0, p0}, Lorg/webrtc/g0$b$a;-><init>(Lorg/webrtc/g0$b;)V

    iput-object v0, p0, Lorg/webrtc/g0$b;->e:Ljava/lang/Runnable;

    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lorg/webrtc/g0$b;->a:Lorg/webrtc/u1;

    .line 4
    iput-object p2, p0, Lorg/webrtc/g0$b;->b:Lorg/webrtc/g0$a;

    const/4 p2, 0x0

    .line 5
    iput p2, p0, Lorg/webrtc/g0$b;->c:I

    .line 6
    iput p2, p0, Lorg/webrtc/g0$b;->d:I

    .line 7
    invoke-virtual {p1}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object p1

    iget-object p2, p0, Lorg/webrtc/g0$b;->e:Ljava/lang/Runnable;

    const-wide/16 v0, 0x7d0

    invoke-virtual {p1, p2, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "SurfaceTextureHelper is null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static synthetic a(Lorg/webrtc/g0$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/g0$b;->c:I

    return p0
.end method

.method static synthetic b(Lorg/webrtc/g0$b;I)I
    .locals 0

    .line 1
    iput p1, p0, Lorg/webrtc/g0$b;->c:I

    return p1
.end method

.method static synthetic c(Lorg/webrtc/g0$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/g0$b;->d:I

    return p0
.end method

.method static synthetic d(Lorg/webrtc/g0$b;I)I
    .locals 0

    .line 1
    iput p1, p0, Lorg/webrtc/g0$b;->d:I

    return p1
.end method

.method static synthetic e(Lorg/webrtc/g0$b;)I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/g0$b;->d:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lorg/webrtc/g0$b;->d:I

    return v0
.end method

.method static synthetic f(Lorg/webrtc/g0$b;)Lorg/webrtc/g0$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/g0$b;->b:Lorg/webrtc/g0$a;

    return-object p0
.end method

.method static synthetic g(Lorg/webrtc/g0$b;)Lorg/webrtc/u1;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/g0$b;->a:Lorg/webrtc/u1;

    return-object p0
.end method

.method private i()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iget-object v1, p0, Lorg/webrtc/g0$b;->a:Lorg/webrtc/u1;

    invoke-virtual {v1}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Wrong thread"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method


# virtual methods
.method public h()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lorg/webrtc/g0$b;->i()V

    .line 2
    iget v0, p0, Lorg/webrtc/g0$b;->c:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lorg/webrtc/g0$b;->c:I

    return-void
.end method

.method public j()V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/g0$b;->a:Lorg/webrtc/u1;

    invoke-virtual {v0}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lorg/webrtc/g0$b;->e:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    return-void
.end method
