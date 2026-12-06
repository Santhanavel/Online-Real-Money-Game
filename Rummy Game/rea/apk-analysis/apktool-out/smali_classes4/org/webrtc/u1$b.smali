.class Lorg/webrtc/u1$b;
.super Ljava/lang/Object;
.source "SurfaceTextureHelper.java"

# interfaces
.implements Lorg/webrtc/v1$b;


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
    iput-object p1, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/v1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->b(Lorg/webrtc/u1;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->a(Lorg/webrtc/u1;)Lorg/webrtc/u1$d;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->a(Lorg/webrtc/u1;)Lorg/webrtc/u1$d;

    move-result-object v0

    invoke-interface {v0, p1}, Lorg/webrtc/u1$d;->c(Lorg/webrtc/VideoFrame$TextureBuffer;)V

    :cond_0
    return-void
.end method

.method public b(Lorg/webrtc/v1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->a(Lorg/webrtc/u1;)Lorg/webrtc/u1$d;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->a(Lorg/webrtc/u1;)Lorg/webrtc/u1$d;

    move-result-object v0

    invoke-interface {v0, p1}, Lorg/webrtc/u1$d;->a(Lorg/webrtc/VideoFrame$TextureBuffer;)V

    :cond_0
    return-void
.end method

.method public c(Lorg/webrtc/v1;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->a(Lorg/webrtc/u1;)Lorg/webrtc/u1$d;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lorg/webrtc/u1$b;->a:Lorg/webrtc/u1;

    invoke-static {v0}, Lorg/webrtc/u1;->a(Lorg/webrtc/u1;)Lorg/webrtc/u1$d;

    move-result-object v0

    invoke-interface {v0, p1}, Lorg/webrtc/u1$d;->b(Lorg/webrtc/VideoFrame$TextureBuffer;)V

    :cond_0
    return-void
.end method
