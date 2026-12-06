.class Lorg/webrtc/u1$c;
.super Ljava/lang/Object;
.source "SurfaceTextureHelper.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/u1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/u1;


# direct methods
.method constructor <init>(Lorg/webrtc/u1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/u1$c;->a:Lorg/webrtc/u1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Setting listener to "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/webrtc/u1$c;->a:Lorg/webrtc/u1;

    invoke-static {v1}, Lorg/webrtc/u1;->c(Lorg/webrtc/u1;)Lorg/webrtc/VideoSink;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "SurfaceTextureHelper"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/u1$c;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->c(Lorg/webrtc/u1;)Lorg/webrtc/VideoSink;

    move-result-object v1

    invoke-static {v0, v1}, Lorg/webrtc/u1;->e(Lorg/webrtc/u1;Lorg/webrtc/VideoSink;)Lorg/webrtc/VideoSink;

    .line 3
    iget-object v0, p0, Lorg/webrtc/u1$c;->a:Lorg/webrtc/u1;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lorg/webrtc/u1;->d(Lorg/webrtc/u1;Lorg/webrtc/VideoSink;)Lorg/webrtc/VideoSink;

    .line 4
    iget-object v0, p0, Lorg/webrtc/u1$c;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->f(Lorg/webrtc/u1;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lorg/webrtc/u1$c;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->h(Lorg/webrtc/u1;)V

    .line 6
    iget-object v0, p0, Lorg/webrtc/u1$c;->a:Lorg/webrtc/u1;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lorg/webrtc/u1;->g(Lorg/webrtc/u1;Z)Z

    :cond_0
    return-void
.end method
