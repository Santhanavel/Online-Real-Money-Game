.class Lorg/webrtc/v1$a;
.super Ljava/lang/Object;
.source "TextureBufferImpl.java"

# interfaces
.implements Lorg/webrtc/v1$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/v1;->p(Landroid/graphics/Matrix;IIII)Lorg/webrtc/v1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/v1;


# direct methods
.method constructor <init>(Lorg/webrtc/v1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/v1$a;->a:Lorg/webrtc/v1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/v1;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lorg/webrtc/v1$a;->a:Lorg/webrtc/v1;

    invoke-virtual {p1}, Lorg/webrtc/v1;->release()V

    return-void
.end method

.method public b(Lorg/webrtc/v1;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lorg/webrtc/v1$a;->a:Lorg/webrtc/v1;

    invoke-static {p1}, Lorg/webrtc/v1;->n(Lorg/webrtc/v1;)Lorg/webrtc/v1$b;

    move-result-object p1

    iget-object v0, p0, Lorg/webrtc/v1$a;->a:Lorg/webrtc/v1;

    invoke-interface {p1, v0}, Lorg/webrtc/v1$b;->b(Lorg/webrtc/v1;)V

    return-void
.end method

.method public c(Lorg/webrtc/v1;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lorg/webrtc/v1$a;->a:Lorg/webrtc/v1;

    invoke-static {p1}, Lorg/webrtc/v1;->n(Lorg/webrtc/v1;)Lorg/webrtc/v1$b;

    move-result-object p1

    iget-object v0, p0, Lorg/webrtc/v1$a;->a:Lorg/webrtc/v1;

    invoke-interface {p1, v0}, Lorg/webrtc/v1$b;->c(Lorg/webrtc/v1;)V

    return-void
.end method
