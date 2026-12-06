.class Lorg/webrtc/k1;
.super Ljava/lang/Object;
.source "Predicate.java"

# interfaces
.implements Lorg/webrtc/l1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lorg/webrtc/l1<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/l1;

.field final synthetic b:Lorg/webrtc/l1;


# direct methods
.method constructor <init>(Lorg/webrtc/l1;Lorg/webrtc/l1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/k1;->b:Lorg/webrtc/l1;

    iput-object p2, p0, Lorg/webrtc/k1;->a:Lorg/webrtc/l1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public synthetic a(Lorg/webrtc/l1;)Lorg/webrtc/l1;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/l1<",
            "-TT;>;)",
            "Lorg/webrtc/l1<",
            "TT;>;"
        }
    .end annotation

    invoke-static {p0, p1}, Lorg/webrtc/j1;->a(Lorg/webrtc/l1;Lorg/webrtc/l1;)Lorg/webrtc/l1;

    move-result-object p1

    return-object p1
.end method

.method public test(Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/webrtc/k1;->b:Lorg/webrtc/l1;

    invoke-interface {v0, p1}, Lorg/webrtc/l1;->test(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lorg/webrtc/k1;->a:Lorg/webrtc/l1;

    invoke-interface {v0, p1}, Lorg/webrtc/l1;->test(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
