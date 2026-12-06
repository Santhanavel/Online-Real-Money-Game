.class Landroidx/transition/f$a;
.super Landroidx/transition/x;
.source "Fade.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/f;->t0(Landroid/view/View;FF)Landroid/animation/Animator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/view/View;

.field final synthetic b:Landroidx/transition/f;


# direct methods
.method constructor <init>(Landroidx/transition/f;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/f$a;->b:Landroidx/transition/f;

    iput-object p2, p0, Landroidx/transition/f$a;->a:Landroid/view/View;

    invoke-direct {p0}, Landroidx/transition/x;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Landroidx/transition/w;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/transition/f$a;->a:Landroid/view/View;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Landroidx/transition/n0;->h(Landroid/view/View;F)V

    .line 2
    iget-object v0, p0, Landroidx/transition/f$a;->a:Landroid/view/View;

    invoke-static {v0}, Landroidx/transition/n0;->a(Landroid/view/View;)V

    .line 3
    invoke-virtual {p1, p0}, Landroidx/transition/w;->V(Landroidx/transition/w$f;)Landroidx/transition/w;

    return-void
.end method
