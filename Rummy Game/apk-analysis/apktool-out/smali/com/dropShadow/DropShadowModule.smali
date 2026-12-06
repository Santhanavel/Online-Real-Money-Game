.class public Lcom/dropShadow/DropShadowModule;
.super Lcom/facebook/react/uimanager/ViewGroupManager;
.source "DropShadowModule.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/ViewGroupManager<",
        "Lcom/dropShadow/b/a;",
        ">;"
    }
.end annotation


# instance fields
.field public imageListener:Lcom/dropShadow/c/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/ViewGroupManager;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic addView(Landroid/view/ViewGroup;Landroid/view/View;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/dropShadow/b/a;

    invoke-virtual {p0, p1, p2, p3}, Lcom/dropShadow/DropShadowModule;->addView(Lcom/dropShadow/b/a;Landroid/view/View;I)V

    return-void
.end method

.method public addView(Lcom/dropShadow/b/a;Landroid/view/View;I)V
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/dropShadow/DropShadowModule;->imageListener:Lcom/dropShadow/c/a;

    invoke-virtual {v0, p1, p2}, Lcom/dropShadow/c/a;->e(Lcom/dropShadow/b/a;Landroid/view/View;)V

    .line 3
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/uimanager/ViewGroupManager;->addView(Landroid/view/ViewGroup;Landroid/view/View;I)V

    return-void
.end method

.method protected bridge synthetic createViewInstance(Lcom/facebook/react/uimanager/g0;)Landroid/view/View;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/dropShadow/DropShadowModule;->createViewInstance(Lcom/facebook/react/uimanager/g0;)Lcom/dropShadow/b/a;

    move-result-object p1

    return-object p1
.end method

.method protected createViewInstance(Lcom/facebook/react/uimanager/g0;)Lcom/dropShadow/b/a;
    .locals 2

    .line 2
    new-instance v0, Lcom/dropShadow/b/a;

    invoke-direct {v0, p1}, Lcom/dropShadow/b/a;-><init>(Landroid/content/Context;)V

    .line 3
    iget-object v1, p0, Lcom/dropShadow/DropShadowModule;->imageListener:Lcom/dropShadow/c/a;

    if-nez v1, :cond_0

    new-instance v1, Lcom/dropShadow/c/a;

    invoke-direct {v1, p1}, Lcom/dropShadow/c/a;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    iput-object v1, p0, Lcom/dropShadow/DropShadowModule;->imageListener:Lcom/dropShadow/c/a;

    :cond_0
    return-object v0
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "DropShadow"

    return-object v0
.end method

.method public bridge synthetic onDropViewInstance(Landroid/view/View;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/dropShadow/b/a;

    invoke-virtual {p0, p1}, Lcom/dropShadow/DropShadowModule;->onDropViewInstance(Lcom/dropShadow/b/a;)V

    return-void
.end method

.method public onDropViewInstance(Lcom/dropShadow/b/a;)V
    .locals 0

    .line 2
    iget-object p1, p0, Lcom/dropShadow/DropShadowModule;->imageListener:Lcom/dropShadow/c/a;

    invoke-virtual {p1}, Lcom/dropShadow/c/a;->f()V

    return-void
.end method

.method public setShadowColor(Lcom/dropShadow/b/a;Ljava/lang/Integer;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "shadowColor"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/dropShadow/b/a;->setShadowColor(Ljava/lang/Integer;)V

    return-void
.end method

.method public setShadowOffset(Lcom/dropShadow/b/a;Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "shadowOffset"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/dropShadow/b/a;->setShadowOffset(Lcom/facebook/react/bridge/ReadableMap;)V

    return-void
.end method

.method public setShadowOpacity(Lcom/dropShadow/b/a;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "shadowOpacity"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/dropShadow/b/a;->setShadowOpacity(Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public setShadowRadius(Lcom/dropShadow/b/a;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "shadowRadius"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/dropShadow/b/a;->setShadowRadius(Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method
