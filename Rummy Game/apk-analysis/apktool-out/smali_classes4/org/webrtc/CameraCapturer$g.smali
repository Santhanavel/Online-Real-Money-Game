.class Lorg/webrtc/CameraCapturer$g;
.super Ljava/lang/Object;
.source "CameraCapturer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/CameraCapturer;->b(Lorg/webrtc/g0$c;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/g0$c;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lorg/webrtc/CameraCapturer;


# direct methods
.method constructor <init>(Lorg/webrtc/CameraCapturer;Lorg/webrtc/g0$c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/CameraCapturer$g;->c:Lorg/webrtc/CameraCapturer;

    iput-object p2, p0, Lorg/webrtc/CameraCapturer$g;->a:Lorg/webrtc/g0$c;

    iput-object p3, p0, Lorg/webrtc/CameraCapturer$g;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/webrtc/CameraCapturer$g;->c:Lorg/webrtc/CameraCapturer;

    iget-object v1, p0, Lorg/webrtc/CameraCapturer$g;->a:Lorg/webrtc/g0$c;

    iget-object v2, p0, Lorg/webrtc/CameraCapturer$g;->b:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lorg/webrtc/CameraCapturer;->r(Lorg/webrtc/CameraCapturer;Lorg/webrtc/g0$c;Ljava/lang/String;)V

    return-void
.end method
