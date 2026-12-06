.class public final synthetic Lcom/google/firebase/perf/session/gauges/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/firebase/perf/session/gauges/j;

.field public final synthetic b:Lcom/google/firebase/perf/util/f;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/perf/session/gauges/j;Lcom/google/firebase/perf/util/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/perf/session/gauges/a;->a:Lcom/google/firebase/perf/session/gauges/j;

    iput-object p2, p0, Lcom/google/firebase/perf/session/gauges/a;->b:Lcom/google/firebase/perf/util/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/google/firebase/perf/session/gauges/a;->a:Lcom/google/firebase/perf/session/gauges/j;

    iget-object v1, p0, Lcom/google/firebase/perf/session/gauges/a;->b:Lcom/google/firebase/perf/util/f;

    invoke-virtual {v0, v1}, Lcom/google/firebase/perf/session/gauges/j;->e(Lcom/google/firebase/perf/util/f;)V

    return-void
.end method
