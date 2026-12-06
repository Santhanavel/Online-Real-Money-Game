.class Lorg/webrtc/p1$a;
.super Ljava/lang/Object;
.source "ScreenCapturerAndroid.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/p1;->d()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/p1;


# direct methods
.method constructor <init>(Lorg/webrtc/p1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->g(Lorg/webrtc/p1;)Lorg/webrtc/u1;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/u1;->w()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->h(Lorg/webrtc/p1;)Lorg/webrtc/h0;

    move-result-object v0

    invoke-interface {v0}, Lorg/webrtc/h0;->c()V

    .line 3
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->i(Lorg/webrtc/p1;)Landroid/hardware/display/VirtualDisplay;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->i(Lorg/webrtc/p1;)Landroid/hardware/display/VirtualDisplay;

    move-result-object v0

    invoke-virtual {v0}, Landroid/hardware/display/VirtualDisplay;->release()V

    .line 5
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0, v1}, Lorg/webrtc/p1;->j(Lorg/webrtc/p1;Landroid/hardware/display/VirtualDisplay;)Landroid/hardware/display/VirtualDisplay;

    .line 6
    :cond_0
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->k(Lorg/webrtc/p1;)Landroid/media/projection/MediaProjection;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->k(Lorg/webrtc/p1;)Landroid/media/projection/MediaProjection;

    move-result-object v0

    iget-object v2, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v2}, Lorg/webrtc/p1;->m(Lorg/webrtc/p1;)Landroid/media/projection/MediaProjection$Callback;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/media/projection/MediaProjection;->unregisterCallback(Landroid/media/projection/MediaProjection$Callback;)V

    .line 8
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0}, Lorg/webrtc/p1;->k(Lorg/webrtc/p1;)Landroid/media/projection/MediaProjection;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/projection/MediaProjection;->stop()V

    .line 9
    iget-object v0, p0, Lorg/webrtc/p1$a;->a:Lorg/webrtc/p1;

    invoke-static {v0, v1}, Lorg/webrtc/p1;->l(Lorg/webrtc/p1;Landroid/media/projection/MediaProjection;)Landroid/media/projection/MediaProjection;

    :cond_1
    return-void
.end method
