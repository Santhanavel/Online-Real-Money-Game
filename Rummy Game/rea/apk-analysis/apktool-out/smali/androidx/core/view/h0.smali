.class public final Landroidx/core/view/h0;
.super Ljava/lang/Object;
.source "WindowInsetsControllerCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/view/h0$d;,
        Landroidx/core/view/h0$c;,
        Landroidx/core/view/h0$b;,
        Landroidx/core/view/h0$a;,
        Landroidx/core/view/h0$e;
    }
.end annotation


# instance fields
.field private final a:Landroidx/core/view/h0$e;


# direct methods
.method public constructor <init>(Landroid/view/Window;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 3
    new-instance p2, Landroidx/core/view/h0$d;

    invoke-direct {p2, p1, p0}, Landroidx/core/view/h0$d;-><init>(Landroid/view/Window;Landroidx/core/view/h0;)V

    iput-object p2, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1a

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, Landroidx/core/view/h0$c;

    invoke-direct {v0, p1, p2}, Landroidx/core/view/h0$c;-><init>(Landroid/view/Window;Landroid/view/View;)V

    iput-object v0, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    goto :goto_0

    :cond_1
    const/16 v1, 0x17

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, Landroidx/core/view/h0$b;

    invoke-direct {v0, p1, p2}, Landroidx/core/view/h0$b;-><init>(Landroid/view/Window;Landroid/view/View;)V

    iput-object v0, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    goto :goto_0

    :cond_2
    const/16 v1, 0x14

    if-lt v0, v1, :cond_3

    .line 6
    new-instance v0, Landroidx/core/view/h0$a;

    invoke-direct {v0, p1, p2}, Landroidx/core/view/h0$a;-><init>(Landroid/view/Window;Landroid/view/View;)V

    iput-object v0, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    goto :goto_0

    .line 7
    :cond_3
    new-instance p1, Landroidx/core/view/h0$e;

    invoke-direct {p1}, Landroidx/core/view/h0$e;-><init>()V

    iput-object p1, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    :goto_0
    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    invoke-virtual {v0, p1}, Landroidx/core/view/h0$e;->a(I)V

    return-void
.end method

.method public b(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    invoke-virtual {v0, p1}, Landroidx/core/view/h0$e;->b(Z)V

    return-void
.end method

.method public c(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    invoke-virtual {v0, p1}, Landroidx/core/view/h0$e;->c(I)V

    return-void
.end method

.method public d(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/view/h0;->a:Landroidx/core/view/h0$e;

    invoke-virtual {v0, p1}, Landroidx/core/view/h0$e;->d(I)V

    return-void
.end method
