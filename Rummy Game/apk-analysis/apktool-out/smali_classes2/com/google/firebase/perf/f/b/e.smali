.class public final Lcom/google/firebase/perf/f/b/e;
.super Ljava/lang/Object;
.source "FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory.java"

# interfaces
.implements Ljavax/inject/Provider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Lcom/google/firebase/m/b<",
        "Lcom/google/firebase/remoteconfig/s;",
        ">;>;"
    }
.end annotation


# instance fields
.field private final a:Lcom/google/firebase/perf/f/b/a;


# direct methods
.method public constructor <init>(Lcom/google/firebase/perf/f/b/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/perf/f/b/e;->a:Lcom/google/firebase/perf/f/b/a;

    return-void
.end method

.method public static a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/e;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/perf/f/b/e;

    invoke-direct {v0, p0}, Lcom/google/firebase/perf/f/b/e;-><init>(Lcom/google/firebase/perf/f/b/a;)V

    return-object v0
.end method

.method public static c(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/m/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/perf/f/b/a;",
            ")",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/remoteconfig/s;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/perf/f/b/a;->d()Lcom/google/firebase/m/b;

    move-result-object p0

    const-string v0, "Cannot return null from a non-@Nullable @Provides method"

    invoke-static {p0, v0}, Ldagger/internal/b;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    check-cast p0, Lcom/google/firebase/m/b;

    return-object p0
.end method


# virtual methods
.method public b()Lcom/google/firebase/m/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/remoteconfig/s;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/f/b/e;->a:Lcom/google/firebase/perf/f/b/a;

    invoke-static {v0}, Lcom/google/firebase/perf/f/b/e;->c(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/m/b;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/perf/f/b/e;->b()Lcom/google/firebase/m/b;

    move-result-object v0

    return-object v0
.end method
