.class Landroidx/transition/d$j;
.super Landroidx/transition/x;
.source "ChangeBounds.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/d;->m(Landroid/view/ViewGroup;Landroidx/transition/c0;Landroidx/transition/c0;)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field a:Z

.field final synthetic b:Landroid/view/ViewGroup;

.field final synthetic c:Landroidx/transition/d;


# direct methods
.method constructor <init>(Landroidx/transition/d;Landroid/view/ViewGroup;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/d$j;->c:Landroidx/transition/d;

    iput-object p2, p0, Landroidx/transition/d$j;->b:Landroid/view/ViewGroup;

    invoke-direct {p0}, Landroidx/transition/x;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Landroidx/transition/d$j;->a:Z

    return-void
.end method


# virtual methods
.method public b(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/transition/d$j;->b:Landroid/view/ViewGroup;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/transition/i0;->d(Landroid/view/ViewGroup;Z)V

    return-void
.end method

.method public c(Landroidx/transition/w;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Landroidx/transition/d$j;->a:Z

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Landroidx/transition/d$j;->b:Landroid/view/ViewGroup;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/transition/i0;->d(Landroid/view/ViewGroup;Z)V

    .line 3
    :cond_0
    invoke-virtual {p1, p0}, Landroidx/transition/w;->V(Landroidx/transition/w$f;)Landroidx/transition/w;

    return-void
.end method

.method public d(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/transition/d$j;->b:Landroid/view/ViewGroup;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/transition/i0;->d(Landroid/view/ViewGroup;Z)V

    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Landroidx/transition/d$j;->a:Z

    return-void
.end method

.method public e(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/transition/d$j;->b:Landroid/view/ViewGroup;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Landroidx/transition/i0;->d(Landroid/view/ViewGroup;Z)V

    return-void
.end method
