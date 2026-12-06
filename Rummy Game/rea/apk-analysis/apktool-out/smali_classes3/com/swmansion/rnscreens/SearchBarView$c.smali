.class final Lcom/swmansion/rnscreens/SearchBarView$c;
.super Ljava/lang/Object;
.source "SearchBarView.kt"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/SearchBarView;->setSearchViewListeners(Landroidx/appcompat/widget/SearchView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/SearchBarView;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/SearchBarView;)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView$c;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onFocusChange(Landroid/view/View;Z)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView$c;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-static {p1, p2}, Lcom/swmansion/rnscreens/SearchBarView;->d(Lcom/swmansion/rnscreens/SearchBarView;Z)V

    return-void
.end method
