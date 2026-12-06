.class public Lorg/webrtc/NV21Buffer;
.super Ljava/lang/Object;
.source "NV21Buffer.java"

# interfaces
.implements Lorg/webrtc/VideoFrame$Buffer;


# instance fields
.field private final a:[B

.field private final b:I

.field private final c:I

.field private final d:Lorg/webrtc/o1;


# direct methods
.method public constructor <init>([BIILjava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lorg/webrtc/NV21Buffer;->a:[B

    .line 3
    iput p2, p0, Lorg/webrtc/NV21Buffer;->b:I

    .line 4
    iput p3, p0, Lorg/webrtc/NV21Buffer;->c:I

    .line 5
    new-instance p1, Lorg/webrtc/o1;

    invoke-direct {p1, p4}, Lorg/webrtc/o1;-><init>(Ljava/lang/Runnable;)V

    iput-object p1, p0, Lorg/webrtc/NV21Buffer;->d:Lorg/webrtc/o1;

    return-void
.end method

.method private static native nativeCropAndScale(IIIIII[BIILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;I)V
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/NV21Buffer;->c:I

    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/NV21Buffer;->b:I

    return v0
.end method

.method public c()Lorg/webrtc/VideoFrame$a;
    .locals 7

    .line 1
    iget v5, p0, Lorg/webrtc/NV21Buffer;->b:I

    iget v6, p0, Lorg/webrtc/NV21Buffer;->c:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v0, p0

    move v3, v5

    move v4, v6

    invoke-virtual/range {v0 .. v6}, Lorg/webrtc/NV21Buffer;->i(IIIIII)Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v0

    check-cast v0, Lorg/webrtc/VideoFrame$a;

    return-object v0
.end method

.method public i(IIIIII)Lorg/webrtc/VideoFrame$Buffer;
    .locals 17

    move-object/from16 v0, p0

    .line 1
    invoke-static/range {p5 .. p6}, Lorg/webrtc/JavaI420Buffer;->n(II)Lorg/webrtc/JavaI420Buffer;

    move-result-object v1

    .line 2
    iget-object v8, v0, Lorg/webrtc/NV21Buffer;->a:[B

    iget v9, v0, Lorg/webrtc/NV21Buffer;->b:I

    iget v10, v0, Lorg/webrtc/NV21Buffer;->c:I

    .line 3
    invoke-virtual {v1}, Lorg/webrtc/JavaI420Buffer;->j()Ljava/nio/ByteBuffer;

    move-result-object v11

    invoke-virtual {v1}, Lorg/webrtc/JavaI420Buffer;->k()I

    move-result v12

    invoke-virtual {v1}, Lorg/webrtc/JavaI420Buffer;->e()Ljava/nio/ByteBuffer;

    move-result-object v13

    .line 4
    invoke-virtual {v1}, Lorg/webrtc/JavaI420Buffer;->g()I

    move-result v14

    invoke-virtual {v1}, Lorg/webrtc/JavaI420Buffer;->m()Ljava/nio/ByteBuffer;

    move-result-object v15

    invoke-virtual {v1}, Lorg/webrtc/JavaI420Buffer;->h()I

    move-result v16

    move/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    .line 5
    invoke-static/range {v2 .. v16}, Lorg/webrtc/NV21Buffer;->nativeCropAndScale(IIIIII[BIILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;I)V

    return-object v1
.end method

.method public l()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/NV21Buffer;->d:Lorg/webrtc/o1;

    invoke-virtual {v0}, Lorg/webrtc/o1;->b()V

    return-void
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/NV21Buffer;->d:Lorg/webrtc/o1;

    invoke-virtual {v0}, Lorg/webrtc/o1;->a()V

    return-void
.end method
