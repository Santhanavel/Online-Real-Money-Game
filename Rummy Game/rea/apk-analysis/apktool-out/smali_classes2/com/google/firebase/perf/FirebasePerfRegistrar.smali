.class public Lcom/google/firebase/perf/FirebasePerfRegistrar;
.super Ljava/lang/Object;
.source "FirebasePerfRegistrar.java"

# interfaces
.implements Lcom/google/firebase/components/r;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/google/firebase/components/o;)Lcom/google/firebase/perf/b;
    .locals 0

    invoke-static {p0}, Lcom/google/firebase/perf/FirebasePerfRegistrar;->providesFirebasePerformance(Lcom/google/firebase/components/o;)Lcom/google/firebase/perf/b;

    move-result-object p0

    return-object p0
.end method

.method private static providesFirebasePerformance(Lcom/google/firebase/components/o;)Lcom/google/firebase/perf/b;
    .locals 6

    .line 1
    invoke-static {}, Lcom/google/firebase/perf/f/a/a;->b()Lcom/google/firebase/perf/f/a/a$b;

    move-result-object v0

    new-instance v1, Lcom/google/firebase/perf/f/b/a;

    const-class v2, Lcom/google/firebase/h;

    .line 2
    invoke-interface {p0, v2}, Lcom/google/firebase/components/o;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/firebase/h;

    const-class v3, Lcom/google/firebase/installations/h;

    .line 3
    invoke-interface {p0, v3}, Lcom/google/firebase/components/o;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/firebase/installations/h;

    const-class v4, Lcom/google/firebase/remoteconfig/s;

    .line 4
    invoke-interface {p0, v4}, Lcom/google/firebase/components/o;->b(Ljava/lang/Class;)Lcom/google/firebase/m/b;

    move-result-object v4

    const-class v5, Lcom/google/android/datatransport/f;

    .line 5
    invoke-interface {p0, v5}, Lcom/google/firebase/components/o;->b(Ljava/lang/Class;)Lcom/google/firebase/m/b;

    move-result-object p0

    invoke-direct {v1, v2, v3, v4, p0}, Lcom/google/firebase/perf/f/b/a;-><init>(Lcom/google/firebase/h;Lcom/google/firebase/installations/h;Lcom/google/firebase/m/b;Lcom/google/firebase/m/b;)V

    .line 6
    invoke-virtual {v0, v1}, Lcom/google/firebase/perf/f/a/a$b;->b(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/a/a$b;

    .line 7
    invoke-virtual {v0}, Lcom/google/firebase/perf/f/a/a$b;->a()Lcom/google/firebase/perf/f/a/b;

    move-result-object p0

    .line 8
    invoke-interface {p0}, Lcom/google/firebase/perf/f/a/b;->a()Lcom/google/firebase/perf/b;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/firebase/components/n<",
            "*>;>;"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v0, v0, [Lcom/google/firebase/components/n;

    .line 1
    const-class v1, Lcom/google/firebase/perf/b;

    .line 2
    invoke-static {v1}, Lcom/google/firebase/components/n;->a(Ljava/lang/Class;)Lcom/google/firebase/components/n$b;

    move-result-object v1

    const-class v2, Lcom/google/firebase/h;

    .line 3
    invoke-static {v2}, Lcom/google/firebase/components/u;->j(Ljava/lang/Class;)Lcom/google/firebase/components/u;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/firebase/components/n$b;->b(Lcom/google/firebase/components/u;)Lcom/google/firebase/components/n$b;

    const-class v2, Lcom/google/firebase/remoteconfig/s;

    .line 4
    invoke-static {v2}, Lcom/google/firebase/components/u;->k(Ljava/lang/Class;)Lcom/google/firebase/components/u;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/firebase/components/n$b;->b(Lcom/google/firebase/components/u;)Lcom/google/firebase/components/n$b;

    const-class v2, Lcom/google/firebase/installations/h;

    .line 5
    invoke-static {v2}, Lcom/google/firebase/components/u;->j(Ljava/lang/Class;)Lcom/google/firebase/components/u;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/firebase/components/n$b;->b(Lcom/google/firebase/components/u;)Lcom/google/firebase/components/n$b;

    const-class v2, Lcom/google/android/datatransport/f;

    .line 6
    invoke-static {v2}, Lcom/google/firebase/components/u;->k(Ljava/lang/Class;)Lcom/google/firebase/components/u;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/google/firebase/components/n$b;->b(Lcom/google/firebase/components/u;)Lcom/google/firebase/components/n$b;

    sget-object v2, Lcom/google/firebase/perf/a;->a:Lcom/google/firebase/perf/a;

    .line 7
    invoke-virtual {v1, v2}, Lcom/google/firebase/components/n$b;->f(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/n$b;

    .line 8
    invoke-virtual {v1}, Lcom/google/firebase/components/n$b;->d()Lcom/google/firebase/components/n;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-string v1, "fire-perf"

    const-string v2, "20.1.0"

    .line 9
    invoke-static {v1, v2}, Lcom/google/firebase/o/h;->a(Ljava/lang/String;Ljava/lang/String;)Lcom/google/firebase/components/n;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 10
    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
