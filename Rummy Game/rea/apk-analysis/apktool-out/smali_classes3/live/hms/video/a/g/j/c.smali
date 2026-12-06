.class public final Llive/hms/video/a/g/j/c;
.super Ljava/lang/Object;
.source "NetworkQualityCalculator.kt"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(JJ)I
    .locals 4

    const/4 v0, 0x5

    const-wide/16 v1, 0x0

    cmp-long v3, p1, v1

    if-nez v3, :cond_0

    return v0

    :cond_0
    long-to-double p3, p3

    const-wide/high16 v1, 0x4059000000000000L    # 100.0

    mul-double p3, p3, v1

    long-to-double p1, p1

    div-double/2addr p3, p1

    const-wide p1, 0x3f847ae147ae147bL    # 0.01

    cmpg-double v1, p3, p1

    if-gez v1, :cond_1

    goto :goto_0

    :cond_1
    const-wide p1, 0x3fa47ae147ae147bL    # 0.04

    cmpg-double v0, p3, p1

    if-gez v0, :cond_2

    const/4 v0, 0x4

    goto :goto_0

    :cond_2
    const-wide p1, 0x3fb999999999999aL    # 0.1

    cmpg-double v0, p3, p1

    if-gez v0, :cond_3

    const/4 v0, 0x3

    goto :goto_0

    :cond_3
    const-wide/high16 p1, 0x3ff0000000000000L    # 1.0

    cmpg-double v0, p3, p1

    if-gez v0, :cond_4

    const/4 v0, 0x2

    goto :goto_0

    :cond_4
    const/4 v0, 0x1

    :goto_0
    return v0
.end method
