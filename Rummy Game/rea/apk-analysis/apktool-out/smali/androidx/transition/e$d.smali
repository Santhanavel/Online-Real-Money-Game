.class Landroidx/transition/e$d;
.super Landroidx/transition/x;
.source "ChangeTransform.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/transition/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field private a:Landroid/view/View;

.field private b:Landroidx/transition/i;


# direct methods
.method constructor <init>(Landroid/view/View;Landroidx/transition/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/transition/x;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/transition/e$d;->a:Landroid/view/View;

    .line 3
    iput-object p2, p0, Landroidx/transition/e$d;->b:Landroidx/transition/i;

    return-void
.end method


# virtual methods
.method public b(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/transition/e$d;->b:Landroidx/transition/i;

    const/4 v0, 0x4

    invoke-interface {p1, v0}, Landroidx/transition/i;->setVisibility(I)V

    return-void
.end method

.method public c(Landroidx/transition/w;)V
    .locals 2

    .line 1
    invoke-virtual {p1, p0}, Landroidx/transition/w;->V(Landroidx/transition/w$f;)Landroidx/transition/w;

    .line 2
    iget-object p1, p0, Landroidx/transition/e$d;->a:Landroid/view/View;

    invoke-static {p1}, Landroidx/transition/m;->b(Landroid/view/View;)V

    .line 3
    iget-object p1, p0, Landroidx/transition/e$d;->a:Landroid/view/View;

    sget v0, Landroidx/transition/R$id;->transition_transform:I

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 4
    iget-object p1, p0, Landroidx/transition/e$d;->a:Landroid/view/View;

    sget v0, Landroidx/transition/R$id;->parent_matrix:I

    invoke-virtual {p1, v0, v1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    return-void
.end method

.method public e(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/transition/e$d;->b:Landroidx/transition/i;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Landroidx/transition/i;->setVisibility(I)V

    return-void
.end method
