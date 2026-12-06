.class Landroidx/viewpager2/a/f$a;
.super Landroidx/viewpager2/a/f$g;
.source "ViewPager2.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/viewpager2/a/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/viewpager2/a/f;


# direct methods
.method constructor <init>(Landroidx/viewpager2/a/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/viewpager2/a/f$a;->a:Landroidx/viewpager2/a/f;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Landroidx/viewpager2/a/f$g;-><init>(Landroidx/viewpager2/a/f$a;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/a/f$a;->a:Landroidx/viewpager2/a/f;

    const/4 v1, 0x1

    iput-boolean v1, v0, Landroidx/viewpager2/a/f;->e:Z

    .line 2
    iget-object v0, v0, Landroidx/viewpager2/a/f;->l:Landroidx/viewpager2/a/e;

    invoke-virtual {v0}, Landroidx/viewpager2/a/e;->l()V

    return-void
.end method
