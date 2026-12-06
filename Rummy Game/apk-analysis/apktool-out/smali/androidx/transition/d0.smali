.class Landroidx/transition/d0;
.super Ljava/lang/Object;
.source "TransitionValuesMaps.java"


# instance fields
.field final a:Lu/b/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu/b/a<",
            "Landroid/view/View;",
            "Landroidx/transition/c0;",
            ">;"
        }
    .end annotation
.end field

.field final b:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field final c:Lu/b/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu/b/d<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field final d:Lu/b/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lu/b/a<",
            "Ljava/lang/String;",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lu/b/a;

    invoke-direct {v0}, Lu/b/a;-><init>()V

    iput-object v0, p0, Landroidx/transition/d0;->a:Lu/b/a;

    .line 3
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Landroidx/transition/d0;->b:Landroid/util/SparseArray;

    .line 4
    new-instance v0, Lu/b/d;

    invoke-direct {v0}, Lu/b/d;-><init>()V

    iput-object v0, p0, Landroidx/transition/d0;->c:Lu/b/d;

    .line 5
    new-instance v0, Lu/b/a;

    invoke-direct {v0}, Lu/b/a;-><init>()V

    iput-object v0, p0, Landroidx/transition/d0;->d:Lu/b/a;

    return-void
.end method
