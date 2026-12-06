.class public final Lcom/google/firebase/perf/f/a/a$b;
.super Ljava/lang/Object;
.source "DaggerFirebasePerformanceComponent.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/perf/f/a/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Lcom/google/firebase/perf/f/b/a;


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/firebase/perf/f/a/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/perf/f/a/a$b;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lcom/google/firebase/perf/f/a/b;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/f/a/a$b;->a:Lcom/google/firebase/perf/f/b/a;

    const-class v1, Lcom/google/firebase/perf/f/b/a;

    invoke-static {v0, v1}, Ldagger/internal/b;->a(Ljava/lang/Object;Ljava/lang/Class;)V

    .line 2
    new-instance v0, Lcom/google/firebase/perf/f/a/a;

    iget-object v1, p0, Lcom/google/firebase/perf/f/a/a$b;->a:Lcom/google/firebase/perf/f/b/a;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/google/firebase/perf/f/a/a;-><init>(Lcom/google/firebase/perf/f/b/a;Lcom/google/firebase/perf/f/a/a$a;)V

    return-object v0
.end method

.method public b(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/a/a$b;
    .locals 0

    .line 1
    invoke-static {p1}, Ldagger/internal/b;->b(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, Lcom/google/firebase/perf/f/b/a;

    iput-object p1, p0, Lcom/google/firebase/perf/f/a/a$b;->a:Lcom/google/firebase/perf/f/b/a;

    return-object p0
.end method
