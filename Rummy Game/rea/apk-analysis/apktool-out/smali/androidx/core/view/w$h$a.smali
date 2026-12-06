.class Landroidx/core/view/w$h$a;
.super Ljava/lang/Object;
.source "ViewCompat.java"

# interfaces
.implements Landroid/view/View$OnApplyWindowInsetsListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/view/w$h;->d(Landroid/view/View;Landroidx/core/view/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field a:Landroidx/core/view/g0;

.field final synthetic b:Landroid/view/View;

.field final synthetic c:Landroidx/core/view/q;


# direct methods
.method constructor <init>(Landroid/view/View;Landroidx/core/view/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/core/view/w$h$a;->b:Landroid/view/View;

    iput-object p2, p0, Landroidx/core/view/w$h$a;->c:Landroidx/core/view/q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Landroidx/core/view/w$h$a;->a:Landroidx/core/view/g0;

    return-void
.end method


# virtual methods
.method public onApplyWindowInsets(Landroid/view/View;Landroid/view/WindowInsets;)Landroid/view/WindowInsets;
    .locals 3

    .line 1
    invoke-static {p2, p1}, Landroidx/core/view/g0;->v(Landroid/view/WindowInsets;Landroid/view/View;)Landroidx/core/view/g0;

    move-result-object v0

    .line 2
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-ge v1, v2, :cond_0

    .line 3
    iget-object v1, p0, Landroidx/core/view/w$h$a;->b:Landroid/view/View;

    invoke-static {p2, v1}, Landroidx/core/view/w$h;->a(Landroid/view/WindowInsets;Landroid/view/View;)V

    .line 4
    iget-object p2, p0, Landroidx/core/view/w$h$a;->a:Landroidx/core/view/g0;

    invoke-virtual {v0, p2}, Landroidx/core/view/g0;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/core/view/w$h$a;->c:Landroidx/core/view/q;

    invoke-interface {p2, p1, v0}, Landroidx/core/view/q;->a(Landroid/view/View;Landroidx/core/view/g0;)Landroidx/core/view/g0;

    move-result-object p1

    .line 6
    invoke-virtual {p1}, Landroidx/core/view/g0;->t()Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    iput-object v0, p0, Landroidx/core/view/w$h$a;->a:Landroidx/core/view/g0;

    .line 8
    iget-object p2, p0, Landroidx/core/view/w$h$a;->c:Landroidx/core/view/q;

    invoke-interface {p2, p1, v0}, Landroidx/core/view/q;->a(Landroid/view/View;Landroidx/core/view/g0;)Landroidx/core/view/g0;

    move-result-object p2

    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v2, :cond_1

    .line 10
    invoke-virtual {p2}, Landroidx/core/view/g0;->t()Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1

    .line 11
    :cond_1
    invoke-static {p1}, Landroidx/core/view/w;->m0(Landroid/view/View;)V

    .line 12
    invoke-virtual {p2}, Landroidx/core/view/g0;->t()Landroid/view/WindowInsets;

    move-result-object p1

    return-object p1
.end method
