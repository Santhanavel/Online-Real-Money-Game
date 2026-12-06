.class public Lorg/webrtc/PeerConnectionFactory;
.super Ljava/lang/Object;
.source "PeerConnectionFactory.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/PeerConnectionFactory$b;,
        Lorg/webrtc/PeerConnectionFactory$Options;,
        Lorg/webrtc/PeerConnectionFactory$c;
    }
.end annotation


# static fields
.field private static volatile b:Z


# instance fields
.field private a:J


# direct methods
.method static synthetic a()V
    .locals 0

    .line 1
    invoke-static {}, Lorg/webrtc/PeerConnectionFactory;->d()V

    return-void
.end method

.method static synthetic b(Landroid/content/Context;Lorg/webrtc/PeerConnectionFactory$Options;JJJLorg/webrtc/VideoEncoderFactory;Lorg/webrtc/VideoDecoderFactory;JJJJJ)Lorg/webrtc/PeerConnectionFactory;
    .locals 1

    .line 1
    invoke-static/range {p0 .. p19}, Lorg/webrtc/PeerConnectionFactory;->nativeCreatePeerConnectionFactory(Landroid/content/Context;Lorg/webrtc/PeerConnectionFactory$Options;JJJLorg/webrtc/VideoEncoderFactory;Lorg/webrtc/VideoDecoderFactory;JJJJJ)Lorg/webrtc/PeerConnectionFactory;

    move-result-object v0

    return-object v0
.end method

.method public static c()Lorg/webrtc/PeerConnectionFactory$b;
    .locals 2

    .line 1
    new-instance v0, Lorg/webrtc/PeerConnectionFactory$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lorg/webrtc/PeerConnectionFactory$b;-><init>(Lorg/webrtc/PeerConnectionFactory$a;)V

    return-object v0
.end method

.method private static d()V
    .locals 2

    .line 1
    invoke-static {}, Lorg/webrtc/b1;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lorg/webrtc/i0;->a()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "PeerConnectionFactory.initialize was not called before creating a PeerConnectionFactory."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private e()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lorg/webrtc/PeerConnectionFactory;->a:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "PeerConnectionFactory has been disposed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static native nativeCreateAudioSource(JLorg/webrtc/MediaConstraints;)J
.end method

.method private static native nativeCreateAudioTrack(JLjava/lang/String;J)J
.end method

.method private static native nativeCreateLocalMediaStream(JLjava/lang/String;)J
.end method

.method private static native nativeCreatePeerConnection(JLorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/MediaConstraints;JLorg/webrtc/SSLCertificateVerifier;)J
.end method

.method private static native nativeCreatePeerConnectionFactory(Landroid/content/Context;Lorg/webrtc/PeerConnectionFactory$Options;JJJLorg/webrtc/VideoEncoderFactory;Lorg/webrtc/VideoDecoderFactory;JJJJJ)Lorg/webrtc/PeerConnectionFactory;
.end method

.method private static native nativeCreateVideoSource(JZZ)J
.end method

.method private static native nativeCreateVideoTrack(JLjava/lang/String;J)J
.end method

.method private static native nativeDeleteLoggable()V
.end method

.method private static native nativeFindFieldTrialsFullName(Ljava/lang/String;)Ljava/lang/String;
.end method

.method private static native nativeFreeFactory(J)V
.end method

.method private static native nativeGetNativePeerConnectionFactory(J)J
.end method

.method private static native nativeInitializeAndroidGlobals()V
.end method

.method private static native nativeInitializeFieldTrials(Ljava/lang/String;)V
.end method

.method private static native nativeInitializeInternalTracer()V
.end method

.method private static native nativeInjectLoggable(Lorg/webrtc/JNILogging;I)V
.end method

.method private static native nativePrintStackTrace(I)V
.end method

.method private static native nativePrintStackTracesOfRegisteredThreads()V
.end method

.method private static native nativeShutdownInternalTracer()V
.end method

.method private static native nativeStartAecDump(JII)Z
.end method

.method private static native nativeStartInternalTracingCapture(Ljava/lang/String;)Z
.end method

.method private static native nativeStopAecDump(J)V
.end method

.method private static native nativeStopInternalTracingCapture()V
.end method

