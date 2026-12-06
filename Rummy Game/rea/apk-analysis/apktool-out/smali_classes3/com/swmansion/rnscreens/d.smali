.class public final Lcom/swmansion/rnscreens/d;
.super Ljava/lang/Object;
.source "FragmentBackPressOverrider.kt"


# instance fields
.field private a:Z

.field private b:Z

.field private final c:Landroidx/fragment/app/Fragment;

.field private final d:Landroidx/activity/b;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/Fragment;Landroidx/activity/b;)V
    .locals 1

    const-string v0, "fragment"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mOnBackPressedCallback"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/swmansion/rnscreens/d;->c:Landroidx/fragment/app/Fragment;

    iput-object p2, p0, Lcom/swmansion/rnscreens/d;->d:Landroidx/activity/b;

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/d;->b:Z

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/d;->b:Z

    return v0
.end method

.method public final b()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/d;->a:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lcom/swmansion/rnscreens/d;->b:Z

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->c:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()Landroidx/activity/OnBackPressedDispatcher;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/swmansion/rnscreens/d;->c:Landroidx/fragment/app/Fragment;

    .line 4
    iget-object v2, p0, Lcom/swmansion/rnscreens/d;->d:Landroidx/activity/b;

    .line 5
    invoke-virtual {v0, v1, v2}, Landroidx/activity/OnBackPressedDispatcher;->a(Landroidx/lifecycle/l;Landroidx/activity/b;)V

    :cond_0
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/d;->a:Z

    :cond_1
    return-void
.end method

.method public final c()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/swmansion/rnscreens/d;->a:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/swmansion/rnscreens/d;->d:Landroidx/activity/b;

    invoke-virtual {v0}, Landroidx/activity/b;->d()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/swmansion/rnscreens/d;->a:Z

    :cond_0
    return-void
.end method

.method public final d(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/swmansion/rnscreens/d;->b:Z

    return-void
.end method
