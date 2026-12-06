.class Landroidx/transition/a0$b;
.super Landroidx/transition/x;
.source "TransitionSet.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/transition/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# instance fields
.field a:Landroidx/transition/a0;


# direct methods
.method constructor <init>(Landroidx/transition/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/transition/x;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/transition/a0$b;->a:Landroidx/transition/a0;

    return-void
.end method


# virtual methods
.method public a(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/transition/a0$b;->a:Landroidx/transition/a0;

    iget-boolean v0, p1, Landroidx/transition/a0;->b0:Z

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p1}, Landroidx/transition/w;->h0()V

    .line 3
    iget-object p1, p0, Landroidx/transition/a0$b;->a:Landroidx/transition/a0;

    const/4 v0, 0x1

    iput-boolean v0, p1, Landroidx/transition/a0;->b0:Z

    :cond_0
    return-void
.end method

.method public c(Landroidx/transition/w;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/transition/a0$b;->a:Landroidx/transition/a0;

    iget v1, v0, Landroidx/transition/a0;->a0:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, Landroidx/transition/a0;->a0:I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    .line 2
    iput-boolean v1, v0, Landroidx/transition/a0;->b0:Z

    .line 3
    invoke-virtual {v0}, Landroidx/transition/w;->o()V

    .line 4
    :cond_0
    invoke-virtual {p1, p0}, Landroidx/transition/w;->V(Landroidx/transition/w$f;)Landroidx/transition/w;

    return-void
.end method
