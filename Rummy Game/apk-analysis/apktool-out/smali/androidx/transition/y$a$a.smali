.class Landroidx/transition/y$a$a;
.super Landroidx/transition/x;
.source "TransitionManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/y$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lu/b/a;

.field final synthetic b:Landroidx/transition/y$a;


# direct methods
.method constructor <init>(Landroidx/transition/y$a;Lu/b/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/y$a$a;->b:Landroidx/transition/y$a;

    iput-object p2, p0, Landroidx/transition/y$a$a;->a:Lu/b/a;

    invoke-direct {p0}, Landroidx/transition/x;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Landroidx/transition/w;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/transition/y$a$a;->a:Lu/b/a;

    iget-object v1, p0, Landroidx/transition/y$a$a;->b:Landroidx/transition/y$a;

    iget-object v1, v1, Landroidx/transition/y$a;->b:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Lu/b/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    .line 2
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 3
    invoke-virtual {p1, p0}, Landroidx/transition/w;->V(Landroidx/transition/w$f;)Landroidx/transition/w;

    return-void
.end method
