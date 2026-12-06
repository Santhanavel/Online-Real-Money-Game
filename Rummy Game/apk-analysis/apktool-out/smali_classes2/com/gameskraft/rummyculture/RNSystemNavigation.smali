.class public Lcom/gameskraft/rummyculture/RNSystemNavigation;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "RNSystemNavigation.java"


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/gameskraft/rummyculture/RNSystemNavigation;->context:Landroid/content/Context;

    .line 3
    iput-object p1, p0, Lcom/gameskraft/rummyculture/RNSystemNavigation;->context:Landroid/content/Context;

    return-void
.end method

.method private setSystemUIFlags(ILcom/facebook/react/bridge/Promise;)V
    .locals 1

    .line 1
    :try_start_0
    new-instance v0, Lcom/gameskraft/rummyculture/a;

    invoke-direct {v0, p0, p2, p1}, Lcom/gameskraft/rummyculture/a;-><init>(Lcom/gameskraft/rummyculture/RNSystemNavigation;Lcom/facebook/react/bridge/Promise;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    const-string p1, "true"

    .line 2
    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/facebook/react/uimanager/IllegalViewOperationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 3
    invoke-virtual {p1}, Ljava/lang/RuntimeException;->printStackTrace()V

    const-string p1, "Error: "

    const-string v0, "false"

    .line 4
    invoke-interface {p2, p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public synthetic a(Lcom/facebook/react/bridge/Promise;I)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    .line 3
    invoke-virtual {p1, p2}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void

    :cond_1
    :goto_0
    const-string p2, "Error: "

    const-string v0, "false"

    .line 4
    invoke-interface {p1, p2, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNSystemNavigation"

    return-object v0
.end method

.method public navigationHide(Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const/16 v0, 0x1202

    .line 1
    invoke-direct {p0, v0, p1}, Lcom/gameskraft/rummyculture/RNSystemNavigation;->setSystemUIFlags(ILcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public navigationShow(Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0, p1}, Lcom/gameskraft/rummyculture/RNSystemNavigation;->setSystemUIFlags(ILcom/facebook/react/bridge/Promise;)V

    return-void
.end method
