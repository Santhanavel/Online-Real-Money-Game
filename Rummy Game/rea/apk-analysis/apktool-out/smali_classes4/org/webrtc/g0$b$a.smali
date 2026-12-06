.class Lorg/webrtc/g0$b$a;
.super Ljava/lang/Object;
.source "CameraVideoCapturer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/g0$b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/g0$b;


# direct methods
.method constructor <init>(Lorg/webrtc/g0$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->a(Lorg/webrtc/g0$b;)I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x447a0000    # 1000.0f

    mul-float v0, v0, v1

    const/high16 v1, 0x44fa0000    # 2000.0f

    div-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Camera fps: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "CameraStatistics"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->a(Lorg/webrtc/g0$b;)I

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    .line 4
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->e(Lorg/webrtc/g0$b;)I

    .line 5
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->c(Lorg/webrtc/g0$b;)I

    move-result v0

    mul-int/lit16 v0, v0, 0x7d0

    const/16 v3, 0xfa0

    if-lt v0, v3, :cond_2

    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    .line 6
    invoke-static {v0}, Lorg/webrtc/g0$b;->f(Lorg/webrtc/g0$b;)Lorg/webrtc/g0$a;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v0, "Camera freezed."

    .line 7
    invoke-static {v1, v0}, Lorg/webrtc/Logging;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->g(Lorg/webrtc/g0$b;)Lorg/webrtc/u1;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/u1;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->f(Lorg/webrtc/g0$b;)Lorg/webrtc/g0$a;

    move-result-object v0

    const-string v1, "Camera failure. Client must return video buffers."

    invoke-interface {v0, v1}, Lorg/webrtc/g0$a;->d(Ljava/lang/String;)V

    goto :goto_0

    .line 10
    :cond_0
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->f(Lorg/webrtc/g0$b;)Lorg/webrtc/g0$a;

    move-result-object v0

    const-string v1, "Camera failure."

    invoke-interface {v0, v1}, Lorg/webrtc/g0$a;->d(Ljava/lang/String;)V

    :goto_0
    return-void

    .line 11
    :cond_1
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0, v2}, Lorg/webrtc/g0$b;->d(Lorg/webrtc/g0$b;I)I

    .line 12
    :cond_2
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0, v2}, Lorg/webrtc/g0$b;->b(Lorg/webrtc/g0$b;I)I

    .line 13
    iget-object v0, p0, Lorg/webrtc/g0$b$a;->a:Lorg/webrtc/g0$b;

    invoke-static {v0}, Lorg/webrtc/g0$b;->g(Lorg/webrtc/g0$b;)Lorg/webrtc/u1;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object v0

    const-wide/16 v1, 0x7d0

    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
