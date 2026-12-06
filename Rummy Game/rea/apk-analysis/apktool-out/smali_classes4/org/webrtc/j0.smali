.class public Lorg/webrtc/j0;
.super Ljava/lang/Object;
.source "DefaultVideoDecoderFactory.java"

# interfaces
.implements Lorg/webrtc/VideoDecoderFactory;


# instance fields
.field private final a:Lorg/webrtc/VideoDecoderFactory;

.field private final b:Lorg/webrtc/VideoDecoderFactory;

.field private final c:Lorg/webrtc/VideoDecoderFactory;


# direct methods
.method public constructor <init>(Lorg/webrtc/m0$b;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lorg/webrtc/r1;

    invoke-direct {v0}, Lorg/webrtc/r1;-><init>()V

    iput-object v0, p0, Lorg/webrtc/j0;->b:Lorg/webrtc/VideoDecoderFactory;

    .line 3
    new-instance v0, Lorg/webrtc/v0;

    invoke-direct {v0, p1}, Lorg/webrtc/v0;-><init>(Lorg/webrtc/m0$b;)V

    iput-object v0, p0, Lorg/webrtc/j0;->a:Lorg/webrtc/VideoDecoderFactory;

    .line 4
    new-instance v0, Lorg/webrtc/i1;

    invoke-direct {v0, p1}, Lorg/webrtc/i1;-><init>(Lorg/webrtc/m0$b;)V

    iput-object v0, p0, Lorg/webrtc/j0;->c:Lorg/webrtc/VideoDecoderFactory;

    return-void
.end method


# virtual methods
.method public a()[Lorg/webrtc/y1;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 2
    iget-object v1, p0, Lorg/webrtc/j0;->b:Lorg/webrtc/VideoDecoderFactory;

    invoke-interface {v1}, Lorg/webrtc/VideoDecoderFactory;->a()[Lorg/webrtc/y1;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->addAll(Ljava/util/Collection;)Z

    .line 3
    iget-object v1, p0, Lorg/webrtc/j0;->a:Lorg/webrtc/VideoDecoderFactory;

    invoke-interface {v1}, Lorg/webrtc/VideoDecoderFactory;->a()[Lorg/webrtc/y1;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->addAll(Ljava/util/Collection;)Z

    .line 4
    iget-object v1, p0, Lorg/webrtc/j0;->c:Lorg/webrtc/VideoDecoderFactory;

    if-eqz v1, :cond_0

    .line 5
    invoke-interface {v1}, Lorg/webrtc/VideoDecoderFactory;->a()[Lorg/webrtc/y1;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->addAll(Ljava/util/Collection;)Z

    .line 7
    :cond_0
    invoke-virtual {v0}, Ljava/util/LinkedHashSet;->size()I

    move-result v1

    new-array v1, v1, [Lorg/webrtc/y1;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lorg/webrtc/y1;

    return-object v0
.end method
