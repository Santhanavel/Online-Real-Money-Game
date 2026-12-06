.class final Lcom/google/android/datatransport/runtime/f;
.super Lcom/google/android/datatransport/runtime/u;
.source "DaggerTransportRuntimeComponent.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/android/datatransport/runtime/f$b;
    }
.end annotation


# instance fields
.field private a:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Landroid/content/Context;",
            ">;"
        }
    .end annotation
.end field

.field private c:Ljavax/inject/Provider;

.field private d:Ljavax/inject/Provider;

.field private e:Ljavax/inject/Provider;

.field private f:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private g:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/android/datatransport/runtime/z/j/r0;",
            ">;"
        }
    .end annotation
.end field

.field private h:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/SchedulerConfig;",
            ">;"
        }
    .end annotation
.end field

.field private i:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/x;",
            ">;"
        }
    .end annotation
.end field

.field private j:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/android/datatransport/runtime/z/c;",
            ">;"
        }
    .end annotation
.end field

.field private k:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/t;",
            ">;"
        }
    .end annotation
.end field

.field private l:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/v;",
            ">;"
        }
    .end annotation
.end field

.field private m:Ljavax/inject/Provider;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljavax/inject/Provider<",
            "Lcom/google/android/datatransport/runtime/t;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/google/android/datatransport/runtime/u;-><init>()V

    .line 3
    invoke-direct {p0, p1}, Lcom/google/android/datatransport/runtime/f;->f(Landroid/content/Context;)V

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Lcom/google/android/datatransport/runtime/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/google/android/datatransport/runtime/f;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public static c()Lcom/google/android/datatransport/runtime/u$a;
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/f$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/google/android/datatransport/runtime/f$b;-><init>(Lcom/google/android/datatransport/runtime/f$a;)V

    return-object v0
.end method

