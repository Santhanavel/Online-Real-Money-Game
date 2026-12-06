.class public Lorg/webrtc/b0;
.super Lorg/webrtc/CameraCapturer;
.source "Camera2Capturer.java"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x15
.end annotation


# instance fields
.field private final x:Landroid/hardware/camera2/CameraManager;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Lorg/webrtc/g0$a;)V
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/c0;

    invoke-direct {v0, p1}, Lorg/webrtc/c0;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, p2, p3, v0}, Lorg/webrtc/CameraCapturer;-><init>(Ljava/lang/String;Lorg/webrtc/g0$a;Lorg/webrtc/e0;)V

    const-string p2, "camera"

    .line 2
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/hardware/camera2/CameraManager;

    iput-object p1, p0, Lorg/webrtc/b0;->x:Landroid/hardware/camera2/CameraManager;

    return-void
.end method


# virtual methods
.method protected M(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Lorg/webrtc/u1;Ljava/lang/String;III)V
    .locals 10

    move-object v0, p0

    .line 1
    iget-object v4, v0, Lorg/webrtc/b0;->x:Landroid/hardware/camera2/CameraManager;

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v5, p4

    move-object v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-static/range {v1 .. v9}, Lorg/webrtc/Camera2Session;->A(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Landroid/hardware/camera2/CameraManager;Lorg/webrtc/u1;Ljava/lang/String;III)V

    return-void
.end method