.method public static o(Lorg/webrtc/PeerConnectionFactory$c;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/PeerConnectionFactory$c;->a:Landroid/content/Context;

    invoke-static {v0}, Lorg/webrtc/i0;->b(Landroid/content/Context;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/PeerConnectionFactory$c;->d:Lorg/webrtc/c1;

    iget-object v1, p0, Lorg/webrtc/PeerConnectionFactory$c;->e:Ljava/lang/String;

    invoke-static {v0, v1}, Lorg/webrtc/b1;->b(Lorg/webrtc/c1;Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lorg/webrtc/PeerConnectionFactory;->nativeInitializeAndroidGlobals()V

    .line 4
    iget-object v0, p0, Lorg/webrtc/PeerConnectionFactory$c;->b:Ljava/lang/String;

    invoke-static {v0}, Lorg/webrtc/PeerConnectionFactory;->nativeInitializeFieldTrials(Ljava/lang/String;)V

    .line 5
    iget-boolean v0, p0, Lorg/webrtc/PeerConnectionFactory$c;->c:Z

    if-eqz v0, :cond_0

    sget-boolean v0, Lorg/webrtc/PeerConnectionFactory;->b:Z

    if-nez v0, :cond_0

    .line 6
    invoke-static {}, Lorg/webrtc/PeerConnectionFactory;->p()V

    .line 7
    :cond_0
    iget-object v0, p0, Lorg/webrtc/PeerConnectionFactory$c;->f:Lorg/webrtc/y0;

    if-eqz v0, :cond_1

    .line 8
    iget-object v1, p0, Lorg/webrtc/PeerConnectionFactory$c;->g:Lorg/webrtc/Logging$Severity;

    invoke-static {v0, v1}, Lorg/webrtc/Logging;->g(Lorg/webrtc/y0;Lorg/webrtc/Logging$Severity;)V

    .line 9
    new-instance v0, Lorg/webrtc/JNILogging;

    iget-object v1, p0, Lorg/webrtc/PeerConnectionFactory$c;->f:Lorg/webrtc/y0;

    invoke-direct {v0, v1}, Lorg/webrtc/JNILogging;-><init>(Lorg/webrtc/y0;)V

    iget-object p0, p0, Lorg/webrtc/PeerConnectionFactory$c;->g:Lorg/webrtc/Logging$Severity;

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    invoke-static {v0, p0}, Lorg/webrtc/PeerConnectionFactory;->nativeInjectLoggable(Lorg/webrtc/JNILogging;I)V

    goto :goto_0

    :cond_1
    const-string p0, "PeerConnectionFactory"

    const-string v0, "PeerConnectionFactory was initialized without an injected Loggable. Any existing Loggable will be deleted."

    .line 10
    invoke-static {p0, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-static {}, Lorg/webrtc/Logging;->c()V

    .line 12
    invoke-static {}, Lorg/webrtc/PeerConnectionFactory;->nativeDeleteLoggable()V

    :goto_0
    return-void
.end method

.method private static p()V
    .locals 1

    const/4 v0, 0x1

    .line 1
    sput-boolean v0, Lorg/webrtc/PeerConnectionFactory;->b:Z

    .line 2
    invoke-static {}, Lorg/webrtc/PeerConnectionFactory;->nativeInitializeInternalTracer()V

    return-void
.end method


# virtual methods
.method public f(Lorg/webrtc/MediaConstraints;)Lorg/webrtc/y;
    .locals 3

    .line 1
    invoke-direct {p0}, Lorg/webrtc/PeerConnectionFactory;->e()V

    .line 2
    new-instance v0, Lorg/webrtc/y;

    iget-wide v1, p0, Lorg/webrtc/PeerConnectionFactory;->a:J

    invoke-static {v1, v2, p1}, Lorg/webrtc/PeerConnectionFactory;->nativeCreateAudioSource(JLorg/webrtc/MediaConstraints;)J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lorg/webrtc/y;-><init>(J)V

    return-object v0
.end method

.method public g(Ljava/lang/String;Lorg/webrtc/y;)Lorg/webrtc/AudioTrack;
    .locals 5

    .line 1
    invoke-direct {p0}, Lorg/webrtc/PeerConnectionFactory;->e()V

    .line 2
    new-instance v0, Lorg/webrtc/AudioTrack;

    iget-wide v1, p0, Lorg/webrtc/PeerConnectionFactory;->a:J

    invoke-virtual {p2}, Lorg/webrtc/y;->d()J

    move-result-wide v3

    invoke-static {v1, v2, p1, v3, v4}, Lorg/webrtc/PeerConnectionFactory;->nativeCreateAudioTrack(JLjava/lang/String;J)J

    move-result-wide p1

    invoke-direct {v0, p1, p2}, Lorg/webrtc/AudioTrack;-><init>(J)V

    return-object v0
.end method

.method public h(Ljava/lang/String;)Lorg/webrtc/MediaStream;
    .locals 3

    .line 1
    invoke-direct {p0}, Lorg/webrtc/PeerConnectionFactory;->e()V

    .line 2
    new-instance v0, Lorg/webrtc/MediaStream;

    iget-wide v1, p0, Lorg/webrtc/PeerConnectionFactory;->a:J

    invoke-static {v1, v2, p1}, Lorg/webrtc/PeerConnectionFactory;->nativeCreateLocalMediaStream(JLjava/lang/String;)J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lorg/webrtc/MediaStream;-><init>(J)V

    return-object v0
.end method

.method public i(Lorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/MediaConstraints;Lorg/webrtc/PeerConnection$Observer;)Lorg/webrtc/PeerConnection;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lorg/webrtc/PeerConnectionFactory;->k(Lorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/MediaConstraints;Lorg/webrtc/PeerConnection$Observer;Lorg/webrtc/SSLCertificateVerifier;)Lorg/webrtc/PeerConnection;

    move-result-object p1

    return-object p1
.end method

.method public j(Lorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/PeerConnection$Observer;)Lorg/webrtc/PeerConnection;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0, p2}, Lorg/webrtc/PeerConnectionFactory;->i(Lorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/MediaConstraints;Lorg/webrtc/PeerConnection$Observer;)Lorg/webrtc/PeerConnection;

    move-result-object p1

    return-object p1
.end method

.method k(Lorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/MediaConstraints;Lorg/webrtc/PeerConnection$Observer;Lorg/webrtc/SSLCertificateVerifier;)Lorg/webrtc/PeerConnection;
    .locals 9

    .line 1
    invoke-direct {p0}, Lorg/webrtc/PeerConnectionFactory;->e()V

    .line 2
    invoke-static {p3}, Lorg/webrtc/PeerConnection;->f(Lorg/webrtc/PeerConnection$Observer;)J

    move-result-wide v4

    const/4 p3, 0x0

    const-wide/16 v7, 0x0

    cmp-long v0, v4, v7

    if-nez v0, :cond_0

    return-object p3

    .line 3
    :cond_0
    iget-wide v0, p0, Lorg/webrtc/PeerConnectionFactory;->a:J

    move-object v2, p1

    move-object v3, p2

    move-object v6, p4

    invoke-static/range {v0 .. v6}, Lorg/webrtc/PeerConnectionFactory;->nativeCreatePeerConnection(JLorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/MediaConstraints;JLorg/webrtc/SSLCertificateVerifier;)J

    move-result-wide p1

    cmp-long p4, p1, v7

    if-nez p4, :cond_1

    return-object p3

    .line 4
    :cond_1
    new-instance p3, Lorg/webrtc/PeerConnection;

    invoke-direct {p3, p1, p2}, Lorg/webrtc/PeerConnection;-><init>(J)V

    return-object p3
.end method

.method public l(Z)Lorg/webrtc/b2;
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, p1, v0}, Lorg/webrtc/PeerConnectionFactory;->m(ZZ)Lorg/webrtc/b2;

    move-result-object p1

    return-object p1
.end method

.method public m(ZZ)Lorg/webrtc/b2;
    .locals 3

    .line 1
    invoke-direct {p0}, Lorg/webrtc/PeerConnectionFactory;->e()V

    .line 2
    new-instance v0, Lorg/webrtc/b2;

    iget-wide v1, p0, Lorg/webrtc/PeerConnectionFactory;->a:J

    invoke-static {v1, v2, p1, p2}, Lorg/webrtc/PeerConnectionFactory;->nativeCreateVideoSource(JZZ)J

    move-result-wide p1

    invoke-direct {v0, p1, p2}, Lorg/webrtc/b2;-><init>(J)V

    return-object v0
.end method

.method public n(Ljava/lang/String;Lorg/webrtc/b2;)Lorg/webrtc/VideoTrack;
    .locals 5

    .line 1
    invoke-direct {p0}, Lorg/webrtc/PeerConnectionFactory;->e()V

    .line 2
    new-instance v0, Lorg/webrtc/VideoTrack;

    iget-wide v1, p0, Lorg/webrtc/PeerConnectionFactory;->a:J

    .line 3
    invoke-virtual {p2}, Lorg/webrtc/b2;->i()J

    move-result-wide v3

    invoke-static {v1, v2, p1, v3, v4}, Lorg/webrtc/PeerConnectionFactory;->nativeCreateVideoTrack(JLjava/lang/String;J)J

    move-result-wide p1

    invoke-direct {v0, p1, p2}, Lorg/webrtc/VideoTrack;-><init>(J)V

    return-object v0
.end method
