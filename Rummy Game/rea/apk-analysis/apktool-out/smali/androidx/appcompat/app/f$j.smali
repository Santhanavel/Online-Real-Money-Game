.class Landroidx/appcompat/app/f$j;
.super Ljava/lang/Object;
.source "AppCompatDelegateImpl.java"

# interfaces
.implements Landroidx/appcompat/d/b$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/app/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "j"
.end annotation


# instance fields
.field private a:Landroidx/appcompat/d/b$a;

.field final synthetic b:Landroidx/appcompat/app/f;


# direct methods
.method public constructor <init>(Landroidx/appcompat/app/f;Landroidx/appcompat/d/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Landroidx/appcompat/app/f$j;->a:Landroidx/appcompat/d/b$a;

    return-void
.end method


# virtual methods
.method public a(Landroidx/appcompat/d/b;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/f$j;->a:Landroidx/appcompat/d/b$a;

    invoke-interface {v0, p1}, Landroidx/appcompat/d/b$a;->a(Landroidx/appcompat/d/b;)V

    .line 2
    iget-object p1, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object v0, p1, Landroidx/appcompat/app/f;->q:Landroid/widget/PopupWindow;

    if-eqz v0, :cond_0

    .line 3
    iget-object p1, p1, Landroidx/appcompat/app/f;->f:Landroid/view/Window;

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    iget-object v0, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object v0, v0, Landroidx/appcompat/app/f;->r:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    :cond_0
    iget-object p1, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object v0, p1, Landroidx/appcompat/app/f;->p:Landroidx/appcompat/widget/ActionBarContextView;

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {p1}, Landroidx/appcompat/app/f;->Z()V

    .line 6
    iget-object p1, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object v0, p1, Landroidx/appcompat/app/f;->p:Landroidx/appcompat/widget/ActionBarContextView;

    invoke-static {v0}, Landroidx/core/view/w;->c(Landroid/view/View;)Landroidx/core/view/b0;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/core/view/b0;->a(F)Landroidx/core/view/b0;

    iput-object v0, p1, Landroidx/appcompat/app/f;->s:Landroidx/core/view/b0;

    .line 7
    iget-object p1, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object p1, p1, Landroidx/appcompat/app/f;->s:Landroidx/core/view/b0;

    new-instance v0, Landroidx/appcompat/app/f$j$a;

    invoke-direct {v0, p0}, Landroidx/appcompat/app/f$j$a;-><init>(Landroidx/appcompat/app/f$j;)V

    invoke-virtual {p1, v0}, Landroidx/core/view/b0;->f(Landroidx/core/view/c0;)Landroidx/core/view/b0;

    .line 8
    :cond_1
    iget-object p1, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object v0, p1, Landroidx/appcompat/app/f;->h:Landroidx/appcompat/app/d;

    if-eqz v0, :cond_2

    .line 9
    iget-object p1, p1, Landroidx/appcompat/app/f;->o:Landroidx/appcompat/d/b;

    invoke-interface {v0, p1}, Landroidx/appcompat/app/d;->onSupportActionModeFinished(Landroidx/appcompat/d/b;)V

    .line 10
    :cond_2
    iget-object p1, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    const/4 v0, 0x0

    iput-object v0, p1, Landroidx/appcompat/app/f;->o:Landroidx/appcompat/d/b;

    .line 11
    iget-object p1, p1, Landroidx/appcompat/app/f;->v:Landroid/view/ViewGroup;

    invoke-static {p1}, Landroidx/core/view/w;->m0(Landroid/view/View;)V

    return-void
.end method

.method public b(Landroidx/appcompat/d/b;Landroid/view/Menu;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/f$j;->a:Landroidx/appcompat/d/b$a;

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/d/b$a;->b(Landroidx/appcompat/d/b;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public c(Landroidx/appcompat/d/b;Landroid/view/Menu;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/f$j;->b:Landroidx/appcompat/app/f;

    iget-object v0, v0, Landroidx/appcompat/app/f;->v:Landroid/view/ViewGroup;

    invoke-static {v0}, Landroidx/core/view/w;->m0(Landroid/view/View;)V

    .line 2
    iget-object v0, p0, Landroidx/appcompat/app/f$j;->a:Landroidx/appcompat/d/b$a;

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/d/b$a;->c(Landroidx/appcompat/d/b;Landroid/view/Menu;)Z

    move-result p1

    return p1
.end method

.method public d(Landroidx/appcompat/d/b;Landroid/view/MenuItem;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/appcompat/app/f$j;->a:Landroidx/appcompat/d/b$a;

    invoke-interface {v0, p1, p2}, Landroidx/appcompat/d/b$a;->d(Landroidx/appcompat/d/b;Landroid/view/MenuItem;)Z

    move-result p1

    return p1
.end method
