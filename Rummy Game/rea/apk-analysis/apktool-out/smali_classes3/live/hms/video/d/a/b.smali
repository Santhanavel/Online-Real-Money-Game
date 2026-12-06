.class public abstract Llive/hms/video/d/a/b;
.super Ljava/lang/Object;
.source "HMSMediaStream.kt"


# instance fields
.field private final a:Lorg/webrtc/MediaStream;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Llive/hms/video/media/tracks/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/webrtc/MediaStream;)V
    .locals 1

    const-string v0, "nativeStream"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/d/a/b;->a:Lorg/webrtc/MediaStream;

    .line 2
    invoke-virtual {p1}, Lorg/webrtc/MediaStream;->d()Ljava/lang/String;

    move-result-object p1

    const-string v0, "nativeStream.id"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Llive/hms/video/d/a/b;->b:Ljava/lang/String;

    .line 3
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llive/hms/video/d/a/b;->c:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/d/a/b;->b:Ljava/lang/String;

    return-object v0
.end method

.method protected final b()Lorg/webrtc/MediaStream;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/d/a/b;->a:Lorg/webrtc/MediaStream;

    return-object v0
.end method

.method public final c()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Llive/hms/video/media/tracks/i;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/d/a/b;->c:Ljava/util/ArrayList;

    return-object v0
.end method
