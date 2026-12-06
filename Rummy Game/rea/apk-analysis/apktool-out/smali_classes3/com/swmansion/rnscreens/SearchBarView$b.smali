.class public final Lcom/swmansion/rnscreens/SearchBarView$b;
.super Ljava/lang/Object;
.source "SearchBarView.kt"

# interfaces
.implements Landroidx/appcompat/widget/SearchView$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/SearchBarView;->setSearchViewListeners(Landroidx/appcompat/widget/SearchView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/swmansion/rnscreens/SearchBarView;


# direct methods
.method constructor <init>(Lcom/swmansion/rnscreens/SearchBarView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/swmansion/rnscreens/SearchBarView$b;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView$b;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/SearchBarView;->f(Lcom/swmansion/rnscreens/SearchBarView;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method public b(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/SearchBarView$b;->a:Lcom/swmansion/rnscreens/SearchBarView;

    invoke-static {v0, p1}, Lcom/swmansion/rnscreens/SearchBarView;->g(Lcom/swmansion/rnscreens/SearchBarView;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method
