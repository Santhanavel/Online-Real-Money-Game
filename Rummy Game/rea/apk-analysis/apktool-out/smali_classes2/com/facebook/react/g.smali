.class public Lcom/facebook/react/g;
.super Ljava/lang/Object;
.source "ReactActivityDelegate.java"


# instance fields
.field private final mActivity:Landroid/app/Activity;

.field private final mMainComponentName:Ljava/lang/String;

.field private mPermissionListener:Lcom/facebook/react/modules/core/f;

.field private mPermissionsCallback:Lcom/facebook/react/bridge/Callback;

.field private mReactDelegate:Lcom/facebook/react/j;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/react/g;->mActivity:Landroid/app/Activity;

    .line 3
    iput-object p2, p0, Lcom/facebook/react/g;->mMainComponentName:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/ReactActivity;Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/facebook/react/g;->mActivity:Landroid/app/Activity;

    .line 6
    iput-object p2, p0, Lcom/facebook/react/g;->mMainComponentName:Ljava/lang/String;

    return-void
.end method

.method static synthetic access$000(Lcom/facebook/react/g;)Lcom/facebook/react/modules/core/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/g;->mPermissionListener:Lcom/facebook/react/modules/core/f;

    return-object p0
.end method

.method static synthetic access$002(Lcom/facebook/react/g;Lcom/facebook/react/modules/core/f;)Lcom/facebook/react/modules/core/f;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/g;->mPermissionListener:Lcom/facebook/react/modules/core/f;

    return-object p1
.end method


# virtual methods
.method protected createRootView()Lcom/facebook/react/s;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/react/s;

    invoke-virtual {p0}, Lcom/facebook/react/g;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/react/s;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method protected getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mActivity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    return-object v0
.end method

.method protected getLaunchOptions()Landroid/os/Bundle;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getMainComponentName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mMainComponentName:Ljava/lang/String;

    return-object v0
.end method

.method protected getPlainActivity()Landroid/app/Activity;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/g;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    return-object v0
.end method

.method public getReactInstanceManager()Lcom/facebook/react/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0}, Lcom/facebook/react/j;->b()Lcom/facebook/react/k;

    move-result-object v0

    return-object v0
.end method

.method protected getReactNativeHost()Lcom/facebook/react/n;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/g;->getPlainActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/i;

    invoke-interface {v0}, Lcom/facebook/react/i;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    return-object v0
.end method

.method protected loadApp(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0, p1}, Lcom/facebook/react/j;->e(Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/g;->getPlainActivity()Landroid/app/Activity;

    move-result-object p1

    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0}, Lcom/facebook/react/j;->d()Lcom/facebook/react/s;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    const/4 v1, 0x1

    invoke-virtual {v0, p1, p2, p3, v1}, Lcom/facebook/react/j;->f(IILandroid/content/Intent;Z)V

    return-void
.end method

.method public onBackPressed()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0}, Lcom/facebook/react/j;->g()Z

    move-result v0

    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/g;->getMainComponentName()Ljava/lang/String;

    move-result-object p1

    .line 2
    new-instance v6, Lcom/facebook/react/g$a;

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/g;->getPlainActivity()Landroid/app/Activity;

    move-result-object v2

    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v3

    invoke-virtual {p0}, Lcom/facebook/react/g;->getLaunchOptions()Landroid/os/Bundle;

    move-result-object v5

    move-object v0, v6

    move-object v1, p0

    move-object v4, p1

    invoke-direct/range {v0 .. v5}, Lcom/facebook/react/g$a;-><init>(Lcom/facebook/react/g;Landroid/app/Activity;Lcom/facebook/react/n;Ljava/lang/String;Landroid/os/Bundle;)V

    iput-object v6, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    .line 4
    iget-object v0, p0, Lcom/facebook/react/g;->mMainComponentName:Ljava/lang/String;

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p0, p1}, Lcom/facebook/react/g;->loadApp(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method protected onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0}, Lcom/facebook/react/j;->h()V

    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getUseDeveloperSupport()Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x5a

    if-ne p1, v0, :cond_0

    .line 3
    invoke-virtual {p2}, Landroid/view/KeyEvent;->startTracking()V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public onKeyLongPress(ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object p2

    invoke-virtual {p2}, Lcom/facebook/react/n;->hasInstance()Z

    move-result p2

    if-eqz p2, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object p2

    invoke-virtual {p2}, Lcom/facebook/react/n;->getUseDeveloperSupport()Z

    move-result p2

    if-eqz p2, :cond_0

    const/16 p2, 0x5a

    if-ne p1, p2, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/k;->e0()V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0, p1, p2}, Lcom/facebook/react/j;->k(ILandroid/view/KeyEvent;)Z

    move-result p1

    return p1
.end method

.method public onNewIntent(Landroid/content/Intent;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/facebook/react/k;->T(Landroid/content/Intent;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method protected onPause()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0}, Lcom/facebook/react/j;->i()V

    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/g$b;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/facebook/react/g$b;-><init>(Lcom/facebook/react/g;I[Ljava/lang/String;[I)V

    iput-object v0, p0, Lcom/facebook/react/g;->mPermissionsCallback:Lcom/facebook/react/bridge/Callback;

    return-void
.end method

.method protected onResume()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g;->mReactDelegate:Lcom/facebook/react/j;

    invoke-virtual {v0}, Lcom/facebook/react/j;->j()V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/g;->mPermissionsCallback:Lcom/facebook/react/bridge/Callback;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    .line 3
    invoke-interface {v0, v1}, Lcom/facebook/react/bridge/Callback;->invoke([Ljava/lang/Object;)V

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/facebook/react/g;->mPermissionsCallback:Lcom/facebook/react/bridge/Callback;

    :cond_0
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/g;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/facebook/react/k;->U(Z)V

    :cond_0
    return-void
.end method

.method public requestPermissions([Ljava/lang/String;ILcom/facebook/react/modules/core/f;)V
    .locals 0
    .annotation build Landroid/annotation/TargetApi;
        value = 0x17
    .end annotation

    .line 1
    iput-object p3, p0, Lcom/facebook/react/g;->mPermissionListener:Lcom/facebook/react/modules/core/f;

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/g;->getPlainActivity()Landroid/app/Activity;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    return-void
.end method
