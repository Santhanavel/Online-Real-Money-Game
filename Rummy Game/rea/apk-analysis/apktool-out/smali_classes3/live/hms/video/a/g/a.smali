.class public final Llive/hms/video/a/g/a;
.super Ljava/lang/Object;
.source "BitrateCalculator.kt"


# instance fields
.field private final a:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Lkotlin/k<",
            "Ljava/lang/Double;",
            "Ljava/math/BigInteger;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Llive/hms/video/a/g/a;->a:Ljava/util/HashMap;

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/a/d/l;)D
    .locals 8

    const-string v0, "stat"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/a/d/l;->c()Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/a/d/l;->c()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_3

    invoke-virtual {p1}, Llive/hms/video/a/d/l;->b()Ljava/lang/Double;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 3
    iget-object v1, p0, Llive/hms/video/a/g/a;->a:Ljava/util/HashMap;

    invoke-virtual {p1}, Llive/hms/video/a/d/l;->c()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/k;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v3, v2

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v1}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Double;

    :goto_0
    if-nez v1, :cond_1

    goto :goto_1

    .line 5
    :cond_1
    invoke-virtual {v1}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/math/BigInteger;

    .line 6
    :goto_1
    invoke-virtual {p1}, Llive/hms/video/a/d/l;->b()Ljava/lang/Double;

    move-result-object v1

    .line 7
    invoke-virtual {p1}, Llive/hms/video/a/d/l;->a()Ljava/math/BigInteger;

    move-result-object p1

    if-eqz v2, :cond_2

    if-eqz v3, :cond_2

    if-eqz p1, :cond_2

    if-eqz v1, :cond_2

    .line 8
    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v6

    sub-double/2addr v4, v6

    const v3, 0xf4240

    int-to-double v6, v3

    div-double/2addr v4, v6

    const v3, 0x3c03126f    # 0.008f

    .line 9
    invoke-virtual {p1}, Ljava/math/BigInteger;->floatValue()F

    move-result v6

    invoke-virtual {v2}, Ljava/math/BigInteger;->floatValue()F

    move-result v2

    sub-float/2addr v6, v2

    mul-float v6, v6, v3

    float-to-double v2, v6

    div-double/2addr v2, v4

    goto :goto_2

    :cond_2
    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    :goto_2
    if-eqz v0, :cond_4

    .line 10
    iget-object v4, p0, Llive/hms/video/a/g/a;->a:Ljava/util/HashMap;

    new-instance v5, Lkotlin/k;

    invoke-direct {v5, v1, p1}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v4, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_3
    const-wide/16 v2, 0x0

    :cond_4
    :goto_3
    return-wide v2
.end method
