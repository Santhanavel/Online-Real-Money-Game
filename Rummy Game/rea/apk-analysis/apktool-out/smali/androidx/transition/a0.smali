.class public Landroidx/transition/a0;
.super Landroidx/transition/w;
.source "TransitionSet.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/transition/a0$b;
    }
.end annotation


# instance fields
.field private Y:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/transition/w;",
            ">;"
        }
    .end annotation
.end field

.field private Z:Z

.field a0:I

.field b0:Z

.field private c0:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/transition/w;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Landroidx/transition/a0;->Z:Z

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Landroidx/transition/a0;->b0:Z

    .line 5
    iput v0, p0, Landroidx/transition/a0;->c0:I

    return-void
.end method

.method private p0(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2
    iput-object p0, p1, Landroidx/transition/w;->r:Landroidx/transition/a0;

    return-void
.end method

.method private z0()V
    .locals 3

    .line 1
    new-instance v0, Landroidx/transition/a0$b;

    invoke-direct {v0, p0}, Landroidx/transition/a0$b;-><init>(Landroidx/transition/a0;)V

    .line 2
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    .line 3
    invoke-virtual {v2, v0}, Landroidx/transition/w;->a(Landroidx/transition/w$f;)Landroidx/transition/w;

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    iput v0, p0, Landroidx/transition/a0;->a0:I

    return-void
.end method


# virtual methods
.method public S(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->S(Landroid/view/View;)V

    .line 2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 3
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2, p1}, Landroidx/transition/w;->S(Landroid/view/View;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public bridge synthetic V(Landroidx/transition/w$f;)Landroidx/transition/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/a0;->s0(Landroidx/transition/w$f;)Landroidx/transition/a0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic W(Landroid/view/View;)Landroidx/transition/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/a0;->t0(Landroid/view/View;)Landroidx/transition/a0;

    move-result-object p1

    return-object p1
.end method

.method public X(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->X(Landroid/view/View;)V

    .line 2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 3
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2, p1}, Landroidx/transition/w;->X(Landroid/view/View;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method protected Z()V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Landroidx/transition/w;->h0()V

    .line 3
    invoke-virtual {p0}, Landroidx/transition/w;->o()V

    return-void

    .line 4
    :cond_0
    invoke-direct {p0}, Landroidx/transition/a0;->z0()V

    .line 5
    iget-boolean v0, p0, Landroidx/transition/a0;->Z:Z

    if-nez v0, :cond_2

    const/4 v0, 0x1

    .line 6
    :goto_0
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 7
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    add-int/lit8 v2, v0, -0x1

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/transition/w;

    .line 8
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    .line 9
    new-instance v3, Landroidx/transition/a0$a;

    invoke-direct {v3, p0, v2}, Landroidx/transition/a0$a;-><init>(Landroidx/transition/a0;Landroidx/transition/w;)V

    invoke-virtual {v1, v3}, Landroidx/transition/w;->a(Landroidx/transition/w$f;)Landroidx/transition/w;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 10
    :cond_1
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/transition/w;

    if-eqz v0, :cond_3

    .line 11
    invoke-virtual {v0}, Landroidx/transition/w;->Z()V

    goto :goto_2

    .line 12
    :cond_2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/transition/w;

    .line 13
    invoke-virtual {v1}, Landroidx/transition/w;->Z()V

    goto :goto_1

    :cond_3
    :goto_2
    return-void
.end method

.method public bridge synthetic a(Landroidx/transition/w$f;)Landroidx/transition/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/a0;->l0(Landroidx/transition/w$f;)Landroidx/transition/a0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Landroid/view/View;)Landroidx/transition/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/a0;->n0(Landroid/view/View;)Landroidx/transition/a0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b0(J)Landroidx/transition/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/transition/a0;->u0(J)Landroidx/transition/a0;

    return-object p0
.end method

.method public c0(Landroidx/transition/w$e;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->c0(Landroidx/transition/w$e;)V

    .line 2
    iget v0, p0, Landroidx/transition/a0;->c0:I

    or-int/lit8 v0, v0, 0x8

    iput v0, p0, Landroidx/transition/a0;->c0:I

    .line 3
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2, p1}, Landroidx/transition/w;->c0(Landroidx/transition/w$e;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method protected cancel()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroidx/transition/w;->cancel()V

    .line 2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 3
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2}, Landroidx/transition/w;->cancel()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Landroidx/transition/a0;->l()Landroidx/transition/w;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic d0(Landroid/animation/TimeInterpolator;)Landroidx/transition/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroidx/transition/a0;->v0(Landroid/animation/TimeInterpolator;)Landroidx/transition/a0;

    move-result-object p1

    return-object p1
.end method

.method public e0(Landroidx/transition/p;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->e0(Landroidx/transition/p;)V

    .line 2
    iget v0, p0, Landroidx/transition/a0;->c0:I

    or-int/lit8 v0, v0, 0x4

    iput v0, p0, Landroidx/transition/a0;->c0:I

    .line 3
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 4
    :goto_0
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 5
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/transition/w;

    invoke-virtual {v1, p1}, Landroidx/transition/w;->e0(Landroidx/transition/p;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public f(Landroidx/transition/c0;)V
    .locals 3

    .line 1
    iget-object v0, p1, Landroidx/transition/c0;->b:Landroid/view/View;

    invoke-virtual {p0, v0}, Landroidx/transition/w;->K(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/transition/w;

    .line 3
    iget-object v2, p1, Landroidx/transition/c0;->b:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroidx/transition/w;->K(Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v1, p1}, Landroidx/transition/w;->f(Landroidx/transition/c0;)V

    .line 5
    iget-object v2, p1, Landroidx/transition/c0;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method public f0(Landroidx/transition/z;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->f0(Landroidx/transition/z;)V

    .line 2
    iget v0, p0, Landroidx/transition/a0;->c0:I

    or-int/lit8 v0, v0, 0x2

    iput v0, p0, Landroidx/transition/a0;->c0:I

    .line 3
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2, p1}, Landroidx/transition/w;->f0(Landroidx/transition/z;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public bridge synthetic g0(J)Landroidx/transition/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/transition/a0;->x0(J)Landroidx/transition/a0;

    move-result-object p1

    return-object p1
.end method

.method h(Landroidx/transition/c0;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->h(Landroidx/transition/c0;)V

    .line 2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 3
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2, p1}, Landroidx/transition/w;->h(Landroidx/transition/c0;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public i(Landroidx/transition/c0;)V
    .locals 3

    .line 1
    iget-object v0, p1, Landroidx/transition/c0;->b:Landroid/view/View;

    invoke-virtual {p0, v0}, Landroidx/transition/w;->K(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/transition/w;

    .line 3
    iget-object v2, p1, Landroidx/transition/c0;->b:Landroid/view/View;

    invoke-virtual {v1, v2}, Landroidx/transition/w;->K(Landroid/view/View;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v1, p1}, Landroidx/transition/w;->i(Landroidx/transition/c0;)V

    .line 5
    iget-object v2, p1, Landroidx/transition/c0;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-void
.end method

.method k0(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->k0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    .line 2
    :goto_0
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    .line 3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/transition/w;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "  "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroidx/transition/w;->k0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public l()Landroidx/transition/w;
    .locals 4

    .line 1
    invoke-super {p0}, Landroidx/transition/w;->l()Landroidx/transition/w;

    move-result-object v0

    check-cast v0, Landroidx/transition/a0;

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    .line 3
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    .line 4
    iget-object v3, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/transition/w;

    invoke-virtual {v3}, Landroidx/transition/w;->l()Landroidx/transition/w;

    move-result-object v3

    invoke-direct {v0, v3}, Landroidx/transition/a0;->p0(Landroidx/transition/w;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public l0(Landroidx/transition/w$f;)Landroidx/transition/a0;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->a(Landroidx/transition/w$f;)Landroidx/transition/w;

    move-object p1, p0

    check-cast p1, Landroidx/transition/a0;

    return-object p1
.end method

.method protected n(Landroid/view/ViewGroup;Landroidx/transition/d0;Landroidx/transition/d0;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/view/ViewGroup;",
            "Landroidx/transition/d0;",
            "Landroidx/transition/d0;",
            "Ljava/util/ArrayList<",
            "Landroidx/transition/c0;",
            ">;",
            "Ljava/util/ArrayList<",
            "Landroidx/transition/c0;",
            ">;)V"
        }
    .end annotation

    move-object v0, p0

    .line 1
    invoke-virtual {p0}, Landroidx/transition/w;->z()J

    move-result-wide v1

    .line 2
    iget-object v3, v0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_3

    .line 3
    iget-object v5, v0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Landroidx/transition/w;

    const-wide/16 v7, 0x0

    cmp-long v5, v1, v7

    if-lez v5, :cond_2

    .line 4
    iget-boolean v5, v0, Landroidx/transition/a0;->Z:Z

    if-nez v5, :cond_0

    if-nez v4, :cond_2

    .line 5
    :cond_0
    invoke-virtual {v6}, Landroidx/transition/w;->z()J

    move-result-wide v9

    cmp-long v5, v9, v7

    if-lez v5, :cond_1

    add-long/2addr v9, v1

    .line 6
    invoke-virtual {v6, v9, v10}, Landroidx/transition/w;->g0(J)Landroidx/transition/w;

    goto :goto_1

    .line 7
    :cond_1
    invoke-virtual {v6, v1, v2}, Landroidx/transition/w;->g0(J)Landroidx/transition/w;

    :cond_2
    :goto_1
    move-object v7, p1

    move-object v8, p2

    move-object v9, p3

    move-object/from16 v10, p4

    move-object/from16 v11, p5

    .line 8
    invoke-virtual/range {v6 .. v11}, Landroidx/transition/w;->n(Landroid/view/ViewGroup;Landroidx/transition/d0;Landroidx/transition/d0;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method public n0(Landroid/view/View;)Landroidx/transition/a0;
    .locals 2

    const/4 v0, 0x0

    .line 1
    :goto_0
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 2
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/transition/w;

    invoke-virtual {v1, p1}, Landroidx/transition/w;->b(Landroid/view/View;)Landroidx/transition/w;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 3
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/w;->b(Landroid/view/View;)Landroidx/transition/w;

    move-object p1, p0

    check-cast p1, Landroidx/transition/a0;

    return-object p1
.end method

.method public o0(Landroidx/transition/w;)Landroidx/transition/a0;
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Landroidx/transition/a0;->p0(Landroidx/transition/w;)V

    .line 2
    iget-wide v0, p0, Landroidx/transition/w;->c:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-ltz v4, :cond_0

    .line 3
    invoke-virtual {p1, v0, v1}, Landroidx/transition/w;->b0(J)Landroidx/transition/w;

    .line 4
    :cond_0
    iget v0, p0, Landroidx/transition/a0;->c0:I

    and-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p0}, Landroidx/transition/w;->s()Landroid/animation/TimeInterpolator;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/transition/w;->d0(Landroid/animation/TimeInterpolator;)Landroidx/transition/w;

    .line 6
    :cond_1
    iget v0, p0, Landroidx/transition/a0;->c0:I

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_2

    .line 7
    invoke-virtual {p0}, Landroidx/transition/w;->x()Landroidx/transition/z;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/transition/w;->f0(Landroidx/transition/z;)V

    .line 8
    :cond_2
    iget v0, p0, Landroidx/transition/a0;->c0:I

    and-int/lit8 v0, v0, 0x4

    if-eqz v0, :cond_3

    .line 9
    invoke-virtual {p0}, Landroidx/transition/w;->v()Landroidx/transition/p;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/transition/w;->e0(Landroidx/transition/p;)V

    .line 10
    :cond_3
    iget v0, p0, Landroidx/transition/a0;->c0:I

    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_4

    .line 11
    invoke-virtual {p0}, Landroidx/transition/w;->r()Landroidx/transition/w$e;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroidx/transition/w;->c0(Landroidx/transition/w$e;)V

    :cond_4
    return-object p0
.end method

.method public q0(I)Landroidx/transition/w;
    .locals 1

    if-ltz p1, :cond_1

    .line 1
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lt p1, v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/transition/w;

    return-object p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public r0()I
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public s0(Landroidx/transition/w$f;)Landroidx/transition/a0;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroidx/transition/w;->V(Landroidx/transition/w$f;)Landroidx/transition/w;

    move-object p1, p0

    check-cast p1, Landroidx/transition/a0;

    return-object p1
.end method

.method public t0(Landroid/view/View;)Landroidx/transition/a0;
    .locals 2

    const/4 v0, 0x0

    .line 1
    :goto_0
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    .line 2
    iget-object v1, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/transition/w;

    invoke-virtual {v1, p1}, Landroidx/transition/w;->W(Landroid/view/View;)Landroidx/transition/w;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 3
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/w;->W(Landroid/view/View;)Landroidx/transition/w;

    move-object p1, p0

    check-cast p1, Landroidx/transition/a0;

    return-object p1
.end method

.method public u0(J)Landroidx/transition/a0;
    .locals 5

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/transition/w;->b0(J)Landroidx/transition/w;

    .line 2
    iget-wide v0, p0, Landroidx/transition/w;->c:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-ltz v4, :cond_0

    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2, p1, p2}, Landroidx/transition/w;->b0(J)Landroidx/transition/w;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object p0
.end method

.method public v0(Landroid/animation/TimeInterpolator;)Landroidx/transition/a0;
    .locals 3

    .line 1
    iget v0, p0, Landroidx/transition/a0;->c0:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Landroidx/transition/a0;->c0:I

    .line 2
    iget-object v0, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    .line 4
    iget-object v2, p0, Landroidx/transition/a0;->Y:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/transition/w;

    invoke-virtual {v2, p1}, Landroidx/transition/w;->d0(Landroid/animation/TimeInterpolator;)Landroidx/transition/w;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    .line 5
    :cond_0
    invoke-super {p0, p1}, Landroidx/transition/w;->d0(Landroid/animation/TimeInterpolator;)Landroidx/transition/w;

    move-object p1, p0

    check-cast p1, Landroidx/transition/a0;

    return-object p1
.end method

.method public w0(I)Landroidx/transition/a0;
    .locals 3

    const/4 v0, 0x1

    if-eqz p1, :cond_1

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    .line 1
    iput-boolean p1, p0, Landroidx/transition/a0;->Z:Z

    goto :goto_0

    .line 2
    :cond_0
    new-instance v0, Landroid/util/AndroidRuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Invalid parameter for TransitionSet ordering: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Landroid/util/AndroidRuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_1
    iput-boolean v0, p0, Landroidx/transition/a0;->Z:Z

    :goto_0
    return-object p0
.end method

.method public x0(J)Landroidx/transition/a0;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/transition/w;->g0(J)Landroidx/transition/w;

    move-object p1, p0

    check-cast p1, Landroidx/transition/a0;

    return-object p1
.end method
