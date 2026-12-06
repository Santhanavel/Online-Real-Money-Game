.class public Lorg/webrtc/k0;
.super Ljava/lang/Object;
.source "DefaultVideoEncoderFactory.java"

# interfaces
.implements Lorg/webrtc/VideoEncoderFactory;


# instance fields
.field private final a:Lorg/webrtc/VideoEncoderFactory;

.field private final b:Lorg/webrtc/VideoEncoderFactory;


# direct methods
.method public constructor <init>(Lorg/webrtc/m0$b;ZZ)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lorg/webrtc/s1;

    invoke-direct {v0}, Lorg/webrtc/s1;-><init>()V

    iput-object v0, p0, Lorg/webrtc/k0;->b:Lorg/webrtc/VideoEncoderFactory;

    .line 3
    new-instance v0, Lorg/webrtc/x0;

    invoke-direct {v0, p1, p2, p3}, Lorg/webrtc/x0;-><init>(Lorg/webrtc/m0$b;ZZ)V

    iput-object v0, p0, Lorg/webrtc/k0;->a:Lorg/webrtc/VideoEncoderFactory;

    return-void
.end method


# virtual methods
.method public a()[Lorg/webrtc/y1;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 2
    iget-object v1, p0, Lorg/webrtc/k0;->b:Lorg/webrtc/VideoEncoderFactory;

    invoke-interface {v1}, Lorg/webrtc/VideoEncoderFactory;->a()[Lorg/webrtc/y1;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->addAll(Ljava/util/Collection;)Z

    .line 3
    iget-object v1, p0, Lorg/webrtc/k0;->a:Lorg/webrtc/VideoEncoderFactory;

    invoke-interface {v1}, Lorg/webrtc/VideoEncoderFactory;->a()[Lorg/webrtc/y1;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->addAll(Ljava/util/Collection;)Z

    .line 4
    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->size()I

    move-result v1

    new-array v1, v1, [Lorg/webrtc/y1;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lorg/webrtc/y1;

    return-object v0
.end method
