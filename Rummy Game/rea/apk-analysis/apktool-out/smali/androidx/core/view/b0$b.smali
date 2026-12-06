.class Landroidx/core/view/b0$b;
.super Ljava/lang/Object;
.source "ViewPropertyAnimatorCompat.java"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/view/b0;->i(Landroidx/core/view/e0;)Landroidx/core/view/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/core/view/e0;

.field final synthetic b:Landroid/view/View;


# direct methods
.method constructor <init>(Landroidx/core/view/b0;Landroidx/core/view/e0;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p2, p0, Landroidx/core/view/b0$b;->a:Landroidx/core/view/e0;

    iput-object p3, p0, Landroidx/core/view/b0$b;->b:Landroid/view/View;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/core/view/b0$b;->a:Landroidx/core/view/e0;

    iget-object v0, p0, Landroidx/core/view/b0$b;->b:Landroid/view/View;

    invoke-interface {p1, v0}, Landroidx/core/view/e0;->a(Landroid/view/View;)V

    return-void
.end method
