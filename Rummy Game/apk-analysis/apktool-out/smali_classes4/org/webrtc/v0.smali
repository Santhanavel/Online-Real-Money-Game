.class public Lorg/webrtc/v0;
.super Lorg/webrtc/a1;
.source "HardwareVideoDecoderFactory.java"


# static fields
.field private static final b:Lorg/webrtc/l1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/webrtc/l1<",
            "Landroid/media/MediaCodecInfo;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/v0$a;

    invoke-direct {v0}, Lorg/webrtc/v0$a;-><init>()V

    sput-object v0, Lorg/webrtc/v0;->b:Lorg/webrtc/l1;

    return-void
.end method

.method public constructor <init>(Lorg/webrtc/m0$b;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lorg/webrtc/v0;-><init>(Lorg/webrtc/m0$b;Lorg/webrtc/l1;)V

    return-void
.end method

.method public constructor <init>(Lorg/webrtc/m0$b;Lorg/webrtc/l1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/m0$b;",
            "Lorg/webrtc/l1<",
            "Landroid/media/MediaCodecInfo;",
            ">;)V"
        }
    .end annotation

    if-nez p2, :cond_0

    .line 2
    sget-object p2, Lorg/webrtc/v0;->b:Lorg/webrtc/l1;

    goto :goto_0

    .line 3
    :cond_0
    sget-object v0, Lorg/webrtc/v0;->b:Lorg/webrtc/l1;

    invoke-interface {p2, v0}, Lorg/webrtc/l1;->a(Lorg/webrtc/l1;)Lorg/webrtc/l1;

    move-result-object p2

    .line 4
    :goto_0
    invoke-direct {p0, p1, p2}, Lorg/webrtc/a1;-><init>(Lorg/webrtc/m0$b;Lorg/webrtc/l1;)V

    return-void
.end method
