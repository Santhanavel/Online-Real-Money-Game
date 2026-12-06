.class Lorg/webrtc/q0$b;
.super Ljava/lang/Object;
.source "EglRenderer.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/q0;->l(Lorg/webrtc/m0$b;[ILorg/webrtc/RendererCommon$b;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/q0;


# direct methods
.method constructor <init>(Lorg/webrtc/q0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/q0$b;->a:Lorg/webrtc/q0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0$b;->a:Lorg/webrtc/q0;

    invoke-static {v0}, Lorg/webrtc/q0;->d(Lorg/webrtc/q0;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/q0$b;->a:Lorg/webrtc/q0;

    const/4 v2, 0x0

    invoke-static {v1, v2}, Lorg/webrtc/q0;->f(Lorg/webrtc/q0;Landroid/os/Handler;)Landroid/os/Handler;

    .line 3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method
