.class public Lorg/webrtc/d0$c;
.super Ljava/lang/Object;
.source "CameraEnumerationAndroid.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/webrtc/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/d0$c$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Lorg/webrtc/d0$c$a;


# direct methods
.method public constructor <init>(IIII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lorg/webrtc/d0$c;->a:I

    .line 3
    iput p2, p0, Lorg/webrtc/d0$c;->b:I

    .line 4
    new-instance p1, Lorg/webrtc/d0$c$a;

    invoke-direct {p1, p3, p4}, Lorg/webrtc/d0$c$a;-><init>(II)V

    iput-object p1, p0, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    return-void
.end method

.method public constructor <init>(IILorg/webrtc/d0$c$a;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p1, p0, Lorg/webrtc/d0$c;->a:I

    .line 7
    iput p2, p0, Lorg/webrtc/d0$c;->b:I

    .line 8
    iput-object p3, p0, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    return-void
.end method

.method public static b(III)I
    .locals 1

    const/16 v0, 0x11

    if-ne p2, v0, :cond_0

    mul-int p0, p0, p1

    .line 1
    invoke-static {p2}, Landroid/graphics/ImageFormat;->getBitsPerPixel(I)I

    move-result p1

    mul-int p0, p0, p1

    div-int/lit8 p0, p0, 0x8

    return p0

    .line 2
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Don\'t know how to calculate the frame size of non-NV21 image formats."

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public a()I
    .locals 3

    .line 1
    iget v0, p0, Lorg/webrtc/d0$c;->a:I

    iget v1, p0, Lorg/webrtc/d0$c;->b:I

    const/16 v2, 0x11

    invoke-static {v0, v1, v2}, Lorg/webrtc/d0$c;->b(III)I

    move-result v0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    instance-of v0, p1, Lorg/webrtc/d0$c;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 2
    :cond_0
    check-cast p1, Lorg/webrtc/d0$c;

    .line 3
    iget v0, p0, Lorg/webrtc/d0$c;->a:I

    iget v2, p1, Lorg/webrtc/d0$c;->a:I

    if-ne v0, v2, :cond_1

    iget v0, p0, Lorg/webrtc/d0$c;->b:I

    iget v2, p1, Lorg/webrtc/d0$c;->b:I

    if-ne v0, v2, :cond_1

    iget-object v0, p0, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    iget-object p1, p1, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    .line 4
    invoke-virtual {v0, p1}, Lorg/webrtc/d0$c$a;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lorg/webrtc/d0$c;->a:I

    const v1, 0xffd9

    mul-int v0, v0, v1

    iget v1, p0, Lorg/webrtc/d0$c;->b:I

    add-int/2addr v0, v1

    mul-int/lit16 v0, v0, 0xfb

    add-int/lit8 v0, v0, 0x1

    iget-object v1, p0, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    invoke-virtual {v1}, Lorg/webrtc/d0$c$a;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v1, p0, Lorg/webrtc/d0$c;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "x"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/webrtc/d0$c;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "@"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
