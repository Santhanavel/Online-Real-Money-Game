.class public Lcom/google/firebase/perf/f/b/a;
.super Ljava/lang/Object;
.source "FirebasePerformanceModule.java"


# instance fields
.field private final a:Lcom/google/firebase/h;

.field private final b:Lcom/google/firebase/installations/h;

.field private final c:Lcom/google/firebase/m/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/remoteconfig/s;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lcom/google/firebase/m/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/m/b<",
            "Lcom/google/android/datatransport/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/firebase/h;Lcom/google/firebase/installations/h;Lcom/google/firebase/m/b;Lcom/google/firebase/m/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/h;",
            "Lcom/google/firebase/installations/h;",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/remoteconfig/s;",
            ">;",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/android/datatransport/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/firebase/perf/f/b/a;->a:Lcom/google/firebase/h;

    .line 3
    iput-object p2, p0, Lcom/google/firebase/perf/f/b/a;->b:Lcom/google/firebase/installations/h;

    .line 4
    iput-object p3, p0, Lcom/google/firebase/perf/f/b/a;->c:Lcom/google/firebase/m/b;

    .line 5
    iput-object p4, p0, Lcom/google/firebase/perf/f/b/a;->d:Lcom/google/firebase/m/b;

    return-void
.end method


# virtual methods
.method a()Lcom/google/firebase/perf/config/d;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/firebase/perf/config/d;->g()Lcom/google/firebase/perf/config/d;

    move-result-object v0

    return-object v0
.end method

.method b()Lcom/google/firebase/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/f/b/a;->a:Lcom/google/firebase/h;

    return-object v0
.end method

.method c()Lcom/google/firebase/installations/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/f/b/a;->b:Lcom/google/firebase/installations/h;

    return-object v0
.end method

.method d()Lcom/google/firebase/m/b;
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
    iget-object v0, p0, Lcom/google/firebase/perf/f/b/a;->c:Lcom/google/firebase/m/b;

    return-object v0
.end method

.method e()Lcom/google/firebase/perf/config/RemoteConfigManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/firebase/perf/config/RemoteConfigManager;->getInstance()Lcom/google/firebase/perf/config/RemoteConfigManager;

    move-result-object v0

    return-object v0
.end method

.method f()Lcom/google/firebase/perf/session/SessionManager;
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/firebase/perf/session/SessionManager;->getInstance()Lcom/google/firebase/perf/session/SessionManager;

    move-result-object v0

    return-object v0
.end method

.method g()Lcom/google/firebase/m/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/android/datatransport/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/f/b/a;->d:Lcom/google/firebase/m/b;

    return-object v0
.end method
