.class final Landroidx/customview/b/a$b;
.super Ljava/lang/Object;
.source "ExploreByTouchHelper.java"

# interfaces
.implements Landroidx/customview/b/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/customview/b/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/customview/b/b$b<",
        "Lu/b/h<",
        "Landroidx/core/view/i0/c;",
        ">;",
        "Landroidx/core/view/i0/c;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lu/b/h;

    invoke-virtual {p0, p1, p2}, Landroidx/customview/b/a$b;->c(Lu/b/h;I)Landroidx/core/view/i0/c;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lu/b/h;

    invoke-virtual {p0, p1}, Landroidx/customview/b/a$b;->d(Lu/b/h;)I

    move-result p1

    return p1
.end method

.method public c(Lu/b/h;I)Landroidx/core/view/i0/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu/b/h<",
            "Landroidx/core/view/i0/c;",
            ">;I)",
            "Landroidx/core/view/i0/c;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1, p2}, Lu/b/h;->k(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/core/view/i0/c;

    return-object p1
.end method

.method public d(Lu/b/h;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lu/b/h<",
            "Landroidx/core/view/i0/c;",
            ">;)I"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lu/b/h;->j()I

    move-result p1

    return p1
.end method
