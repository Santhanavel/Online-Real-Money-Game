.class final Lcom/swmansion/rnscreens/a$a;
.super Ljava/lang/Object;
.source "CustomSearchView.kt"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/a;-><init>(Landroid/content/Context;Landroidx/fragment/app/Fragment;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/a;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/a;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/a$a;->a:Lcom/swmansion/rnscreens/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/a$a;->a:Lcom/swmansion/rnscreens/a;

    invoke-static {v0}, Lcom/swmansion/rnscreens/a;->o0(Lcom/swmansion/rnscreens/a;)Landroid/view/View$OnClickListener;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 2
    :cond_0
    iget-object p1, p0, Lcom/swmansion/rnscreens/a$a;->a:Lcom/swmansion/rnscreens/a;

    invoke-static {p1}, Lcom/swmansion/rnscreens/a;->m0(Lcom/swmansion/rnscreens/a;)Lcom/swmansion/rnscreens/d;

    move-result-object p1

    invoke-virtual {p1}, Lcom/swmansion/rnscreens/d;->b()V

    return-void
.end method
