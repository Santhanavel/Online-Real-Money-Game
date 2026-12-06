.class public final synthetic Lorg/webrtc/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/webrtc/Camera1Session$b;

.field public final synthetic b:[B


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/Camera1Session$b;[B)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/b;->a:Lorg/webrtc/Camera1Session$b;

    iput-object p2, p0, Lorg/webrtc/b;->b:[B

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lorg/webrtc/b;->a:Lorg/webrtc/Camera1Session$b;

    iget-object v1, p0, Lorg/webrtc/b;->b:[B

    invoke-virtual {v0, v1}, Lorg/webrtc/Camera1Session$b;->a([B)V

    return-void
.end method
