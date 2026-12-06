.class Lorg/webrtc/u1$a;
.super Ljava/lang/Object;
.source "SurfaceTextureHelper.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/u1;->j(Ljava/lang/String;Lorg/webrtc/m0$b;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;)Lorg/webrtc/u1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lorg/webrtc/u1;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/m0$b;

.field final synthetic b:Landroid/os/Handler;

.field final synthetic c:Z

.field final synthetic d:Lorg/webrtc/e2;

.field final synthetic e:Lorg/webrtc/u1$d;

.field final synthetic f:Ljava/lang/String;


# direct methods
.method constructor <init>(Lorg/webrtc/m0$b;Landroid/os/Handler;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/u1$a;->a:Lorg/webrtc/m0$b;

    iput-object p2, p0, Lorg/webrtc/u1$a;->b:Landroid/os/Handler;

    iput-boolean p3, p0, Lorg/webrtc/u1$a;->c:Z

    iput-object p4, p0, Lorg/webrtc/u1$a;->d:Lorg/webrtc/e2;

    iput-object p5, p0, Lorg/webrtc/u1$a;->e:Lorg/webrtc/u1$d;

    iput-object p6, p0, Lorg/webrtc/u1$a;->f:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lorg/webrtc/u1;
    .locals 8

    .line 1
    :try_start_0
    new-instance v7, Lorg/webrtc/u1;

    iget-object v1, p0, Lorg/webrtc/u1$a;->a:Lorg/webrtc/m0$b;

    iget-object v2, p0, Lorg/webrtc/u1$a;->b:Landroid/os/Handler;

    iget-boolean v3, p0, Lorg/webrtc/u1$a;->c:Z

    iget-object v4, p0, Lorg/webrtc/u1$a;->d:Lorg/webrtc/e2;

    iget-object v5, p0, Lorg/webrtc/u1$a;->e:Lorg/webrtc/u1$d;

    const/4 v6, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lorg/webrtc/u1;-><init>(Lorg/webrtc/m0$b;Landroid/os/Handler;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;Lorg/webrtc/u1$a;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v7

    :catch_0
    move-exception v0

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lorg/webrtc/u1$a;->f:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " create failure"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "SurfaceTextureHelper"

    invoke-static {v2, v1, v0}, Lorg/webrtc/Logging;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lorg/webrtc/u1$a;->a()Lorg/webrtc/u1;

    move-result-object v0

    return-object v0
.end method
