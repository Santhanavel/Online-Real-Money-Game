.class public Lorg/webrtc/s0;
.super Lorg/webrtc/GlGenericDrawer;
.source "GlRectDrawer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/s0$b;
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    new-instance v0, Lorg/webrtc/s0$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lorg/webrtc/s0$b;-><init>(Lorg/webrtc/s0$a;)V

    const-string v1, "void main() {\n  gl_FragColor = sample(tc);\n}\n"

    invoke-direct {p0, v1, v0}, Lorg/webrtc/GlGenericDrawer;-><init>(Ljava/lang/String;Lorg/webrtc/GlGenericDrawer$a;)V

    return-void
.end method
