.class Lcom/facebook/react/views/modal/ModalHostShadowNode;
.super Lcom/facebook/react/uimanager/i;
.source "ModalHostShadowNode.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/uimanager/i;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic addChildAt(Lcom/facebook/react/uimanager/w;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/react/uimanager/x;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/views/modal/ModalHostShadowNode;->addChildAt(Lcom/facebook/react/uimanager/x;I)V

    return-void
.end method

.method public addChildAt(Lcom/facebook/react/uimanager/x;I)V
    .locals 1

    .line 2
    invoke-super {p0, p1, p2}, Lcom/facebook/react/uimanager/x;->addChildAt(Lcom/facebook/react/uimanager/x;I)V

    .line 3
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/x;->getThemedContext()Lcom/facebook/react/uimanager/g0;

    move-result-object p2

    invoke-static {p2}, Lcom/facebook/react/views/modal/ModalHostHelper;->getModalHostSize(Landroid/content/Context;)Landroid/graphics/Point;

    move-result-object p2

    .line 4
    iget v0, p2, Landroid/graphics/Point;->x:I

    int-to-float v0, v0

    invoke-virtual {p1, v0}, Lcom/facebook/react/uimanager/x;->setStyleWidth(F)V

    .line 5
    iget p2, p2, Landroid/graphics/Point;->y:I

    int-to-float p2, p2

    invoke-virtual {p1, p2}, Lcom/facebook/react/uimanager/x;->setStyleHeight(F)V

    return-void
.end method
