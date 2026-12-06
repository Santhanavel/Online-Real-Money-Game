.class Lorg/webrtc/CameraCapturer$e;
.super Ljava/lang/Object;
.source "CameraCapturer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/CameraCapturer;->N(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/CameraCapturer;


# direct methods
.method constructor <init>(Lorg/webrtc/CameraCapturer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-static {v0}, Lorg/webrtc/CameraCapturer;->v(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/CameraSession$a;

    move-result-object v1

    iget-object v2, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-static {v2}, Lorg/webrtc/CameraCapturer;->x(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/CameraSession$b;

    move-result-object v2

    iget-object v3, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-static {v3}, Lorg/webrtc/CameraCapturer;->y(Lorg/webrtc/CameraCapturer;)Landroid/content/Context;

    move-result-object v3

    iget-object v4, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    .line 2
    invoke-static {v4}, Lorg/webrtc/CameraCapturer;->K(Lorg/webrtc/CameraCapturer;)Lorg/webrtc/u1;

    move-result-object v4

    iget-object v5, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-static {v5}, Lorg/webrtc/CameraCapturer;->n(Lorg/webrtc/CameraCapturer;)Ljava/lang/String;

    move-result-object v5

    iget-object v6, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-static {v6}, Lorg/webrtc/CameraCapturer;->z(Lorg/webrtc/CameraCapturer;)I

    move-result v6

    iget-object v7, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-static {v7}, Lorg/webrtc/CameraCapturer;->A(Lorg/webrtc/CameraCapturer;)I

    move-result v7

    iget-object v8, p0, Lorg/webrtc/CameraCapturer$e;->a:Lorg/webrtc/CameraCapturer;

    invoke-static {v8}, Lorg/webrtc/CameraCapturer;->B(Lorg/webrtc/CameraCapturer;)I

    move-result v8

    .line 3
    invoke-virtual/range {v0 .. v8}, Lorg/webrtc/CameraCapturer;->M(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Lorg/webrtc/u1;Ljava/lang/String;III)V

    return-void
.end method
