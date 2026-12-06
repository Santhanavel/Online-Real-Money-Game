.class public Lcom/google/firebase/perf/network/g;
.super Ljava/lang/Object;
.source "InstrumentOkHttpEnqueueCallback.java"

# interfaces
.implements Lokhttp3/g;


# instance fields
.field private final a:Lokhttp3/g;

.field private final b:Lcom/google/firebase/perf/metrics/d;

.field private final c:Lcom/google/firebase/perf/util/f;

.field private final d:J


# direct methods
.method public constructor <init>(Lokhttp3/g;Lcom/google/firebase/perf/h/k;Lcom/google/firebase/perf/util/f;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/perf/network/g;->a:Lokhttp3/g;

    .line 3
    invoke-static {p2}, Lcom/google/firebase/perf/metrics/d;->c(Lcom/google/firebase/perf/h/k;)Lcom/google/firebase/perf/metrics/d;

    move-result-object p1

    iput-object p1, p0, Lcom/google/firebase/perf/network/g;->b:Lcom/google/firebase/perf/metrics/d;

    .line 4
    iput-wide p4, p0, Lcom/google/firebase/perf/network/g;->d:J

    .line 5
    iput-object p3, p0, Lcom/google/firebase/perf/network/g;->c:Lcom/google/firebase/perf/util/f;

    return-void
.end method


# virtual methods
.method public c(Lokhttp3/f;Lokhttp3/f0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/network/g;->c:Lcom/google/firebase/perf/util/f;

    invoke-virtual {v0}, Lcom/google/firebase/perf/util/f;->b()J

    move-result-wide v5

    .line 2
    iget-object v2, p0, Lcom/google/firebase/perf/network/g;->b:Lcom/google/firebase/perf/metrics/d;

    iget-wide v3, p0, Lcom/google/firebase/perf/network/g;->d:J

    move-object v1, p2

    invoke-static/range {v1 .. v6}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->a(Lokhttp3/f0;Lcom/google/firebase/perf/metrics/d;JJ)V

    .line 3
    iget-object v0, p0, Lcom/google/firebase/perf/network/g;->a:Lokhttp3/g;

    invoke-interface {v0, p1, p2}, Lokhttp3/g;->c(Lokhttp3/f;Lokhttp3/f0;)V

    return-void
.end method

.method public d(Lokhttp3/f;Ljava/io/IOException;)V
    .locals 3

    .line 1
    invoke-interface {p1}, Lokhttp3/f;->H()Lokhttp3/d0;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    iget-object v2, p0, Lcom/google/firebase/perf/network/g;->b:Lcom/google/firebase/perf/metrics/d;

    invoke-virtual {v1}, Lokhttp3/x;->s()Ljava/net/URL;

    move-result-object v1

    invoke-virtual {v1}, Ljava/net/URL;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Lcom/google/firebase/perf/metrics/d;->t(Ljava/lang/String;)Lcom/google/firebase/perf/metrics/d;

    .line 4
    :cond_0
    invoke-virtual {v0}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 5
    iget-object v1, p0, Lcom/google/firebase/perf/network/g;->b:Lcom/google/firebase/perf/metrics/d;

    invoke-virtual {v0}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/google/firebase/perf/metrics/d;->j(Ljava/lang/String;)Lcom/google/firebase/perf/metrics/d;

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/google/firebase/perf/network/g;->b:Lcom/google/firebase/perf/metrics/d;

    iget-wide v1, p0, Lcom/google/firebase/perf/network/g;->d:J

    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/perf/metrics/d;->n(J)Lcom/google/firebase/perf/metrics/d;

    .line 7
    iget-object v0, p0, Lcom/google/firebase/perf/network/g;->b:Lcom/google/firebase/perf/metrics/d;

    iget-object v1, p0, Lcom/google/firebase/perf/network/g;->c:Lcom/google/firebase/perf/util/f;

    invoke-virtual {v1}, Lcom/google/firebase/perf/util/f;->b()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/perf/metrics/d;->r(J)Lcom/google/firebase/perf/metrics/d;

    .line 8
    iget-object v0, p0, Lcom/google/firebase/perf/network/g;->b:Lcom/google/firebase/perf/metrics/d;

    invoke-static {v0}, Lcom/google/firebase/perf/network/h;->d(Lcom/google/firebase/perf/metrics/d;)V

    .line 9
    iget-object v0, p0, Lcom/google/firebase/perf/network/g;->a:Lokhttp3/g;

    invoke-interface {v0, p1, p2}, Lokhttp3/g;->d(Lokhttp3/f;Ljava/io/IOException;)V

    return-void
.end method
