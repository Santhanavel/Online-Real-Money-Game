.class public final Lorg/webrtc/voiceengine/a;
.super Ljava/lang/Object;
.source "WebRtcAudioUtils.java"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public static declared-synchronized a(Z)V
    .locals 0

    const-class p0, Lorg/webrtc/voiceengine/a;

    monitor-enter p0

    .line 1
    monitor-exit p0

    return-void
.end method

.method public static declared-synchronized b(Z)V
    .locals 2

    const-class p0, Lorg/webrtc/voiceengine/a;

    monitor-enter p0

    :try_start_0
    const-string v0, "WebRtcAudioUtils"

    const-string v1, "setWebRtcBasedAutomaticGainControl() is deprecated"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public static declared-synchronized c(Z)V
    .locals 0

    const-class p0, Lorg/webrtc/voiceengine/a;

    monitor-enter p0

    .line 1
    monitor-exit p0

    return-void
.end method
