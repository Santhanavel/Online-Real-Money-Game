.class final Lcom/swmansion/rnscreens/l$a;
.super Ljava/lang/Object;
.source "ScreenStackHeaderConfig.kt"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/l;-><init>(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/l;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/l;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/l$a;->a:Lcom/swmansion/rnscreens/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/swmansion/rnscreens/l$a;->a:Lcom/swmansion/rnscreens/l;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/l;->getScreenFragment()Lcom/swmansion/rnscreens/j;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/l$a;->a:Lcom/swmansion/rnscreens/l;

    invoke-static {v0}, Lcom/swmansion/rnscreens/l;->a(Lcom/swmansion/rnscreens/l;)Lcom/swmansion/rnscreens/h;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Lcom/swmansion/rnscreens/h;->getRootScreen()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    move-result-object p1

    .line 5
    instance-of v0, p1, Lcom/swmansion/rnscreens/j;

    if-eqz v0, :cond_3

    .line 6
    check-cast p1, Lcom/swmansion/rnscreens/j;

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getNativeBackButtonDismissalEnabled()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/j;->C()V

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->j()V

    goto :goto_0

    .line 9
    :cond_1
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->r()Lcom/swmansion/rnscreens/Screen;

    move-result-object v0

    invoke-virtual {v0}, Lcom/swmansion/rnscreens/Screen;->getNativeBackButtonDismissalEnabled()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 10
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/j;->C()V

    goto :goto_0

    .line 11
    :cond_2
    invoke-virtual {p1}, Lcom/swmansion/rnscreens/ScreenFragment;->j()V

    :cond_3
    :goto_0
    return-void
.end method
