.class public final Lcom/google/firebase/perf/f/a/a;
.super Ljava/lang/Object;
.source "DaggerFirebasePerformanceComponent.java"

# interfaces
.implements Lcom/google/firebase/perf/f/a/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/perf/f/a/a$b;
    }
.end annotation


# instance fields
.field private a:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/h;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/firebase/remoteconfig/s;",
            ">;>;"
        }
    .end annotation
.end field

.field private c:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/installations/h;",
            ">;"
        }
    .end annotation
.end field

.field private d:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/m/b<",
            "Lcom/google/android/datatransport/f;",
            ">;>;"
        }
    .end annotation
.end field

.field private e:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/perf/config/RemoteConfigManager;",
            ">;"
        }
    .end annotation
.end field

.field private f:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/perf/config/d;",
            ">;"
        }
    .end annotation
.end field

.field private g:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/perf/session/SessionManager;",
            ">;"
        }
    .end annotation
.end field

.field private h:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/firebase/perf/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/google/firebase/perf/f/b/a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-direct {p0, p1}, Lcom/google/firebase/perf/f/a/a;->c(Lcom/google/firebase/perf/f/b/a;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/firebase/perf/f/b/a;Lcom/google/firebase/perf/f/a/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/google/firebase/perf/f/a/a;-><init>(Lcom/google/firebase/perf/f/b/a;)V

    return-void
.end method

.method public static b()Lcom/google/firebase/perf/f/a/a$b;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/firebase/perf/f/a/a$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/google/firebase/perf/f/a/a$b;-><init>(Lcom/google/firebase/perf/f/a/a$a;)V

    return-object v0
.end method

.method private c(Lcom/google/firebase/perf/f/b/a;)V
    .locals 8

    .line 1
    invoke-static {p1}, Lcom/google/firebase/perf/f/b/c;->a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/c;

    move-result-object v0

    iput-object v0, p0, Lcom/google/firebase/perf/f/a/a;->a:Ljavax/inject/Provider;

    .line 2
    invoke-static {p1}, Lcom/google/firebase/perf/f/b/e;->a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/e;

    move-result-object v0

    iput-object v0, p0, Lcom/google/firebase/perf/f/a/a;->b:Ljavax/inject/Provider;

    .line 3
    invoke-static {p1}, Lcom/google/firebase/perf/f/b/d;->a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/d;

    move-result-object v0

    iput-object v0, p0, Lcom/google/firebase/perf/f/a/a;->c:Ljavax/inject/Provider;

    .line 4
    invoke-static {p1}, Lcom/google/firebase/perf/f/b/h;->a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/h;

    move-result-object v0

    iput-object v0, p0, Lcom/google/firebase/perf/f/a/a;->d:Ljavax/inject/Provider;

    .line 5
    invoke-static {p1}, Lcom/google/firebase/perf/f/b/f;->a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/f;

    move-result-object v0

    iput-object v0, p0, Lcom/google/firebase/perf/f/a/a;->e:Ljavax/inject/Provider;

    .line 6
    invoke-static {p1}, Lcom/google/firebase/perf/f/b/b;->a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/b;

    move-result-object v0

    iput-object v0, p0, Lcom/google/firebase/perf/f/a/a;->f:Ljavax/inject/Provider;

    .line 7
    invoke-static {p1}, Lcom/google/firebase/perf/f/b/g;->a(Lcom/google/firebase/perf/f/b/a;)Lcom/google/firebase/perf/f/b/g;

    move-result-object v7

    iput-object v7, p0, Lcom/google/firebase/perf/f/a/a;->g:Ljavax/inject/Provider;

    .line 8
    iget-object v1, p0, Lcom/google/firebase/perf/f/a/a;->a:Ljavax/inject/Provider;

    iget-object v2, p0, Lcom/google/firebase/perf/f/a/a;->b:Ljavax/inject/Provider;

    iget-object v3, p0, Lcom/google/firebase/perf/f/a/a;->c:Ljavax/inject/Provider;

    iget-object v4, p0, Lcom/google/firebase/perf/f/a/a;->d:Ljavax/inject/Provider;

    iget-object v5, p0, Lcom/google/firebase/perf/f/a/a;->e:Ljavax/inject/Provider;

    iget-object v6, p0, Lcom/google/firebase/perf/f/a/a;->f:Ljavax/inject/Provider;

    invoke-static/range {v1 .. v7}, Lcom/google/firebase/perf/d;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/firebase/perf/d;

    move-result-object p1

    invoke-static {p1}, Ldagger/internal/a;->a(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    move-result-object p1

    iput-object p1, p0, Lcom/google/firebase/perf/f/a/a;->h:Ljavax/inject/Provider;

    return-void
.end method


# virtual methods
.method public a()Lcom/google/firebase/perf/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/perf/f/a/a;->h:Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/firebase/perf/b;

    return-object v0
.end method