.method private f(Landroid/content/Context;)V
    .locals 9

    .line 1
    invoke-static {}, Lcom/google/android/datatransport/runtime/l;->a()Lcom/google/android/datatransport/runtime/l;

    move-result-object v0

    invoke-static {v0}, Lcom/google/android/datatransport/runtime/dagger/internal/a;->b(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/datatransport/runtime/f;->a:Ljavax/inject/Provider;

    .line 2
    invoke-static {p1}, Lcom/google/android/datatransport/runtime/dagger/internal/c;->a(Ljava/lang/Object;)Lcom/google/android/datatransport/runtime/dagger/internal/b;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->b:Ljavax/inject/Provider;

    .line 3
    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/c;->a()Lcom/google/android/datatransport/runtime/a0/c;

    move-result-object v0

    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/d;->a()Lcom/google/android/datatransport/runtime/a0/d;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lcom/google/android/datatransport/runtime/backends/i;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/backends/i;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->c:Ljavax/inject/Provider;

    .line 4
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/f;->b:Ljavax/inject/Provider;

    invoke-static {v0, p1}, Lcom/google/android/datatransport/runtime/backends/k;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/backends/k;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/datatransport/runtime/dagger/internal/a;->b(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->d:Ljavax/inject/Provider;

    .line 5
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/f;->b:Ljavax/inject/Provider;

    invoke-static {}, Lcom/google/android/datatransport/runtime/z/j/m0;->a()Lcom/google/android/datatransport/runtime/z/j/m0;

    move-result-object v0

    invoke-static {}, Lcom/google/android/datatransport/runtime/z/j/o0;->a()Lcom/google/android/datatransport/runtime/z/j/o0;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lcom/google/android/datatransport/runtime/z/j/u0;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/z/j/u0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->e:Ljavax/inject/Provider;

    .line 6
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/f;->b:Ljavax/inject/Provider;

    invoke-static {p1}, Lcom/google/android/datatransport/runtime/z/j/n0;->a(Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/z/j/n0;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->f:Ljavax/inject/Provider;

    .line 7
    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/c;->a()Lcom/google/android/datatransport/runtime/a0/c;

    move-result-object p1

    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/d;->a()Lcom/google/android/datatransport/runtime/a0/d;

    move-result-object v0

    invoke-static {}, Lcom/google/android/datatransport/runtime/z/j/p0;->a()Lcom/google/android/datatransport/runtime/z/j/p0;

    move-result-object v1

    iget-object v2, p0, Lcom/google/android/datatransport/runtime/f;->e:Ljavax/inject/Provider;

    iget-object v3, p0, Lcom/google/android/datatransport/runtime/f;->f:Ljavax/inject/Provider;

    invoke-static {p1, v0, v1, v2, v3}, Lcom/google/android/datatransport/runtime/z/j/s0;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/z/j/s0;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/datatransport/runtime/dagger/internal/a;->b(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->g:Ljavax/inject/Provider;

    .line 8
    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/c;->a()Lcom/google/android/datatransport/runtime/a0/c;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/datatransport/runtime/z/g;->b(Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/z/g;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->h:Ljavax/inject/Provider;

    .line 9
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/f;->b:Ljavax/inject/Provider;

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/f;->g:Ljavax/inject/Provider;

    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/d;->a()Lcom/google/android/datatransport/runtime/a0/d;

    move-result-object v2

    invoke-static {v0, v1, p1, v2}, Lcom/google/android/datatransport/runtime/z/i;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/z/i;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->i:Ljavax/inject/Provider;

    .line 10
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/f;->a:Ljavax/inject/Provider;

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/f;->d:Ljavax/inject/Provider;

    iget-object v2, p0, Lcom/google/android/datatransport/runtime/f;->g:Ljavax/inject/Provider;

    invoke-static {v0, v1, p1, v2, v2}, Lcom/google/android/datatransport/runtime/z/d;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/z/d;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->j:Ljavax/inject/Provider;

    .line 11
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/f;->b:Ljavax/inject/Provider;

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/f;->d:Ljavax/inject/Provider;

    iget-object v5, p0, Lcom/google/android/datatransport/runtime/f;->g:Ljavax/inject/Provider;

    iget-object v3, p0, Lcom/google/android/datatransport/runtime/f;->i:Ljavax/inject/Provider;

    iget-object v4, p0, Lcom/google/android/datatransport/runtime/f;->a:Ljavax/inject/Provider;

    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/c;->a()Lcom/google/android/datatransport/runtime/a0/c;

    move-result-object v6

    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/d;->a()Lcom/google/android/datatransport/runtime/a0/d;

    move-result-object v7

    iget-object v8, p0, Lcom/google/android/datatransport/runtime/f;->g:Ljavax/inject/Provider;

    move-object v2, v5

    invoke-static/range {v0 .. v8}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/u;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/u;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->k:Ljavax/inject/Provider;

    .line 12
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/f;->a:Ljavax/inject/Provider;

    iget-object v0, p0, Lcom/google/android/datatransport/runtime/f;->g:Ljavax/inject/Provider;

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/f;->i:Ljavax/inject/Provider;

    invoke-static {p1, v0, v1, v0}, Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/w;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/scheduling/jobscheduling/w;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->l:Ljavax/inject/Provider;

    .line 13
    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/c;->a()Lcom/google/android/datatransport/runtime/a0/c;

    move-result-object p1

    invoke-static {}, Lcom/google/android/datatransport/runtime/a0/d;->a()Lcom/google/android/datatransport/runtime/a0/d;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/datatransport/runtime/f;->j:Ljavax/inject/Provider;

    iget-object v2, p0, Lcom/google/android/datatransport/runtime/f;->k:Ljavax/inject/Provider;

    iget-object v3, p0, Lcom/google/android/datatransport/runtime/f;->l:Ljavax/inject/Provider;

    invoke-static {p1, v0, v1, v2, v3}, Lcom/google/android/datatransport/runtime/v;->a(Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;Ljavax/inject/Provider;)Lcom/google/android/datatransport/runtime/v;

    move-result-object p1

    invoke-static {p1}, Lcom/google/android/datatransport/runtime/dagger/internal/a;->b(Ljavax/inject/Provider;)Ljavax/inject/Provider;

    move-result-object p1

    iput-object p1, p0, Lcom/google/android/datatransport/runtime/f;->m:Ljavax/inject/Provider;

    return-void
.end method


# virtual methods
.method a()Lcom/google/android/datatransport/runtime/z/j/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/f;->g:Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/datatransport/runtime/z/j/j0;

    return-object v0
.end method

.method b()Lcom/google/android/datatransport/runtime/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/f;->m:Ljavax/inject/Provider;

    invoke-interface {v0}, Ljavax/inject/Provider;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/android/datatransport/runtime/t;

    return-object v0
.end method
