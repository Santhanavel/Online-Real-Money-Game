.class public final synthetic Lorg/webrtc/s;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/webrtc/v1;

.field public final synthetic b:Lorg/webrtc/v1$b;


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/v1;Lorg/webrtc/v1$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/s;->a:Lorg/webrtc/v1;

    iput-object p2, p0, Lorg/webrtc/s;->b:Lorg/webrtc/v1$b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lorg/webrtc/s;->a:Lorg/webrtc/v1;

    iget-object v1, p0, Lorg/webrtc/s;->b:Lorg/webrtc/v1$b;

    invoke-virtual {v0, v1}, Lorg/webrtc/v1;->q(Lorg/webrtc/v1$b;)V

    return-void
.end method
