.class public final synthetic Lorg/webrtc/g;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/webrtc/q0;

.field public final synthetic b:Lorg/webrtc/m0$b;

.field public final synthetic c:[I


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/q0;Lorg/webrtc/m0$b;[I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/g;->a:Lorg/webrtc/q0;

    iput-object p2, p0, Lorg/webrtc/g;->b:Lorg/webrtc/m0$b;

    iput-object p3, p0, Lorg/webrtc/g;->c:[I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lorg/webrtc/g;->a:Lorg/webrtc/q0;

    iget-object v1, p0, Lorg/webrtc/g;->b:Lorg/webrtc/m0$b;

    iget-object v2, p0, Lorg/webrtc/g;->c:[I

    invoke-virtual {v0, v1, v2}, Lorg/webrtc/q0;->m(Lorg/webrtc/m0$b;[I)V

    return-void
.end method
