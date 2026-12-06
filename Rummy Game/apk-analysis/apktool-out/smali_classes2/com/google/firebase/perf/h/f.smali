.class public final synthetic Lcom/google/firebase/perf/h/f;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/firebase/perf/h/k;

.field public final synthetic b:Lcom/google/firebase/perf/h/i;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/perf/h/k;Lcom/google/firebase/perf/h/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/perf/h/f;->a:Lcom/google/firebase/perf/h/k;

    iput-object p2, p0, Lcom/google/firebase/perf/h/f;->b:Lcom/google/firebase/perf/h/i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/google/firebase/perf/h/f;->a:Lcom/google/firebase/perf/h/k;

    iget-object v1, p0, Lcom/google/firebase/perf/h/f;->b:Lcom/google/firebase/perf/h/i;

    invoke-virtual {v0, v1}, Lcom/google/firebase/perf/h/k;->q(Lcom/google/firebase/perf/h/i;)V

    return-void
.end method
