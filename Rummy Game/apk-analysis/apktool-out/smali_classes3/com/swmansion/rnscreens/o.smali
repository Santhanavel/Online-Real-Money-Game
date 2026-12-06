.class public final Lcom/swmansion/rnscreens/o;
.super Lcom/facebook/react/uimanager/i;
.source "ScreensShadowNode.kt"


# instance fields
.field private a:Lcom/facebook/react/bridge/ReactContext;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 1

    const-string v0, "mContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/i;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/o;->a:Lcom/facebook/react/bridge/ReactContext;

    return-void
.end method


# virtual methods
.method public onBeforeLayout(Lcom/facebook/react/uimanager/m;)V
    .locals 1

    const-string v0, "nativeViewHierarchyOptimizer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/react/uimanager/x;->onBeforeLayout(Lcom/facebook/react/uimanager/m;)V

    .line 2
    iget-object p1, p0, Lcom/swmansion/rnscreens/o;->a:Lcom/facebook/react/bridge/ReactContext;

    const-class v0, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz p1, :cond_0

    new-instance v0, Lcom/swmansion/rnscreens/o$a;

    invoke-direct {v0, p0}, Lcom/swmansion/rnscreens/o$a;-><init>(Lcom/swmansion/rnscreens/o;)V

    invoke-virtual {p1, v0}, Lcom/facebook/react/uimanager/UIManagerModule;->addUIBlock(Lcom/facebook/react/uimanager/j0;)V

    :cond_0
    return-void
.end method
