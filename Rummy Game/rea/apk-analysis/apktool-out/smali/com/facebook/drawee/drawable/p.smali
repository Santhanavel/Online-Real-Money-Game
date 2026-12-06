.class public Lcom/facebook/drawee/drawable/p;
.super Ljava/lang/Object;
.source "ScalingUtils.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/drawee/drawable/p$n;,
        Lcom/facebook/drawee/drawable/p$l;,
        Lcom/facebook/drawee/drawable/p$j;,
        Lcom/facebook/drawee/drawable/p$m;,
        Lcom/facebook/drawee/drawable/p$d;,
        Lcom/facebook/drawee/drawable/p$e;,
        Lcom/facebook/drawee/drawable/p$c;,
        Lcom/facebook/drawee/drawable/p$h;,
        Lcom/facebook/drawee/drawable/p$g;,
        Lcom/facebook/drawee/drawable/p$f;,
        Lcom/facebook/drawee/drawable/p$i;,
        Lcom/facebook/drawee/drawable/p$k;,
        Lcom/facebook/drawee/drawable/p$a;,
        Lcom/facebook/drawee/drawable/p$b;
    }
.end annotation


# direct methods
.method public static a(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/drawable/o;
    .locals 4

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    .line 1
    :cond_0
    instance-of v1, p0, Lcom/facebook/drawee/drawable/o;

    if-eqz v1, :cond_1

    .line 2
    check-cast p0, Lcom/facebook/drawee/drawable/o;

    return-object p0

    .line 3
    :cond_1
    instance-of v1, p0, Lcom/facebook/drawee/drawable/c;

    if-eqz v1, :cond_2

    .line 4
    check-cast p0, Lcom/facebook/drawee/drawable/c;

    invoke-interface {p0}, Lcom/facebook/drawee/drawable/c;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/facebook/drawee/drawable/p;->a(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/drawable/o;

    move-result-object p0

    return-object p0

    .line 6
    :cond_2
    instance-of v1, p0, Lcom/facebook/drawee/drawable/a;

    if-eqz v1, :cond_4

    .line 7
    check-cast p0, Lcom/facebook/drawee/drawable/a;

    .line 8
    invoke-virtual {p0}, Lcom/facebook/drawee/drawable/a;->d()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_4

    .line 9
    invoke-virtual {p0, v2}, Lcom/facebook/drawee/drawable/a;->b(I)Landroid/graphics/drawable/Drawable;

    move-result-object v3

    .line 10
    invoke-static {v3}, Lcom/facebook/drawee/drawable/p;->a(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/drawable/o;

    move-result-object v3

    if-eqz v3, :cond_3

    return-object v3

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    return-object v0
.end method
