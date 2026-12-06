.class public Lorg/webrtc/z;
.super Lorg/webrtc/CameraCapturer;
.source "Camera1Capturer.java"


# instance fields
.field private final x:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Lorg/webrtc/g0$a;Z)V
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/a0;

    invoke-direct {v0, p3}, Lorg/webrtc/a0;-><init>(Z)V

    invoke-direct {p0, p1, p2, v0}, Lorg/webrtc/CameraCapturer;-><init>(Ljava/lang/String;Lorg/webrtc/g0$a;Lorg/webrtc/e0;)V

    .line 2
    iput-boolean p3, p0, Lorg/webrtc/z;->x:Z

    return-void
.end method


# virtual methods
.method protected M(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Lorg/webrtc/u1;Ljava/lang/String;III)V
    .locals 10

    move-object v0, p0

    .line 1
    iget-boolean v3, v0, Lorg/webrtc/z;->x:Z

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-static/range {v1 .. v9}, Lorg/webrtc/Camera1Session;->n(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;ZLandroid/content/Context;Lorg/webrtc/u1;Ljava/lang/String;III)V

    return-void
.end method
