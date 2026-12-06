.class public Lcom/swmansion/rnscreens/b;
.super Landroidx/appcompat/widget/Toolbar;
.source "CustomToolbar.kt"


# instance fields
.field private final h0:Lcom/swmansion/rnscreens/l;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/swmansion/rnscreens/l;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Landroidx/appcompat/widget/Toolbar;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lcom/swmansion/rnscreens/b;->h0:Lcom/swmansion/rnscreens/l;

    return-void
.end method


# virtual methods
.method public final getConfig()Lcom/swmansion/rnscreens/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/swmansion/rnscreens/b;->h0:Lcom/swmansion/rnscreens/l;

    return-object v0
.end method
