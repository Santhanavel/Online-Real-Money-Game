.class Lorg/webrtc/d0$b;
.super Lorg/webrtc/d0$d;
.source "CameraEnumerationAndroid.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/d0;->b(Ljava/util/List;II)Lorg/webrtc/q1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lorg/webrtc/d0$d<",
        "Lorg/webrtc/q1;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:I


# direct methods
.method constructor <init>(II)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/webrtc/d0$b;->a:I

    iput p2, p0, Lorg/webrtc/d0$b;->b:I

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lorg/webrtc/d0$d;-><init>(Lorg/webrtc/d0$a;)V

    return-void
.end method


# virtual methods
.method bridge synthetic a(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lorg/webrtc/q1;

    invoke-virtual {p0, p1}, Lorg/webrtc/d0$b;->b(Lorg/webrtc/q1;)I

    move-result p1

    return p1
.end method

.method b(Lorg/webrtc/q1;)I
    .locals 2

    .line 1
    iget v0, p0, Lorg/webrtc/d0$b;->a:I

    iget v1, p1, Lorg/webrtc/q1;->a:I

    sub-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    iget v1, p0, Lorg/webrtc/d0$b;->b:I

    iget p1, p1, Lorg/webrtc/q1;->b:I

    sub-int/2addr v1, p1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result p1

    add-int/2addr v0, p1

    return v0
.end method
