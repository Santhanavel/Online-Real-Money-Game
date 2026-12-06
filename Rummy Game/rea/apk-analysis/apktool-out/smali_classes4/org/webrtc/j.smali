.class public final synthetic Lorg/webrtc/j;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/webrtc/q0;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/q0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/j;->a:Lorg/webrtc/q0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lorg/webrtc/j;->a:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->q(Lorg/webrtc/q0;)V

    return-void
.end method
