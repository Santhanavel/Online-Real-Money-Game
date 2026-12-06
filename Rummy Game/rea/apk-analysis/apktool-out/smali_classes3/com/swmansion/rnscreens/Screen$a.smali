.class public final Lcom/swmansion/rnscreens/Screen$a;
.super Lcom/facebook/react/bridge/GuardedRunnable;
.source "Screen.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/Screen;->g(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/Screen;

.field final synthetic b:Lcom/facebook/react/bridge/ReactContext;

.field final synthetic c:I

.field final synthetic d:I


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/Screen;Lcom/facebook/react/bridge/ReactContext;IILcom/facebook/react/bridge/ReactContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReactContext;",
            "II",
            "Lcom/facebook/react/bridge/ReactContext;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/Screen$a;->a:Lcom/swmansion/rnscreens/Screen;

    iput-object p2, p0, Lcom/swmansion/rnscreens/Screen$a;->b:Lcom/facebook/react/bridge/ReactContext;

    iput p3, p0, Lcom/swmansion/rnscreens/Screen$a;->c:I

    iput p4, p0, Lcom/swmansion/rnscreens/Screen$a;->d:I

    invoke-direct {p0, p5}, Lcom/facebook/react/bridge/GuardedRunnable;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    return-void
.end method


# virtual methods
.method public runGuarded()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/Screen$a;->b:Lcom/facebook/react/bridge/ReactContext;

    .line 2
    const-class v1, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/uimanager/UIManagerModule;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/swmansion/rnscreens/Screen$a;->a:Lcom/swmansion/rnscreens/Screen;

    invoke-virtual {v1}, Landroid/view/ViewGroup;->getId()I

    move-result v1

    iget v2, p0, Lcom/swmansion/rnscreens/Screen$a;->c:I

    iget v3, p0, Lcom/swmansion/rnscreens/Screen$a;->d:I

    invoke-virtual {v0, v1, v2, v3}, Lcom/facebook/react/uimanager/UIManagerModule;->updateNodeSize(III)V

    :cond_0
    return-void
.end method
