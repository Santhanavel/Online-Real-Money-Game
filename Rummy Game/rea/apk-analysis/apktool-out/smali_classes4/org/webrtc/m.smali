.class public final synthetic Lorg/webrtc/m;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# instance fields
.field public final synthetic a:Lorg/webrtc/u1;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/u1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/m;->a:Lorg/webrtc/u1;

    return-void
.end method


# virtual methods
.method public final onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 1

    iget-object v0, p0, Lorg/webrtc/m;->a:Lorg/webrtc/u1;

    invoke-virtual {v0, p1}, Lorg/webrtc/u1;->n(Landroid/graphics/SurfaceTexture;)V

    return-void
.end method
