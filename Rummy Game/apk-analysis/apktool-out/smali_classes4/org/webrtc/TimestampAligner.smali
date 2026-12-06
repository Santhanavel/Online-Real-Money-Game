.class public Lorg/webrtc/TimestampAligner;
.super Ljava/lang/Object;
.source "TimestampAligner.java"


# instance fields
.field private volatile a:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Lorg/webrtc/TimestampAligner;->nativeCreateTimestampAligner()J

    move-result-wide v0

    iput-wide v0, p0, Lorg/webrtc/TimestampAligner;->a:J

    return-void
.end method

.method private a()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lorg/webrtc/TimestampAligner;->a:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "TimestampAligner has been disposed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static native nativeCreateTimestampAligner()J
.end method

.method private static native nativeReleaseTimestampAligner(J)V
.end method

.method private static native nativeRtcTimeNanos()J
.end method

.method private static native nativeTranslateTimestamp(JJ)J
.end method


# virtual methods
.method public b()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/TimestampAligner;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/TimestampAligner;->a:J

    invoke-static {v0, v1}, Lorg/webrtc/TimestampAligner;->nativeReleaseTimestampAligner(J)V

    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Lorg/webrtc/TimestampAligner;->a:J

    return-void
.end method

.method public c(J)J
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/TimestampAligner;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/TimestampAligner;->a:J

    invoke-static {v0, v1, p1, p2}, Lorg/webrtc/TimestampAligner;->nativeTranslateTimestamp(JJ)J

    move-result-wide p1

    return-wide p1
.end method
