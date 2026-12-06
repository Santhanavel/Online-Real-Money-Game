.class public final Lcom/reactnativehmssdk/f$t;
.super Ljava/lang/Object;
.source "HMSRNSDK.kt"

# interfaces
.implements Llive/hms/video/e/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativehmssdk/f;->V(Lcom/facebook/react/bridge/Promise;)V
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

    iput-object p1, p0, Lcom/reactnativehmssdk/f$t;->a:Lcom/reactnativehmssdk/f;

    iput-object p2, p0, Lcom/reactnativehmssdk/f$t;->b:Lcom/facebook/react/bridge/Promise;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(Llive/hms/video/error/HMSException;)V
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f$t;->a:Lcom/reactnativehmssdk/f;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/reactnativehmssdk/f;->N(Lcom/facebook/react/bridge/Promise;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/f$t;->b:Lcom/facebook/react/bridge/Promise;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->b()I

    move-result v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    :goto_0
    iget-object v0, p0, Lcom/reactnativehmssdk/f$t;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->c(Lcom/reactnativehmssdk/f;)Lcom/reactnativehmssdk/f;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    return-void
.end method

.method public onSuccess()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f$t;->a:Lcom/reactnativehmssdk/f;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/reactnativehmssdk/f;->N(Lcom/facebook/react/bridge/Promise;)V

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/f$t;->b:Lcom/facebook/react/bridge/Promise;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lcom/reactnativehmssdk/f$t;->a:Lcom/reactnativehmssdk/f;

    const/4 v3, 0x1

    invoke-static {v2, v1, v3, v1}, Lcom/reactnativehmssdk/f;->n(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/i;ILjava/lang/Object;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
