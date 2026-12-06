.class Lcom/facebook/react/k$f$b;
.super Ljava/lang/Object;
.source "ReactInstanceManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/k$f;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field final synthetic b:Lcom/facebook/react/k$f;


# direct methods
.method constructor <init>(Lcom/facebook/react/k$f;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/k$f$b;->b:Lcom/facebook/react/k$f;

    iput-object p2, p0, Lcom/facebook/react/k$f$b;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/k$f$b;->b:Lcom/facebook/react/k$f;

    iget-object v0, v0, Lcom/facebook/react/k$f;->b:Lcom/facebook/react/k;

    iget-object v1, p0, Lcom/facebook/react/k$f$b;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-static {v0, v1}, Lcom/facebook/react/k;->h(Lcom/facebook/react/k;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "ReactNative"

    const-string v2, "ReactInstanceManager caught exception in setupReactContext"

    .line 2
    invoke-static {v1, v2, v0}, Lp1/b/d/d/a;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 3
    iget-object v1, p0, Lcom/facebook/react/k$f$b;->b:Lcom/facebook/react/k$f;

    iget-object v1, v1, Lcom/facebook/react/k$f;->b:Lcom/facebook/react/k;

    invoke-static {v1}, Lcom/facebook/react/k;->j(Lcom/facebook/react/k;)Lcom/facebook/react/devsupport/interfaces/d;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;->handleException(Ljava/lang/Exception;)V

    :goto_0
    return-void
.end method
