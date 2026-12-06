.class public Lp1/b/g/a/a;
.super Ljava/lang/Object;
.source "MiddlewareUtils.java"


# direct methods
.method public static a(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;Landroid/graphics/Rect;Ljava/lang/String;Landroid/graphics/PointF;Ljava/util/Map;Ljava/lang/Object;Landroid/net/Uri;)Lcom/facebook/fresco/ui/common/b$a;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/graphics/Rect;",
            "Ljava/lang/String;",
            "Landroid/graphics/PointF;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/Object;",
            "Landroid/net/Uri;",
            ")",
            "Lcom/facebook/fresco/ui/common/b$a;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/facebook/fresco/ui/common/b$a;

    invoke-direct {p0}, Lcom/facebook/fresco/ui/common/b$a;-><init>()V

    if-eqz p3, :cond_0

    .line 2
    invoke-virtual {p3}, Landroid/graphics/Rect;->width()I

    .line 3
    invoke-virtual {p3}, Landroid/graphics/Rect;->height()I

    :cond_0
    if-eqz p5, :cond_1

    .line 4
    iget p1, p5, Landroid/graphics/PointF;->x:F

    .line 5
    iget p1, p5, Landroid/graphics/PointF;->y:F

    .line 6
    :cond_1
    iput-object p7, p0, Lcom/facebook/fresco/ui/common/b$a;->a:Ljava/lang/Object;

    .line 7
    iput-object p8, p0, Lcom/facebook/fresco/ui/common/b$a;->b:Landroid/net/Uri;

    return-object p0
.end method
