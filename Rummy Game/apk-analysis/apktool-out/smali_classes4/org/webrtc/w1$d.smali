.class Lorg/webrtc/w1$d;
.super Ljava/lang/Object;
.source "ThreadUtils.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/webrtc/w1;->e(Landroid/os/Handler;Ljava/util/concurrent/Callable;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lorg/webrtc/w1$b;

.field final synthetic b:Ljava/util/concurrent/Callable;

.field final synthetic c:Lorg/webrtc/w1$a;

.field final synthetic d:Ljava/util/concurrent/CountDownLatch;


# direct methods
.method constructor <init>(Lorg/webrtc/w1$b;Ljava/util/concurrent/Callable;Lorg/webrtc/w1$a;Ljava/util/concurrent/CountDownLatch;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/w1$d;->a:Lorg/webrtc/w1$b;

    iput-object p2, p0, Lorg/webrtc/w1$d;->b:Ljava/util/concurrent/Callable;

    iput-object p3, p0, Lorg/webrtc/w1$d;->c:Lorg/webrtc/w1$a;

    iput-object p4, p0, Lorg/webrtc/w1$d;->d:Ljava/util/concurrent/CountDownLatch;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lorg/webrtc/w1$d;->a:Lorg/webrtc/w1$b;

    iget-object v1, p0, Lorg/webrtc/w1$d;->b:Ljava/util/concurrent/Callable;

    invoke-interface {v1}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v0, Lorg/webrtc/w1$b;->a:Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 2
    iget-object v1, p0, Lorg/webrtc/w1$d;->c:Lorg/webrtc/w1$a;

    iput-object v0, v1, Lorg/webrtc/w1$a;->a:Ljava/lang/Exception;

    .line 3
    :goto_0
    iget-object v0, p0, Lorg/webrtc/w1$d;->d:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void
.end method
