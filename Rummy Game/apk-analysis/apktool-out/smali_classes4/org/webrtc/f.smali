.class public final synthetic Lorg/webrtc/f;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/webrtc/q0;

.field public final synthetic b:Landroid/os/Looper;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/q0;Landroid/os/Looper;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/f;->a:Lorg/webrtc/q0;

    iput-object p2, p0, Lorg/webrtc/f;->b:Landroid/os/Looper;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lorg/webrtc/f;->a:Lorg/webrtc/q0;

    iget-object v1, p0, Lorg/webrtc/f;->b:Landroid/os/Looper;

    invoke-virtual {v0, v1}, Lorg/webrtc/q0;->o(Landroid/os/Looper;)V

    return-void
.end method
