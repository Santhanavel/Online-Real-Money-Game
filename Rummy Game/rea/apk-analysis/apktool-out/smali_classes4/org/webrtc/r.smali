.class public final synthetic Lorg/webrtc/r;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Lorg/webrtc/v1;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/v1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/r;->a:Lorg/webrtc/v1;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lorg/webrtc/r;->a:Lorg/webrtc/v1;

    invoke-virtual {v0}, Lorg/webrtc/v1;->r()Lorg/webrtc/VideoFrame$a;

    move-result-object v0

    return-object v0
.end method
