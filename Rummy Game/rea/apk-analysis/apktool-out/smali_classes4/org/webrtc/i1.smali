.class public Lorg/webrtc/i1;
.super Lorg/webrtc/a1;
.source "PlatformSoftwareVideoDecoderFactory.java"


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
    new-instance v0, Lorg/webrtc/i1$a;

    invoke-direct {v0}, Lorg/webrtc/i1$a;-><init>()V

    sput-object v0, Lorg/webrtc/i1;->b:Lorg/webrtc/l1;

    return-void
.end method

.method public constructor <init>(Lorg/webrtc/m0$b;)V
    .locals 1

    .line 1
    sget-object v0, Lorg/webrtc/i1;->b:Lorg/webrtc/l1;

    invoke-direct {p0, p1, v0}, Lorg/webrtc/a1;-><init>(Lorg/webrtc/m0$b;Lorg/webrtc/l1;)V

    return-void
.end method
