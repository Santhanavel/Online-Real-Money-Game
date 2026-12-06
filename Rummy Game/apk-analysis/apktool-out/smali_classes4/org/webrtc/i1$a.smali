.class Lorg/webrtc/i1$a;
.super Ljava/lang/Object;
.source "PlatformSoftwareVideoDecoderFactory.java"

# interfaces
.implements Lorg/webrtc/l1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/i1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lorg/webrtc/l1<",
        "Landroid/media/MediaCodecInfo;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public synthetic a(Lorg/webrtc/l1;)Lorg/webrtc/l1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/l1<",
            "-TT;>;)",
            "Lorg/webrtc/l1<",
            "TT;>;"
        }
    .end annotation

    invoke-static {p0, p1}, Lorg/webrtc/j1;->a(Lorg/webrtc/l1;Lorg/webrtc/l1;)Lorg/webrtc/l1;

    move-result-object p1

    return-object p1
.end method

.method public b(Landroid/media/MediaCodecInfo;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lorg/webrtc/z0;->f(Landroid/media/MediaCodecInfo;)Z

    move-result p1

    return p1
.end method

.method public bridge synthetic test(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Landroid/media/MediaCodecInfo;

    invoke-virtual {p0, p1}, Lorg/webrtc/i1$a;->b(Landroid/media/MediaCodecInfo;)Z

    move-result p1

    return p1
.end method
