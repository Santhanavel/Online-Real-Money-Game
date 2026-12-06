.class Lorg/webrtc/d0$a;
.super Lorg/webrtc/d0$d;
.source "CameraEnumerationAndroid.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/d0;->a(Ljava/util/List;I)Lorg/webrtc/d0$c$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/webrtc/d0$d<",
        "Lorg/webrtc/d0$c$a;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/webrtc/d0$a;->a:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lorg/webrtc/d0$d;-><init>(Lorg/webrtc/d0$a;)V

    return-void
.end method

.method private c(IIII)I
    .locals 0

    if-ge p1, p2, :cond_0

    mul-int p1, p1, p3

    goto :goto_0

    :cond_0
    mul-int p3, p3, p2

    sub-int/2addr p1, p2

    mul-int p1, p1, p4

    add-int/2addr p1, p3

    :goto_0
    return p1
.end method


# virtual methods
.method bridge synthetic a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lorg/webrtc/d0$c$a;

    invoke-virtual {p0, p1}, Lorg/webrtc/d0$a;->b(Lorg/webrtc/d0$c$a;)I

    move-result p1

    return p1
.end method

.method b(Lorg/webrtc/d0$c$a;)I
    .locals 4

    .line 1
    iget v0, p1, Lorg/webrtc/d0$c$a;->a:I

    const/16 v1, 0x1f40

    const/4 v2, 0x1

    const/4 v3, 0x4

    invoke-direct {p0, v0, v1, v2, v3}, Lorg/webrtc/d0$a;->c(IIII)I

    move-result v0

    .line 2
    iget v1, p0, Lorg/webrtc/d0$a;->a:I

    mul-int/lit16 v1, v1, 0x3e8

    iget p1, p1, Lorg/webrtc/d0$c$a;->b:I

    sub-int/2addr v1, p1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    const/16 v1, 0x1388

    const/4 v3, 0x3

    invoke-direct {p0, p1, v1, v2, v3}, Lorg/webrtc/d0$a;->c(IIII)I

    move-result p1

    add-int/2addr v0, p1

    return v0
.end method
