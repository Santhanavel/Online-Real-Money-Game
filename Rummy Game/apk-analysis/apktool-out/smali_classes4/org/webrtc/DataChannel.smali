.class public Lorg/webrtc/DataChannel;
.super Ljava/lang/Object;
.source "DataChannel.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/DataChannel$State;,
        Lorg/webrtc/DataChannel$Observer;,
        Lorg/webrtc/DataChannel$Init;
    }
.end annotation


# instance fields
.field private a:J

.field private b:J


# direct methods
.method private a()V
    .locals 5

    .line 1
    iget-wide v0, p0, Lorg/webrtc/DataChannel;->a:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "DataChannel has been disposed."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private native nativeBufferedAmount()J
.end method

.method private native nativeClose()V
.end method

.method private native nativeId()I
.end method

.method private native nativeLabel()Ljava/lang/String;
.end method

.method private native nativeRegisterObserver(Lorg/webrtc/DataChannel$Observer;)J
.end method

.method private native nativeSend([BZ)Z
.end method

.method private native nativeState()Lorg/webrtc/DataChannel$State;
.end method

.method private native nativeUnregisterObserver(J)V
.end method


# virtual methods
.method public b()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->a()V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->nativeClose()V

    return-void
.end method

.method public c()I
    .locals 1

    .line 1
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->a()V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->nativeId()I

    move-result v0

    return v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->a()V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->nativeLabel()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public e(Lorg/webrtc/DataChannel$Observer;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/DataChannel;->b:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    .line 3
    invoke-direct {p0, v0, v1}, Lorg/webrtc/DataChannel;->nativeUnregisterObserver(J)V

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lorg/webrtc/DataChannel;->nativeRegisterObserver(Lorg/webrtc/DataChannel$Observer;)J

    move-result-wide v0

    iput-wide v0, p0, Lorg/webrtc/DataChannel;->b:J

    return-void
.end method

.method public f()Lorg/webrtc/DataChannel$State;
    .locals 1

    .line 1
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->a()V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->nativeState()Lorg/webrtc/DataChannel$State;

    move-result-object v0

    return-object v0
.end method

.method public g()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/DataChannel;->a()V

    .line 2
    iget-wide v0, p0, Lorg/webrtc/DataChannel;->b:J

    invoke-direct {p0, v0, v1}, Lorg/webrtc/DataChannel;->nativeUnregisterObserver(J)V

    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Lorg/webrtc/DataChannel;->b:J

    return-void
.end method
