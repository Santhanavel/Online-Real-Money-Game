.class public final Lcom/google/firebase/perf/v1/d$b;
.super Lcom/google/protobuf/GeneratedMessageLite$a;
.source "CpuMetricReading.java"

# interfaces
.implements Lcom/google/protobuf/o0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/perf/v1/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/GeneratedMessageLite$a<",
        "Lcom/google/firebase/perf/v1/d;",
        "Lcom/google/firebase/perf/v1/d$b;",
        ">;",
        "Ljava/lang/Object;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-static {}, Lcom/google/firebase/perf/v1/d;->P()Lcom/google/firebase/perf/v1/d;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/protobuf/GeneratedMessageLite$a;-><init>(Lcom/google/protobuf/GeneratedMessageLite;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/firebase/perf/v1/d$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/perf/v1/d$b;-><init>()V

    return-void
.end method


# virtual methods
.method public D(J)Lcom/google/firebase/perf/v1/d$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/GeneratedMessageLite$a;->x()V

    .line 2
    iget-object v0, p0, Lcom/google/protobuf/GeneratedMessageLite$a;->b:Lcom/google/protobuf/GeneratedMessageLite;

    check-cast v0, Lcom/google/firebase/perf/v1/d;

    invoke-static {v0, p1, p2}, Lcom/google/firebase/perf/v1/d;->Q(Lcom/google/firebase/perf/v1/d;J)V

    return-object p0
.end method

.method public E(J)Lcom/google/firebase/perf/v1/d$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/GeneratedMessageLite$a;->x()V

    .line 2
    iget-object v0, p0, Lcom/google/protobuf/GeneratedMessageLite$a;->b:Lcom/google/protobuf/GeneratedMessageLite;

    check-cast v0, Lcom/google/firebase/perf/v1/d;

    invoke-static {v0, p1, p2}, Lcom/google/firebase/perf/v1/d;->S(Lcom/google/firebase/perf/v1/d;J)V

    return-object p0
.end method

.method public I(J)Lcom/google/firebase/perf/v1/d$b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/protobuf/GeneratedMessageLite$a;->x()V

    .line 2
    iget-object v0, p0, Lcom/google/protobuf/GeneratedMessageLite$a;->b:Lcom/google/protobuf/GeneratedMessageLite;

    check-cast v0, Lcom/google/firebase/perf/v1/d;

    invoke-static {v0, p1, p2}, Lcom/google/firebase/perf/v1/d;->R(Lcom/google/firebase/perf/v1/d;J)V

    return-object p0
.end method
