.class final Lcom/google/firebase/perf/metrics/f/b;
.super Lcom/google/firebase/perf/metrics/f/e;
.source "FirebasePerfGaugeMetricValidator.java"


# instance fields
.field private final a:Lcom/google/firebase/perf/v1/f;


# direct methods
.method constructor <init>(Lcom/google/firebase/perf/v1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/perf/metrics/f/e;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/perf/metrics/f/b;->a:Lcom/google/firebase/perf/v1/f;

    return-void
.end method


# virtual methods
.method public c()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/metrics/f/b;->a:Lcom/google/firebase/perf/v1/f;

    invoke-virtual {v0}, Lcom/google/firebase/perf/v1/f;->d0()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/firebase/perf/metrics/f/b;->a:Lcom/google/firebase/perf/v1/f;

    .line 2
    invoke-virtual {v0}, Lcom/google/firebase/perf/v1/f;->Z()I

    move-result v0

    if-gtz v0, :cond_0

    iget-object v0, p0, Lcom/google/firebase/perf/metrics/f/b;->a:Lcom/google/firebase/perf/v1/f;

    .line 3
    invoke-virtual {v0}, Lcom/google/firebase/perf/v1/f;->Y()I

    move-result v0

    if-gtz v0, :cond_0

    iget-object v0, p0, Lcom/google/firebase/perf/metrics/f/b;->a:Lcom/google/firebase/perf/v1/f;

    .line 4
    invoke-virtual {v0}, Lcom/google/firebase/perf/v1/f;->c0()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/firebase/perf/metrics/f/b;->a:Lcom/google/firebase/perf/v1/f;

    .line 5
    invoke-virtual {v0}, Lcom/google/firebase/perf/v1/f;->b0()Lcom/google/firebase/perf/v1/e;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/firebase/perf/v1/e;->V()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
