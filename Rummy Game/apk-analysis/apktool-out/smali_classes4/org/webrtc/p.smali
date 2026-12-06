.class public final synthetic Lorg/webrtc/p;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lorg/webrtc/u1;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lorg/webrtc/u1;II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/webrtc/p;->a:Lorg/webrtc/u1;

    iput p2, p0, Lorg/webrtc/p;->b:I

    iput p3, p0, Lorg/webrtc/p;->c:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lorg/webrtc/p;->a:Lorg/webrtc/u1;

    iget v1, p0, Lorg/webrtc/p;->b:I

    iget v2, p0, Lorg/webrtc/p;->c:I

    invoke-virtual {v0, v1, v2}, Lorg/webrtc/u1;->p(II)V

    return-void
.end method
