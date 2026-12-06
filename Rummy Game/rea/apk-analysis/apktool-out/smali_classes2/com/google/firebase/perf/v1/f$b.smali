.class public final Lcom/google/firebase/perf/v1/f$b;
.super Lcom/google/protobuf/GeneratedMessageLite$a;
.source "GaugeMetric.java"

# interfaces
.implements Lcom/google/protobuf/o0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/perf/v1/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/GeneratedMessageLite$a<",
        "Lcom/google/firebase/perf/v1/f;",
        "Lcom/google/firebase/perf/v1/f$b;",
        ">;",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-static {}, Lcom/google/firebase/perf/v1/f;->P()Lcom/google/firebase/perf/v1/f;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/protobuf/GeneratedMessageLite$a;-><init>(Lcom/google/protobuf/GeneratedMessageLite;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/firebase/perf/v1/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/perf/v1/f$b;-><init>()V

    return-void
.end method


# virtual methods
.method public D(Lcom/google/firebase/perf/v1/b;)Lcom/google/firebase/perf/v1/f$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/GeneratedMessageLite$a;->x()V

    .line 2
    iget-object v0, p0, Lcom/google/protobuf/GeneratedMessageLite$a;->b:Lcom/google/protobuf/GeneratedMessageLite;

    check-cast v0, Lcom/google/firebase/perf/v1/f;

    invoke-static {v0, p1}, Lcom/google/firebase/perf/v1/f;->R(Lcom/google/firebase/perf/v1/f;Lcom/google/firebase/perf/v1/b;)V

    return-object p0
.end method

.method public E(Lcom/google/firebase/perf/v1/d;)Lcom/google/firebase/perf/v1/f$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/GeneratedMessageLite$a;->x()V

    .line 2
    iget-object v0, p0, Lcom/google/protobuf/GeneratedMessageLite$a;->b:Lcom/google/protobuf/GeneratedMessageLite;

    check-cast v0, Lcom/google/firebase/perf/v1/f;

    invoke-static {v0, p1}, Lcom/google/firebase/perf/v1/f;->T(Lcom/google/firebase/perf/v1/f;Lcom/google/firebase/perf/v1/d;)V

    return-object p0
.end method

.method public I(Lcom/google/firebase/perf/v1/e;)Lcom/google/firebase/perf/v1/f$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/GeneratedMessageLite$a;->x()V

    .line 2
    iget-object v0, p0, Lcom/google/protobuf/GeneratedMessageLite$a;->b:Lcom/google/protobuf/GeneratedMessageLite;

    check-cast v0, Lcom/google/firebase/perf/v1/f;

    invoke-static {v0, p1}, Lcom/google/firebase/perf/v1/f;->S(Lcom/google/firebase/perf/v1/f;Lcom/google/firebase/perf/v1/e;)V

    return-object p0
.end method

.method public J(Ljava/lang/String;)Lcom/google/firebase/perf/v1/f$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/GeneratedMessageLite$a;->x()V

    .line 2
    iget-object v0, p0, Lcom/google/protobuf/GeneratedMessageLite$a;->b:Lcom/google/protobuf/GeneratedMessageLite;

    check-cast v0, Lcom/google/firebase/perf/v1/f;

    invoke-static {v0, p1}, Lcom/google/firebase/perf/v1/f;->Q(Lcom/google/firebase/perf/v1/f;Ljava/lang/String;)V

    return-object p0
.end method
