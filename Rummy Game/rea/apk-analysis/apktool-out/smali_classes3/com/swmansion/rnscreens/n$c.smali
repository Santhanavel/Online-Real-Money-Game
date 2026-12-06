.class final Lcom/swmansion/rnscreens/n$c;
.super Ljava/lang/Object;
.source "ScreenWindowTraits.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/swmansion/rnscreens/n;->l(Lcom/swmansion/rnscreens/Screen;Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/view/Window;

.field final synthetic b:I


# direct methods
.method constructor <init>(Landroid/view/Window;I)V
    .locals 0

    iput-object p1, p0, Lcom/swmansion/rnscreens/n$c;->a:Landroid/view/Window;

    iput p2, p0, Lcom/swmansion/rnscreens/n$c;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    new-instance v0, Landroidx/core/view/h0;

    .line 2
    iget-object v1, p0, Lcom/swmansion/rnscreens/n$c;->a:Landroid/view/Window;

    const-string v2, "window"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroidx/core/view/h0;-><init>(Landroid/view/Window;Landroid/view/View;)V

    sget-object v1, Lcom/swmansion/rnscreens/n;->e:Lcom/swmansion/rnscreens/n;

    .line 3
    iget v2, p0, Lcom/swmansion/rnscreens/n$c;->b:I

    invoke-static {v1, v2}, Lcom/swmansion/rnscreens/n;->a(Lcom/swmansion/rnscreens/n;I)Z

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/core/view/h0;->b(Z)V

    return-void
.end method
