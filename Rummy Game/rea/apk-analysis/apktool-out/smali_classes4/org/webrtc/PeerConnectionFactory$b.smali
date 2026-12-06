.class public Lorg/webrtc/PeerConnectionFactory$b;
.super Ljava/lang/Object;
.source "PeerConnectionFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/PeerConnectionFactory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private a:Lorg/webrtc/PeerConnectionFactory$Options;

.field private b:Lorg/webrtc/audio/a;

.field private c:Lorg/webrtc/w;

.field private d:Lorg/webrtc/v;

.field private e:Lorg/webrtc/VideoEncoderFactory;

.field private f:Lorg/webrtc/VideoDecoderFactory;

.field private g:Lorg/webrtc/x;

.field private h:Lorg/webrtc/r0;

.field private i:Lorg/webrtc/g1;

.field private j:Lorg/webrtc/h1;

.field private k:Lorg/webrtc/d1;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lorg/webrtc/BuiltinAudioEncoderFactoryFactory;

    invoke-direct {v0}, Lorg/webrtc/BuiltinAudioEncoderFactoryFactory;-><init>()V

    iput-object v0, p0, Lorg/webrtc/PeerConnectionFactory$b;->c:Lorg/webrtc/w;

    .line 4
    new-instance v0, Lorg/webrtc/BuiltinAudioDecoderFactoryFactory;

    invoke-direct {v0}, Lorg/webrtc/BuiltinAudioDecoderFactoryFactory;-><init>()V

    iput-object v0, p0, Lorg/webrtc/PeerConnectionFactory$b;->d:Lorg/webrtc/v;

    return-void
.end method

.method synthetic constructor <init>(Lorg/webrtc/PeerConnectionFactory$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/PeerConnectionFactory$b;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lorg/webrtc/PeerConnectionFactory;
    .locals 24

    move-object/from16 v0, p0

    .line 1
    invoke-static {}, Lorg/webrtc/PeerConnectionFactory;->a()V

    .line 2
    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->b:Lorg/webrtc/audio/a;

    if-nez v1, :cond_0

    .line 3
    invoke-static {}, Lorg/webrtc/i0;->a()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lorg/webrtc/audio/JavaAudioDeviceModule;->b(Landroid/content/Context;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;

    move-result-object v1

    .line 4
    invoke-virtual {v1}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->a()Lorg/webrtc/audio/JavaAudioDeviceModule;

    move-result-object v1

    iput-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->b:Lorg/webrtc/audio/a;

    .line 5
    :cond_0
    invoke-static {}, Lorg/webrtc/i0;->a()Landroid/content/Context;

    move-result-object v2

    iget-object v3, v0, Lorg/webrtc/PeerConnectionFactory$b;->a:Lorg/webrtc/PeerConnectionFactory$Options;

    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->b:Lorg/webrtc/audio/a;

    .line 6
    invoke-interface {v1}, Lorg/webrtc/audio/a;->a()J

    move-result-wide v4

    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->c:Lorg/webrtc/w;

    .line 7
    invoke-interface {v1}, Lorg/webrtc/w;->a()J

    move-result-wide v6

    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->d:Lorg/webrtc/v;

    .line 8
    invoke-interface {v1}, Lorg/webrtc/v;->a()J

    move-result-wide v8

    iget-object v10, v0, Lorg/webrtc/PeerConnectionFactory$b;->e:Lorg/webrtc/VideoEncoderFactory;

    iget-object v11, v0, Lorg/webrtc/PeerConnectionFactory$b;->f:Lorg/webrtc/VideoDecoderFactory;

    .line 9
    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->g:Lorg/webrtc/x;

    const-wide/16 v12, 0x0

    if-nez v1, :cond_1

    move-wide v14, v12

    goto :goto_0

    :cond_1
    invoke-interface {v1}, Lorg/webrtc/x;->a()J

    move-result-wide v14

    .line 10
    :goto_0
    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->h:Lorg/webrtc/r0;

    if-nez v1, :cond_2

    move-wide/from16 v16, v12

    goto :goto_1

    :cond_2
    invoke-interface {v1}, Lorg/webrtc/r0;->a()J

    move-result-wide v16

    .line 11
    :goto_1
    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->i:Lorg/webrtc/g1;

    if-nez v1, :cond_3

    move-wide/from16 v18, v12

    goto :goto_2

    .line 12
    :cond_3
    invoke-interface {v1}, Lorg/webrtc/g1;->a()J

    move-result-wide v18

    .line 13
    :goto_2
    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->j:Lorg/webrtc/h1;

    if-nez v1, :cond_4

    move-wide/from16 v20, v12

    goto :goto_3

    .line 14
    :cond_4
    invoke-interface {v1}, Lorg/webrtc/h1;->a()J

    move-result-wide v20

    .line 15
    :goto_3
    iget-object v1, v0, Lorg/webrtc/PeerConnectionFactory$b;->k:Lorg/webrtc/d1;

    if-nez v1, :cond_5

    goto :goto_4

    :cond_5
    invoke-interface {v1}, Lorg/webrtc/d1;->a()J

    move-result-wide v12

    :goto_4
    move-wide/from16 v22, v12

    move-wide v12, v14

    move-wide/from16 v14, v16

    move-wide/from16 v16, v18

    move-wide/from16 v18, v20

    move-wide/from16 v20, v22

    .line 16
    invoke-static/range {v2 .. v21}, Lorg/webrtc/PeerConnectionFactory;->b(Landroid/content/Context;Lorg/webrtc/PeerConnectionFactory$Options;JJJLorg/webrtc/VideoEncoderFactory;Lorg/webrtc/VideoDecoderFactory;JJJJJ)Lorg/webrtc/PeerConnectionFactory;

    move-result-object v1

    return-object v1
.end method

.method public b(Lorg/webrtc/audio/a;)Lorg/webrtc/PeerConnectionFactory$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$b;->b:Lorg/webrtc/audio/a;

    return-object p0
.end method

.method public c(Lorg/webrtc/PeerConnectionFactory$Options;)Lorg/webrtc/PeerConnectionFactory$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$b;->a:Lorg/webrtc/PeerConnectionFactory$Options;

    return-object p0
.end method

.method public d(Lorg/webrtc/VideoDecoderFactory;)Lorg/webrtc/PeerConnectionFactory$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$b;->f:Lorg/webrtc/VideoDecoderFactory;

    return-object p0
.end method

.method public e(Lorg/webrtc/VideoEncoderFactory;)Lorg/webrtc/PeerConnectionFactory$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/PeerConnectionFactory$b;->e:Lorg/webrtc/VideoEncoderFactory;

    return-object p0
.end method
