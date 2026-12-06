.class public final synthetic Lcom/google/firebase/perf/h/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/firebase/perf/h/k;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/perf/h/k;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/perf/h/b;->a:Lcom/google/firebase/perf/h/k;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/google/firebase/perf/h/b;->a:Lcom/google/firebase/perf/h/k;

    invoke-static {v0}, Lcom/google/firebase/perf/h/k;->p(Lcom/google/firebase/perf/h/k;)V

    return-void
.end method
