.class Landroidx/transition/a0$a;
.super Landroidx/transition/x;
.source "TransitionSet.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/a0;->Z()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/transition/w;

.field final synthetic b:Landroidx/transition/a0;


# direct methods
.method constructor <init>(Landroidx/transition/a0;Landroidx/transition/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/a0$a;->b:Landroidx/transition/a0;

    iput-object p2, p0, Landroidx/transition/a0$a;->a:Landroidx/transition/w;

    invoke-direct {p0}, Landroidx/transition/x;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Landroidx/transition/w;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/transition/a0$a;->a:Landroidx/transition/w;

    invoke-virtual {v0}, Landroidx/transition/w;->Z()V

    .line 2
    invoke-virtual {p1, p0}, Landroidx/transition/w;->V(Landroidx/transition/w$f;)Landroidx/transition/w;

    return-void
.end method
