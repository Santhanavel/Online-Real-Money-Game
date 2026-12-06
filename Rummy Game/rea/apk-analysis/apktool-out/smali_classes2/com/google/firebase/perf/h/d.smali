.class public final synthetic Lcom/google/firebase/perf/h/d;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/firebase/perf/h/k;

.field public final synthetic b:Lcom/google/firebase/perf/v1/j;

.field public final synthetic c:Lcom/google/firebase/perf/v1/ApplicationProcessState;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/perf/h/k;Lcom/google/firebase/perf/v1/j;Lcom/google/firebase/perf/v1/ApplicationProcessState;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/perf/h/d;->a:Lcom/google/firebase/perf/h/k;

    iput-object p2, p0, Lcom/google/firebase/perf/h/d;->b:Lcom/google/firebase/perf/v1/j;

    iput-object p3, p0, Lcom/google/firebase/perf/h/d;->c:Lcom/google/firebase/perf/v1/ApplicationProcessState;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/google/firebase/perf/h/d;->a:Lcom/google/firebase/perf/h/k;

    iget-object v1, p0, Lcom/google/firebase/perf/h/d;->b:Lcom/google/firebase/perf/v1/j;

    iget-object v2, p0, Lcom/google/firebase/perf/h/d;->c:Lcom/google/firebase/perf/v1/ApplicationProcessState;

    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/perf/h/k;->r(Lcom/google/firebase/perf/v1/j;Lcom/google/firebase/perf/v1/ApplicationProcessState;)V

    return-void
.end method
