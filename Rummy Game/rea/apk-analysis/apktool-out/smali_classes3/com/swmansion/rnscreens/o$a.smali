.class final Lcom/swmansion/rnscreens/o$a;
.super Ljava/lang/Object;
.source "ScreensShadowNode.kt"

# interfaces
.implements Lcom/facebook/react/uimanager/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/o;->onBeforeLayout(Lcom/facebook/react/uimanager/m;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/o;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/o;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/o$a;->a:Lcom/swmansion/rnscreens/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/facebook/react/uimanager/l;)V
    .locals 1

    const-string v0, "nativeViewHierarchyManager"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/o$a;->a:Lcom/swmansion/rnscreens/o;

    invoke-virtual {v0}, Lcom/facebook/react/uimanager/x;->getReactTag()I

    move-result v0

    invoke-virtual {p1, v0}, Lcom/facebook/react/uimanager/l;->w(I)Landroid/view/View;

    move-result-object p1

    .line 2
    instance-of v0, p1, Lcom/swmansion/rnscreens/f;

    if-eqz v0, :cond_0

    .line 3
    check-cast p1, Lcom/swmansion/rnscreens/f;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/f;->n()V

    :cond_0
    return-void
.end method
