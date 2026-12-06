.class final Lcom/swmansion/rnscreens/a$b;
.super Ljava/lang/Object;
.source "CustomSearchView.kt"

# interfaces
.implements Landroidx/appcompat/widget/SearchView$k;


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

    iput-object p1, p0, Lcom/swmansion/rnscreens/a$b;->a:Lcom/swmansion/rnscreens/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/a$b;->a:Lcom/swmansion/rnscreens/a;

    invoke-static {v0}, Lcom/swmansion/rnscreens/a;->n0(Lcom/swmansion/rnscreens/a;)Landroidx/appcompat/widget/SearchView$k;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroidx/appcompat/widget/SearchView$k;->a()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/swmansion/rnscreens/a$b;->a:Lcom/swmansion/rnscreens/a;

    invoke-static {v1}, Lcom/swmansion/rnscreens/a;->m0(Lcom/swmansion/rnscreens/a;)Lcom/swmansion/rnscreens/d;

    move-result-object v1

    invoke-virtual {v1}, Lcom/swmansion/rnscreens/d;->c()V

    return v0
.end method
