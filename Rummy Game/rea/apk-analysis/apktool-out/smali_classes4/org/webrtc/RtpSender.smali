.class public Lorg/webrtc/RtpSender;
.super Ljava/lang/Object;
.source "RtpSender.java"


# instance fields
.field private a:J

.field private b:Lorg/webrtc/MediaStreamTrack;

.field private c:Z

.field private final d:Lorg/webrtc/DtmfSender;


# direct methods
.method private a()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lorg/webrtc/RtpSender;->a:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "RtpSender has been disposed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static native nativeGetDtmfSender(J)J
.end method

.method private static native nativeGetId(J)Ljava/lang/String;
.end method

.method private static native nativeGetParameters(J)Lorg/webrtc/RtpParameters;
.end method

.method private static native nativeGetStreams(J)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method private static native nativeGetTrack(J)J
.end method

.method private static native nativeSetFrameEncryptor(JJ)V
.end method

.method private static native nativeSetParameters(JLorg/webrtc/RtpParameters;)Z
.end method

.method private static native nativeSetStreams(JLjava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method private static native nativeSetTrack(JJ)Z
.end method


# virtual methods
.method public b()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/RtpSender;->a()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/RtpSender;->d:Lorg/webrtc/DtmfSender;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Lorg/webrtc/DtmfSender;->a()V

    .line 4
    :cond_0
    iget-object v0, p0, Lorg/webrtc/RtpSender;->b:Lorg/webrtc/MediaStreamTrack;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lorg/webrtc/RtpSender;->c:Z

    if-eqz v1, :cond_1

    .line 5
    invoke-virtual {v0}, Lorg/webrtc/MediaStreamTrack;->b()V

    .line 6
    :cond_1
    iget-wide v0, p0, Lorg/webrtc/RtpSender;->a:J

    invoke-static {v0, v1}, Lorg/webrtc/JniCommon;->nativeReleaseRef(J)V

    const-wide/16 v0, 0x0

    .line 7
    iput-wide v0, p0, Lorg/webrtc/RtpSender;->a:J

    return-void
.end method

.method c()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/RtpSender;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/RtpSender;->a:J

    return-wide v0
.end method

.method public d()Lorg/webrtc/RtpParameters;
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/RtpSender;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/RtpSender;->a:J

    invoke-static {v0, v1}, Lorg/webrtc/RtpSender;->nativeGetParameters(J)Lorg/webrtc/RtpParameters;

    move-result-object v0

    return-object v0
.end method

.method public e(Lorg/webrtc/RtpParameters;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/RtpSender;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/RtpSender;->a:J

    invoke-static {v0, v1, p1}, Lorg/webrtc/RtpSender;->nativeSetParameters(JLorg/webrtc/RtpParameters;)Z

    move-result p1

    return p1
.end method

.method public f()Lorg/webrtc/MediaStreamTrack;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/RtpSender;->b:Lorg/webrtc/MediaStreamTrack;

    return-object v0
.end method
