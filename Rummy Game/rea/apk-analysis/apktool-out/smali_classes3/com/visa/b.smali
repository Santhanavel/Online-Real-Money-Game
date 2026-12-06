.class Lcom/visa/b;
.super Ljava/lang/Object;


# direct methods
.method static a(Landroid/content/Context;I)I
    .locals 5

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x106000b

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-static {v0, p1}, Landroidx/core/graphics/a;->b(II)D

    move-result-wide v1

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v3, Lcom/visa/R$color;->dark_blue:I

    invoke-virtual {p0, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p0

    invoke-static {p0, p1}, Landroidx/core/graphics/a;->b(II)D

    move-result-wide v3

    cmpl-double p1, v1, v3

    if-lez p1, :cond_0

    return v0

    :cond_0
    return p0
.end method

.method static b(Landroid/content/Context;I)Z
    .locals 6

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x106000b

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-static {v0, p1}, Landroidx/core/graphics/a;->b(II)D

    move-result-wide v0

    const/4 v2, 0x1

    const-wide/high16 v3, 0x4008000000000000L    # 3.0

    cmpl-double v5, v0, v3

    if-lez v5, :cond_0

    return v2

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget v0, Lcom/visa/R$color;->dark_blue:I

    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result p0

    invoke-static {p0, p1}, Landroidx/core/graphics/a;->b(II)D

    move-result-wide p0

    cmpl-double v0, p0, v3

    if-lez v0, :cond_1

    return v2

    :cond_1
    const/4 p0, 0x0

    return p0
.end method
