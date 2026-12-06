.class public Lorg/webrtc/MediaSource;
.super Ljava/lang/Object;
.source "MediaSource.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/MediaSource$State;
    }
.end annotation


# instance fields
.field private a:J


# direct methods
.method public constructor <init>(J)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lorg/webrtc/o1;

    new-instance v1, Lorg/webrtc/l;

    invoke-direct {v1, p1, p2}, Lorg/webrtc/l;-><init>(J)V

    invoke-direct {v0, v1}, Lorg/webrtc/o1;-><init>(Ljava/lang/Runnable;)V

    .line 3
    iput-wide p1, p0, Lorg/webrtc/MediaSource;->a:J

    return-void
.end method

.method private a()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lorg/webrtc/MediaSource;->a:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "MediaSource has been disposed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method static synthetic c(J)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lorg/webrtc/JniCommon;->nativeReleaseRef(J)V

    return-void
.end method

.method private static native nativeGetState(J)Lorg/webrtc/MediaSource$State;
.end method


# virtual methods
.method protected b()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/MediaSource;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/MediaSource;->a:J

    return-wide v0
.end method
