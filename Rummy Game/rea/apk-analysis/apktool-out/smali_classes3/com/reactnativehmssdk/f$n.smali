.class public final Lcom/reactnativehmssdk/f$n;
.super Ljava/lang/Object;
.source "HMSRNSDK.kt"

# interfaces
.implements Llive/hms/video/e/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativehmssdk/f;->H(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/reactnativehmssdk/f;

.field final synthetic b:Lcom/facebook/react/bridge/Promise;


# direct methods
.method constructor <init>(Lcom/reactnativehmssdk/f;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    iput-object p1, p0, Lcom/reactnativehmssdk/f$n;->a:Lcom/reactnativehmssdk/f;

    iput-object p2, p0, Lcom/reactnativehmssdk/f$n;->b:Lcom/facebook/react/bridge/Promise;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(Llive/hms/video/error/HMSException;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f$n;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->c(Lcom/reactnativehmssdk/f;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/f$n;->b:Lcom/facebook/react/bridge/Promise;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->b()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public l(Llive/hms/video/sdk/models/i;)V
    .locals 2

    const-string v0, "hmsMessage"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f$n;->b:Lcom/facebook/react/bridge/Promise;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/reactnativehmssdk/f$n;->a:Lcom/reactnativehmssdk/f;

    invoke-virtual {v1, p1}, Lcom/reactnativehmssdk/f;->m(Llive/hms/video/sdk/models/i;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p1

    invoke-interface {v0, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
