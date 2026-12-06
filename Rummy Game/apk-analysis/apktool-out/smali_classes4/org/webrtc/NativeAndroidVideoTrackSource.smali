.class Lorg/webrtc/NativeAndroidVideoTrackSource;
.super Ljava/lang/Object;
.source "NativeAndroidVideoTrackSource.java"


# instance fields
.field private final a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Lorg/webrtc/NativeAndroidVideoTrackSource;->a:J

    return-void
.end method

.method private static native nativeAdaptFrame(JIIIJ)Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;
.end method

.method private static native nativeAdaptOutputFormat(JIILjava/lang/Integer;IILjava/lang/Integer;Ljava/lang/Integer;)V
.end method

.method private static native nativeOnFrameCaptured(JIJLorg/webrtc/VideoFrame$Buffer;)V
.end method

.method private static native nativeSetIsScreencast(JZ)V
.end method

.method private static native nativeSetState(JZ)V
.end method


# virtual methods
.method public a(Lorg/webrtc/VideoFrame;)Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;
    .locals 7

    .line 1
    iget-wide v0, p0, Lorg/webrtc/NativeAndroidVideoTrackSource;->a:J

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v2

    invoke-interface {v2}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v2

    .line 2
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v3

    invoke-interface {v3}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v3

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->d()I

    move-result v4

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->e()J

    move-result-wide v5

    .line 3
    invoke-static/range {v0 .. v6}, Lorg/webrtc/NativeAndroidVideoTrackSource;->nativeAdaptFrame(JIIIJ)Lorg/webrtc/VideoProcessor$FrameAdaptationParameters;

    move-result-object p1

    return-object p1
.end method

.method public b(Lorg/webrtc/VideoFrame;)V
    .locals 6

    .line 1
    iget-wide v0, p0, Lorg/webrtc/NativeAndroidVideoTrackSource;->a:J

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->d()I

    move-result v2

    .line 2
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->e()J

    move-result-wide v3

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v5

    .line 3
    invoke-static/range {v0 .. v5}, Lorg/webrtc/NativeAndroidVideoTrackSource;->nativeOnFrameCaptured(JIJLorg/webrtc/VideoFrame$Buffer;)V

    return-void
.end method

.method public c(Z)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/webrtc/NativeAndroidVideoTrackSource;->a:J

    invoke-static {v0, v1, p1}, Lorg/webrtc/NativeAndroidVideoTrackSource;->nativeSetState(JZ)V

    return-void
.end method
