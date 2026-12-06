.class Landroidx/appcompat/app/f$j$a;
.super Landroidx/core/view/d0;
.source "AppCompatDelegateImpl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/appcompat/app/f$j;->a(Landroidx/appcompat/d/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/appcompat/app/f$j;


# direct methods
.method constructor <init>(Landroidx/appcompat/app/f$j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/app/f$j$a;->a:Landroidx/appcompat/app/f$j;

    invoke-direct {p0}, Landroidx/core/view/d0;-><init>()V

    return-void
.end method


# virtual methods
.method public b(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/appcompat/app/f$j$a;->a:Landroidx/appcompat/app/f$j;

    iget-object p1, p1, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object p1, p1, Landroidx/appcompat/app/f;->p:Landroidx/appcompat/widget/ActionBarContextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 2
    iget-object p1, p0, Landroidx/appcompat/app/f$j$a;->a:Landroidx/appcompat/app/f$j;

    iget-object p1, p1, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object v0, p1, Landroidx/appcompat/app/f;->q:Landroid/widget/PopupWindow;

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p1, Landroidx/appcompat/app/f;->p:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    instance-of p1, p1, Landroid/view/View;

    if-eqz p1, :cond_1

    .line 5
    iget-object p1, p0, Landroidx/appcompat/app/f$j$a;->a:Landroidx/appcompat/app/f$j;

    iget-object p1, p1, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object p1, p1, Landroidx/appcompat/app/f;->p:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getParent()Landroid/view/ViewParent;

    move-result-object p1

    check-cast p1, Landroid/view/View;

    invoke-static {p1}, Landroidx/core/view/w;->m0(Landroid/view/View;)V

    .line 6
    :cond_1
    :goto_0
    iget-object p1, p0, Landroidx/appcompat/app/f$j$a;->a:Landroidx/appcompat/app/f$j;

    iget-object p1, p1, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object p1, p1, Landroidx/appcompat/app/f;->p:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-virtual {p1}, Landroidx/appcompat/widget/ActionBarContextView;->k()V

    .line 7
    iget-object p1, p0, Landroidx/appcompat/app/f$j$a;->a:Landroidx/appcompat/app/f$j;

    iget-object p1, p1, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object p1, p1, Landroidx/appcompat/app/f;->s:Landroidx/core/view/b0;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/core/view/b0;->f(Landroidx/core/view/c0;)Landroidx/core/view/b0;

    .line 8
    iget-object p1, p0, Landroidx/appcompat/app/f$j$a;->a:Landroidx/appcompat/app/f$j;

    iget-object p1, p1, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iput-object v0, p1, Landroidx/appcompat/app/f;->s:Landroidx/core/view/b0;

    .line 9
    iget-object p1, p1, Landroidx/appcompat/app/f;->v:Landroid/view/ViewGroup;

    invoke-static {p1}, Landroidx/core/view/w;->m0(Landroid/view/View;)V

    return-void
.end method
