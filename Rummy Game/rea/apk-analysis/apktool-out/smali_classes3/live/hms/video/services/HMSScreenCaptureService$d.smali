.class public final Llive/hms/video/services/HMSScreenCaptureService$d;
.super Ljava/lang/Object;
.source "HMSScreenCaptureService.kt"

# interfaces
.implements Lorg/webrtc/h0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/services/HMSScreenCaptureService;->e(Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Lorg/webrtc/b2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/b2;

.field final synthetic b:Llive/hms/video/services/HMSScreenCaptureService;


# direct methods
.method constructor <init>(Lorg/webrtc/b2;Llive/hms/video/services/HMSScreenCaptureService;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/services/HMSScreenCaptureService$d;->a:Lorg/webrtc/b2;

    iput-object p2, p0, Llive/hms/video/services/HMSScreenCaptureService$d;->b:Llive/hms/video/services/HMSScreenCaptureService;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/VideoFrame;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService$d;->a:Lorg/webrtc/b2;

    invoke-virtual {v0}, Lorg/webrtc/b2;->h()Lorg/webrtc/h0;

    move-result-object v0

    invoke-interface {v0, p1}, Lorg/webrtc/h0;->a(Lorg/webrtc/VideoFrame;)V

    if-nez p1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService$d;->b:Llive/hms/video/services/HMSScreenCaptureService;

    invoke-static {v0, p1}, Llive/hms/video/services/HMSScreenCaptureService;->a(Llive/hms/video/services/HMSScreenCaptureService;Lorg/webrtc/VideoFrame;)V

    :goto_0
    return-void
.end method

.method public c()V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService$d;->a:Lorg/webrtc/b2;

    invoke-virtual {v0}, Lorg/webrtc/b2;->h()Lorg/webrtc/h0;

    move-result-object v0

    invoke-interface {v0}, Lorg/webrtc/h0;->c()V

    return-void
.end method

.method public d(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService$d;->a:Lorg/webrtc/b2;

    invoke-virtual {v0}, Lorg/webrtc/b2;->h()Lorg/webrtc/h0;

    move-result-object v0

    invoke-interface {v0, p1}, Lorg/webrtc/h0;->d(Z)V

    return-void
.end method
