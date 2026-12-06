.class final enum Lorg/webrtc/HardwareVideoEncoder$YuvFormat$2;
.super Lorg/webrtc/HardwareVideoEncoder$YuvFormat;
.source "HardwareVideoEncoder.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/HardwareVideoEncoder$YuvFormat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4010
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/String;I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, v0}, Lorg/webrtc/HardwareVideoEncoder$YuvFormat;-><init>(Ljava/lang/String;ILorg/webrtc/w0;)V

    return-void
.end method


# virtual methods
.method fillBuffer(Ljava/nio/ByteBuffer;Lorg/webrtc/VideoFrame$Buffer;)V
    .locals 9

    .line 1
    invoke-interface {p2}, Lorg/webrtc/VideoFrame$Buffer;->c()Lorg/webrtc/VideoFrame$a;

    move-result-object p2

    .line 2
    invoke-interface {p2}, Lorg/webrtc/VideoFrame$a;->j()Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-interface {p2}, Lorg/webrtc/VideoFrame$a;->k()I

    move-result v1

    invoke-interface {p2}, Lorg/webrtc/VideoFrame$a;->e()Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-interface {p2}, Lorg/webrtc/VideoFrame$a;->g()I

    move-result v3

    .line 3
    invoke-interface {p2}, Lorg/webrtc/VideoFrame$a;->m()Ljava/nio/ByteBuffer;

    move-result-object v4

    invoke-interface {p2}, Lorg/webrtc/VideoFrame$a;->h()I

    move-result v5

    invoke-interface {p2}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v7

    invoke-interface {p2}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v8

    move-object v6, p1

    .line 4
    invoke-static/range {v0 .. v8}, Lorg/webrtc/YuvHelper;->b(Ljava/nio/ByteBuffer;ILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;II)V

    .line 5
    invoke-interface {p2}, Lorg/webrtc/VideoFrame$Buffer;->release()V

    return-void
.end method
