.class public final Llive/hms/video/media/tracks/j$e;
.super Ljava/lang/Object;
.source "HMSVideoCapturer.kt"

# interfaces
.implements Lorg/webrtc/g0$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/media/tracks/j;->f(Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/d;

.field final synthetic b:Lkotlinx/coroutines/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/w<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Llive/hms/video/e/d;Lkotlinx/coroutines/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/d;",
            "Lkotlinx/coroutines/w<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/media/tracks/j$e;->a:Llive/hms/video/e/d;

    iput-object p2, p0, Llive/hms/video/media/tracks/j$e;->b:Lkotlinx/coroutines/w;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 1

    .line 1
    iget-object p1, p0, Llive/hms/video/media/tracks/j$e;->a:Llive/hms/video/e/d;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Llive/hms/video/e/d;->onSuccess()V

    .line 2
    :goto_0
    iget-object p1, p0, Llive/hms/video/media/tracks/j$e;->b:Lkotlinx/coroutines/w;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    return-void
.end method

.method public b(Ljava/lang/String;)V
    .locals 8

    const-string v0, "errorDescription"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/j$e;->a:Llive/hms/video/e/d;

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget-object v1, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 3
    sget-object v2, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xc

    const/4 v7, 0x0

    move-object v3, p1

    .line 4
    invoke-static/range {v1 .. v7}, Llive/hms/video/error/ErrorFactory$c;->f(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v1

    .line 5
    invoke-interface {v0, v1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 6
    :goto_0
    iget-object v0, p0, Llive/hms/video/media/tracks/j$e;->b:Lkotlinx/coroutines/w;

    invoke-interface {v0, p1}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    return-void
.end method
