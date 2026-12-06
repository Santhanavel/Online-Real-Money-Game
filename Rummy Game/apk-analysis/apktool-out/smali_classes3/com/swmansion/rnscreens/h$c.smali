.class final Lcom/swmansion/rnscreens/h$c;
.super Ljava/lang/Object;
.source "ScreenStack.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/h;->m()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/j;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/j;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/h$c;->a:Lcom/swmansion/rnscreens/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/h$c;->a:Lcom/swmansion/rnscreens/j;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/ViewGroup;->bringToFront()V

    :cond_0
    return-void
.end method
