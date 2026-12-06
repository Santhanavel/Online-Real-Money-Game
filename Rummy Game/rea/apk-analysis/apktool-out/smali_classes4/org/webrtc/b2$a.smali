.class Lorg/webrtc/b2$a;
.super Ljava/lang/Object;
.source "VideoSource.java"

# interfaces
.implements Lorg/webrtc/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/b2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/b2;


# direct methods
.method constructor <init>(Lorg/webrtc/b2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/VideoFrame;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    .line 2
    invoke-static {v0}, Lorg/webrtc/b2;->d(Lorg/webrtc/b2;)Lorg/webrtc/NativeAndroidVideoTrackSource;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/webrtc/NativeAndroidVideoTrackSource;->a(Lorg/webrtc/VideoFrame;)Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v1}, Lorg/webrtc/b2;->e(Lorg/webrtc/b2;)Ljava/lang/Object;

    move-result-object v1

    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v2, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v2}, Lorg/webrtc/b2;->g(Lorg/webrtc/b2;)Lorg/webrtc/VideoProcessor;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 5
    iget-object v2, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v2}, Lorg/webrtc/b2;->g(Lorg/webrtc/b2;)Lorg/webrtc/VideoProcessor;

    move-result-object v2

    invoke-interface {v2, p1, v0}, Lorg/webrtc/VideoProcessor;->b(Lorg/webrtc/VideoFrame;Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;)V

    .line 6
    monitor-exit v1

    return-void

    .line 7
    :cond_0
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-static {p1, v0}, Lorg/webrtc/a2;->a(Lorg/webrtc/VideoFrame;Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;)Lorg/webrtc/VideoFrame;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 9
    iget-object v0, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v0}, Lorg/webrtc/b2;->d(Lorg/webrtc/b2;)Lorg/webrtc/NativeAndroidVideoTrackSource;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/webrtc/NativeAndroidVideoTrackSource;->b(Lorg/webrtc/VideoFrame;)V

    .line 10
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->f()V

    :cond_1
    return-void

    :catchall_0
    move-exception p1

    .line 11
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public c()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v0}, Lorg/webrtc/b2;->d(Lorg/webrtc/b2;)Lorg/webrtc/NativeAndroidVideoTrackSource;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lorg/webrtc/NativeAndroidVideoTrackSource;->c(Z)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v0}, Lorg/webrtc/b2;->e(Lorg/webrtc/b2;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v2, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v2, v1}, Lorg/webrtc/b2;->f(Lorg/webrtc/b2;Z)Z

    .line 4
    iget-object v1, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v1}, Lorg/webrtc/b2;->g(Lorg/webrtc/b2;)Lorg/webrtc/VideoProcessor;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 5
    iget-object v1, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v1}, Lorg/webrtc/b2;->g(Lorg/webrtc/b2;)Lorg/webrtc/VideoProcessor;

    move-result-object v1

    invoke-interface {v1}, Lorg/webrtc/h0;->c()V

    .line 6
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

.method public d(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v0}, Lorg/webrtc/b2;->d(Lorg/webrtc/b2;)Lorg/webrtc/NativeAndroidVideoTrackSource;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/webrtc/NativeAndroidVideoTrackSource;->c(Z)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v0}, Lorg/webrtc/b2;->e(Lorg/webrtc/b2;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v1, p1}, Lorg/webrtc/b2;->f(Lorg/webrtc/b2;Z)Z

    .line 4
    iget-object v1, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v1}, Lorg/webrtc/b2;->g(Lorg/webrtc/b2;)Lorg/webrtc/VideoProcessor;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 5
    iget-object v1, p0, Lorg/webrtc/b2$a;->a:Lorg/webrtc/b2;

    invoke-static {v1}, Lorg/webrtc/b2;->g(Lorg/webrtc/b2;)Lorg/webrtc/VideoProcessor;

    move-result-object v1

    invoke-interface {v1, p1}, Lorg/webrtc/h0;->d(Z)V

    .line 6
    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
