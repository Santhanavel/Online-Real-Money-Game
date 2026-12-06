.class public Landroidx/transition/b;
.super Landroidx/transition/a0;
.source "AutoTransition.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/transition/a0;-><init>()V

    .line 2
    invoke-direct {p0}, Landroidx/transition/b;->A0()V

    return-void
.end method

.method private A0()V
    .locals 3

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0}, Landroidx/transition/a0;->w0(I)Landroidx/transition/a0;

    .line 2
    new-instance v1, Landroidx/transition/f;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Landroidx/transition/f;-><init>(I)V

    invoke-virtual {p0, v1}, Landroidx/transition/a0;->o0(Landroidx/transition/w;)Landroidx/transition/a0;

    new-instance v1, Landroidx/transition/d;

    invoke-direct {v1}, Landroidx/transition/d;-><init>()V

    .line 3
    invoke-virtual {p0, v1}, Landroidx/transition/a0;->o0(Landroidx/transition/w;)Landroidx/transition/a0;

    new-instance v1, Landroidx/transition/f;

    invoke-direct {v1, v0}, Landroidx/transition/f;-><init>(I)V

    .line 4
    invoke-virtual {p0, v1}, Landroidx/transition/a0;->o0(Landroidx/transition/w;)Landroidx/transition/a0;

    return-void
.end method
