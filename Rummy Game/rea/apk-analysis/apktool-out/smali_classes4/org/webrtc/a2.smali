.class public final synthetic Lorg/webrtc/a2;
.super Ljava/lang/Object;
.source "VideoProcessor.java"


# direct methods
.method public static a(Lorg/webrtc/VideoFrame;Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;)Lorg/webrtc/VideoFrame;
    .locals 7

    .line 1
    iget-boolean v0, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->h:Z

    if-eqz v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 2
    :cond_0
    invoke-virtual {p0}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v0

    iget v1, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->a:I

    iget v2, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->b:I

    iget v3, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->c:I

    iget v4, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->d:I

    iget v5, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->e:I

    iget v6, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->f:I

    invoke-interface/range {v0 .. v6}, Lorg/webrtc/VideoFrame$Buffer;->i(IIIIII)Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v0

    .line 3
    new-instance v1, Lorg/webrtc/VideoFrame;

    invoke-virtual {p0}, Lorg/webrtc/VideoFrame;->d()I

    move-result p0

    iget-wide v2, p1, Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;->g:J

    invoke-direct {v1, v0, p0, v2, v3}, Lorg/webrtc/VideoFrame;-><init>(Lorg/webrtc/VideoFrame$Buffer;IJ)V

    return-object v1
.end method
