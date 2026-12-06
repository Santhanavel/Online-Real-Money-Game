.class Landroidx/transition/w$b;
.super Landroid/animation/AnimatorListenerAdapter;
.source "Transition.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/w;->Y(Landroid/animation/Animator;Lu/b/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lu/b/a;

.field final synthetic b:Landroidx/transition/w;


# direct methods
.method constructor <init>(Landroidx/transition/w;Lu/b/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/w$b;->b:Landroidx/transition/w;

    iput-object p2, p0, Landroidx/transition/w$b;->a:Lu/b/a;

    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/transition/w$b;->a:Lu/b/a;

    invoke-virtual {v0, p1}, Lu/b/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Landroidx/transition/w$b;->b:Landroidx/transition/w;

    iget-object v0, v0, Landroidx/transition/w;->w:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public onAnimationStart(Landroid/animation/Animator;)V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/transition/w$b;->b:Landroidx/transition/w;

    iget-object v0, v0, Landroidx/transition/w;->w:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method
