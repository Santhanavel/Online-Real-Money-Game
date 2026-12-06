.class public interface abstract Lorg/webrtc/m0;
.super Ljava/lang/Object;
.source "EglBase.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/m0$a;,
        Lorg/webrtc/m0$b;
    }
.end annotation


# static fields
.field public static final a:Ljava/lang/Object;

.field public static final b:[I

.field public static final c:[I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lorg/webrtc/m0;->a:Ljava/lang/Object;

    .line 2
    invoke-static {}, Lorg/webrtc/l0;->a()Lorg/webrtc/m0$a;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/m0$a;->a()[I

    move-result-object v0

    sput-object v0, Lorg/webrtc/m0;->b:[I

    .line 3
    invoke-static {}, Lorg/webrtc/l0;->a()Lorg/webrtc/m0$a;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lorg/webrtc/m0$a;->b(Z)Lorg/webrtc/m0$a;

    invoke-virtual {v0}, Lorg/webrtc/m0$a;->a()[I

    .line 4
    invoke-static {}, Lorg/webrtc/l0;->a()Lorg/webrtc/m0$a;

    move-result-object v0

    invoke-virtual {v0, v1}, Lorg/webrtc/m0$a;->d(Z)Lorg/webrtc/m0$a;

    invoke-virtual {v0}, Lorg/webrtc/m0$a;->a()[I

    move-result-object v0

    sput-object v0, Lorg/webrtc/m0;->c:[I

    .line 5
    invoke-static {}, Lorg/webrtc/l0;->a()Lorg/webrtc/m0$a;

    move-result-object v0

    .line 6
    invoke-virtual {v0, v1}, Lorg/webrtc/m0$a;->b(Z)Lorg/webrtc/m0$a;

    .line 7
    invoke-virtual {v0, v1}, Lorg/webrtc/m0$a;->d(Z)Lorg/webrtc/m0$a;

    .line 8
    invoke-virtual {v0}, Lorg/webrtc/m0$a;->a()[I

    .line 9
    invoke-static {}, Lorg/webrtc/l0;->a()Lorg/webrtc/m0$a;

    move-result-object v0

    invoke-virtual {v0, v1}, Lorg/webrtc/m0$a;->c(Z)Lorg/webrtc/m0$a;

    invoke-virtual {v0}, Lorg/webrtc/m0$a;->a()[I

    return-void
.end method


# virtual methods
.method public abstract a()I
.end method

.method public abstract b(Landroid/view/Surface;)V
.end method

.method public abstract c()Lorg/webrtc/m0$b;
.end method

.method public abstract d()V
.end method

.method public abstract e(Landroid/graphics/SurfaceTexture;)V
.end method

.method public abstract f()V
.end method

.method public abstract g()V
.end method

.method public abstract h()I
.end method

.method public abstract i(J)V
.end method

.method public abstract j()V
.end method

.method public abstract k()Z
.end method

.method public abstract l()V
.end method

.method public abstract release()V
.end method
