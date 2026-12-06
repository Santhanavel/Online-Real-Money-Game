.class public abstract Lcom/facebook/react/n;
.super Ljava/lang/Object;
.source "ReactNativeHost.java"


# instance fields
.field private final mApplication:Landroid/app/Application;

.field private mReactInstanceManager:Lcom/facebook/react/k;


# direct methods
.method protected constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/react/n;->mApplication:Landroid/app/Application;

    return-void
.end method


# virtual methods
.method public clear()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/n;->mReactInstanceManager:Lcom/facebook/react/k;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/facebook/react/k;->v()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/facebook/react/n;->mReactInstanceManager:Lcom/facebook/react/k;

    :cond_0
    return-void
.end method

.method protected createReactInstanceManager()Lcom/facebook/react/k;
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->BUILD_REACT_INSTANCE_MANAGER_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 2
    invoke-static {}, Lcom/facebook/react/k;->p()Lcom/facebook/react/l;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/n;->mApplication:Landroid/app/Application;

    .line 3
    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->d(Landroid/app/Application;)Lcom/facebook/react/l;

    .line 4
    invoke-virtual {p0}, Lcom/facebook/react/n;->getJSMainModuleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->j(Ljava/lang/String;)Lcom/facebook/react/l;

    .line 5
    invoke-virtual {p0}, Lcom/facebook/react/n;->getUseDeveloperSupport()Z

    move-result v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->o(Z)Lcom/facebook/react/l;

    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/n;->getRedBoxHandler()Lcom/facebook/react/devsupport/g;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->m(Lcom/facebook/react/devsupport/g;)Lcom/facebook/react/l;

    .line 7
    invoke-virtual {p0}, Lcom/facebook/react/n;->getJavaScriptExecutorFactory()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->k(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;)Lcom/facebook/react/l;

    .line 8
    invoke-virtual {p0}, Lcom/facebook/react/n;->getUIImplementationProvider()Lcom/facebook/react/uimanager/l0;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->n(Lcom/facebook/react/uimanager/l0;)Lcom/facebook/react/l;

    .line 9
    invoke-virtual {p0}, Lcom/facebook/react/n;->getJSIModulePackage()Lcom/facebook/react/bridge/JSIModulePackage;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->i(Lcom/facebook/react/bridge/JSIModulePackage;)Lcom/facebook/react/l;

    sget-object v1, Lcom/facebook/react/common/LifecycleState;->BEFORE_CREATE:Lcom/facebook/react/common/LifecycleState;

    .line 10
    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->f(Lcom/facebook/react/common/LifecycleState;)Lcom/facebook/react/l;

    .line 11
    invoke-virtual {p0}, Lcom/facebook/react/n;->getReactPackageTurboModuleManagerDelegateBuilder()Lcom/facebook/react/r$a;

    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->l(Lcom/facebook/react/r$a;)Lcom/facebook/react/l;

    .line 13
    invoke-virtual {p0}, Lcom/facebook/react/n;->getPackages()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/o;

    .line 14
    invoke-virtual {v0, v2}, Lcom/facebook/react/l;->a(Lcom/facebook/react/o;)Lcom/facebook/react/l;

    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/n;->getJSBundleFile()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 16
    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->g(Ljava/lang/String;)Lcom/facebook/react/l;

    goto :goto_1

    .line 17
    :cond_1
    invoke-virtual {p0}, Lcom/facebook/react/n;->getBundleAssetName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/facebook/react/l;->e(Ljava/lang/String;)Lcom/facebook/react/l;

    .line 18
    :goto_1
    invoke-virtual {v0}, Lcom/facebook/react/l;->b()Lcom/facebook/react/k;

    move-result-object v0

    .line 19
    sget-object v1, Lcom/facebook/react/bridge/ReactMarkerConstants;->BUILD_REACT_INSTANCE_MANAGER_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v1}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    return-object v0
.end method

.method protected final getApplication()Landroid/app/Application;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/n;->mApplication:Landroid/app/Application;

    return-object v0
.end method

.method protected getBundleAssetName()Ljava/lang/String;
    .locals 1

    const-string v0, "index.android.bundle"

    return-object v0
.end method

.method protected abstract getJSBundleFile()Ljava/lang/String;
.end method

.method protected getJSIModulePackage()Lcom/facebook/react/bridge/JSIModulePackage;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected abstract getJSMainModuleName()Ljava/lang/String;
.end method

.method protected getJavaScriptExecutorFactory()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected abstract getPackages()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/facebook/react/o;",
            ">;"
        }
    .end annotation
.end method

.method public getReactInstanceManager()Lcom/facebook/react/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/n;->mReactInstanceManager:Lcom/facebook/react/k;

    if-nez v0, :cond_0

    .line 2
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->GET_REACT_INSTANCE_MANAGER_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/n;->createReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/react/n;->mReactInstanceManager:Lcom/facebook/react/k;

    .line 4
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->GET_REACT_INSTANCE_MANAGER_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/n;->mReactInstanceManager:Lcom/facebook/react/k;

    return-object v0
.end method

.method protected getReactPackageTurboModuleManagerDelegateBuilder()Lcom/facebook/react/r$a;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected getRedBoxHandler()Lcom/facebook/react/devsupport/g;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method protected getUIImplementationProvider()Lcom/facebook/react/uimanager/l0;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/uimanager/l0;

    invoke-direct {v0}, Lcom/facebook/react/uimanager/l0;-><init>()V

    return-object v0
.end method

.method public abstract getUseDeveloperSupport()Z
.end method

.method public hasInstance()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/n;->mReactInstanceManager:Lcom/facebook/react/k;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
