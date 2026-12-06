.class public final synthetic Lorg/webrtc/e;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lorg/webrtc/VideoSink;


# instance fields
.field public final synthetic a:Lorg/webrtc/Camera2Session$d;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/Camera2Session$d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/e;->a:Lorg/webrtc/Camera2Session$d;

    return-void
.end method


# virtual methods
.method public final a(Lorg/webrtc/VideoFrame;)V
    .locals 1

    iget-object v0, p0, Lorg/webrtc/e;->a:Lorg/webrtc/Camera2Session$d;

    invoke-virtual {v0, p1}, Lorg/webrtc/Camera2Session$d;->c(Lorg/webrtc/VideoFrame;)V

    return-void
.end method
