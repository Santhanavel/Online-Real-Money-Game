.class public final Lcom/swmansion/rnscreens/r/e;
.super Lcom/facebook/react/uimanager/events/c;
.source "ScreenTransitionProgressEvent.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/react/uimanager/events/c<",
        "Lcom/swmansion/rnscreens/r/b;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:F

.field private final b:Z

.field private final c:Z

.field private final d:S


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(IFZZS)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/uimanager/events/c;-><init>(I)V

    iput p2, p0, Lcom/swmansion/rnscreens/r/e;->a:F

    iput-boolean p3, p0, Lcom/swmansion/rnscreens/r/e;->b:Z

    iput-boolean p4, p0, Lcom/swmansion/rnscreens/r/e;->c:Z

    iput-short p5, p0, Lcom/swmansion/rnscreens/r/e;->d:S

    return-void
.end method


# virtual methods
.method public dispatch(Lcom/facebook/react/uimanager/events/RCTEventEmitter;)V
    .locals 4

    const-string v0, "rctEventEmitter"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    .line 2
    iget v1, p0, Lcom/swmansion/rnscreens/r/e;->a:F

    float-to-double v1, v1

    const-string v3, "progress"

    invoke-interface {v0, v3, v1, v2}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    .line 3
    iget-boolean v1, p0, Lcom/swmansion/rnscreens/r/e;->b:Z

    const-string v2, "closing"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 4
    iget-boolean v1, p0, Lcom/swmansion/rnscreens/r/e;->c:Z

    const-string v2, "goingForward"

    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    .line 5
    invoke-virtual {p0}, Lcom/facebook/react/uimanager/events/c;->getViewTag()I

    move-result v1

    invoke-virtual {p0}, Lcom/swmansion/rnscreens/r/e;->getEventName()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1, v1, v2, v0}, Lcom/facebook/react/uimanager/events/RCTEventEmitter;->receiveEvent(ILjava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public getCoalescingKey()S
    .locals 1

    .line 1
    iget-short v0, p0, Lcom/swmansion/rnscreens/r/e;->d:S

    return v0
.end method

.method public getEventName()Ljava/lang/String;
    .locals 1

    const-string v0, "topTransitionProgress"

    return-object v0
.end method
