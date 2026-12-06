.class Lcom/horcrux/svg/RenderableViewManager$MarkerManager;
.super Lcom/horcrux/svg/RenderableViewManager$GroupViewManager;
.source "RenderableViewManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/horcrux/svg/RenderableViewManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "MarkerManager"
.end annotation


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/horcrux/svg/RenderableViewManager$SVGClass;->RNSVGMarker:Lcom/horcrux/svg/RenderableViewManager$SVGClass;

    invoke-direct {p0, v0}, Lcom/horcrux/svg/RenderableViewManager$GroupViewManager;-><init>(Lcom/horcrux/svg/RenderableViewManager$SVGClass;)V

    return-void
.end method


# virtual methods
.method public setAlign(Lcom/horcrux/svg/n;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "align"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setAlign(Ljava/lang/String;)V

    return-void
.end method

.method public setMarkerHeight(Lcom/horcrux/svg/n;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "markerHeight"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setMarkerHeight(Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public setMarkerUnits(Lcom/horcrux/svg/n;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "markerUnits"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setMarkerUnits(Ljava/lang/String;)V

    return-void
.end method

.method public setMarkerWidth(Lcom/horcrux/svg/n;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "markerWidth"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setMarkerWidth(Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public setMeetOrSlice(Lcom/horcrux/svg/n;I)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "meetOrSlice"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setMeetOrSlice(I)V

    return-void
.end method

.method public setMinX(Lcom/horcrux/svg/n;F)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "minX"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setMinX(F)V

    return-void
.end method

.method public setMinY(Lcom/horcrux/svg/n;F)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "minY"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setMinY(F)V

    return-void
.end method

.method public setOrient(Lcom/horcrux/svg/n;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "orient"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setOrient(Ljava/lang/String;)V

    return-void
.end method

.method public setRefX(Lcom/horcrux/svg/n;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "refX"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setRefX(Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public setRefY(Lcom/horcrux/svg/n;Lcom/facebook/react/bridge/Dynamic;)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "refY"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setRefY(Lcom/facebook/react/bridge/Dynamic;)V

    return-void
.end method

.method public setVbHeight(Lcom/horcrux/svg/n;F)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "vbHeight"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setVbHeight(F)V

    return-void
.end method

.method public setVbWidth(Lcom/horcrux/svg/n;F)V
    .locals 0
    .annotation runtime Lcom/facebook/react/uimanager/b1/a;
        name = "vbWidth"
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lcom/horcrux/svg/n;->setVbWidth(F)V

    return-void
.end method
