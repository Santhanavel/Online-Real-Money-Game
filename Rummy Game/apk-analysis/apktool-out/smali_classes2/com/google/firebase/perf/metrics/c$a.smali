.class public Lcom/google/firebase/perf/metrics/c$a;
.super Ljava/lang/Object;
.source "FrameMetricsCalculator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/perf/metrics/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field a:I

.field b:I

.field c:I


# direct methods
.method public constructor <init>(III)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/google/firebase/perf/metrics/c$a;->a:I

    .line 3
    iput v0, p0, Lcom/google/firebase/perf/metrics/c$a;->b:I

    .line 4
    iput v0, p0, Lcom/google/firebase/perf/metrics/c$a;->c:I

    .line 5
    iput p1, p0, Lcom/google/firebase/perf/metrics/c$a;->a:I

    .line 6
    iput p2, p0, Lcom/google/firebase/perf/metrics/c$a;->b:I

    .line 7
    iput p3, p0, Lcom/google/firebase/perf/metrics/c$a;->c:I

    return-void
.end method


# virtual methods
.method public a(Lcom/google/firebase/perf/metrics/c$a;)Lcom/google/firebase/perf/metrics/c$a;
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/firebase/perf/metrics/c$a;->a:I

    invoke-virtual {p1}, Lcom/google/firebase/perf/metrics/c$a;->d()I

    move-result v1

    sub-int/2addr v0, v1

    .line 2
    iget v1, p0, Lcom/google/firebase/perf/metrics/c$a;->b:I

    invoke-virtual {p1}, Lcom/google/firebase/perf/metrics/c$a;->c()I

    move-result v2

    sub-int/2addr v1, v2

    .line 3
    iget v2, p0, Lcom/google/firebase/perf/metrics/c$a;->c:I

    invoke-virtual {p1}, Lcom/google/firebase/perf/metrics/c$a;->b()I

    move-result p1

    sub-int/2addr v2, p1

    .line 4
    new-instance p1, Lcom/google/firebase/perf/metrics/c$a;

    invoke-direct {p1, v0, v1, v2}, Lcom/google/firebase/perf/metrics/c$a;-><init>(III)V

    return-object p1
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/firebase/perf/metrics/c$a;->c:I

    return v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/firebase/perf/metrics/c$a;->b:I

    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/firebase/perf/metrics/c$a;->a:I

    return v0
.end method
