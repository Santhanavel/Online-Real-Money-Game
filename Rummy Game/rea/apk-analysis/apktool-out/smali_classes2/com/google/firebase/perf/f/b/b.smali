.class public final Lcom/google/firebase/perf/f/b/b;
.super Ljava/lang/Object;
.source "FirebasePerformanceModule_ProvidesConfigResolverFactory.java"

# interfaces
.implements Ljavax/inject/Provider;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Lcom/google/firebase/perf/config/d;",
        ">;"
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
    iput-object p1, p0, Lcom/google/firebase/perf/f/b/b;->a:Lcom/google/firebase/perf/f/b/a;

    return-void
.end method

.method public static a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/b;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/perf/f/b/b;

    invoke-direct {v0, p0}, Lcom/google/firebase/perf/f/b/b;-><init>(Lcom/google/firebase/perf/f/b/a;)V

    return-object v0
.end method

.method public static c(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/config/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/perf/f/b/a;->a()Lcom/google/firebase/perf/config/d;

    move-result-object p0

    const-string v0, "Cannot return null from a non-@Nullable @Provides method"

    invoke-static {p0, v0}, Ldagger/internal/b;->c(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    check-cast p0, Lcom/google/firebase/perf/config/d;

    return-object p0
.end method


# virtual methods
.method public b()Lcom/google/firebase/perf/config/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/f/b/b;->a:Lcom/google/firebase/perf/f/b/a;

    invoke-static {v0}, Lcom/google/firebase/perf/f/b/b;->c(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/config/d;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/firebase/perf/f/b/b;->b()Lcom/google/firebase/perf/config/d;

    move-result-object v0

    return-object v0
.end method
