.class public Lorg/webrtc/VideoFrame;
.super Ljava/lang/Object;
.source "VideoFrame.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/VideoFrame$TextureBuffer;,
        Lorg/webrtc/VideoFrame$a;,
        Lorg/webrtc/VideoFrame$Buffer;
    }
.end annotation


# instance fields
.field private final a:Lorg/webrtc/VideoFrame$Buffer;

.field private final b:I

.field private final c:J


# direct methods
.method public constructor <init>(Lorg/webrtc/VideoFrame$Buffer;IJ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_1

    .line 2
    rem-int/lit8 v0, p2, 0x5a

    if-nez v0, :cond_0

    .line 3
    iput-object p1, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    .line 4
    iput p2, p0, Lorg/webrtc/VideoFrame;->b:I

    .line 5
    iput-wide p3, p0, Lorg/webrtc/VideoFrame;->c:J

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "rotation must be a multiple of 90"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 7
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "buffer not allowed to be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public a()Lorg/webrtc/VideoFrame$Buffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    return-object v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/VideoFrame;->b:I

    rem-int/lit16 v0, v0, 0xb4

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    invoke-interface {v0}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v0

    return v0

    .line 3
    :cond_0
    iget-object v0, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    invoke-interface {v0}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v0

    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/VideoFrame;->b:I

    rem-int/lit16 v0, v0, 0xb4

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    invoke-interface {v0}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v0

    return v0

    .line 3
    :cond_0
    iget-object v0, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    invoke-interface {v0}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v0

    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/VideoFrame;->b:I

    return v0
.end method

.method public e()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/webrtc/VideoFrame;->c:J

    return-wide v0
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    invoke-interface {v0}, Lorg/webrtc/VideoFrame$Buffer;->release()V

    return-void
.end method

.method public g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/VideoFrame;->a:Lorg/webrtc/VideoFrame$Buffer;

    invoke-interface {v0}, Lorg/webrtc/VideoFrame$Buffer;->l()V

    return-void
.end method
