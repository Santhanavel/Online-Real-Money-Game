.class public final Llive/hms/video/sdk/managers/r;
.super Ljava/lang/Object;
.source "TrackDegradationManager.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/sdk/managers/r$b;,
        Llive/hms/video/sdk/managers/r$a;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/e/p;

.field private final b:Lkotlinx/coroutines/flow/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

.field private final d:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Llive/hms/video/a/d/j;

.field private final f:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Ljava/lang/Boolean;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private g:Llive/hms/video/a/d/m;

.field private h:Lkotlinx/coroutines/o0;

.field private final i:Ljava/lang/String;

.field private j:Llive/hms/video/sdk/managers/DegradationRunState;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;Lkotlinx/coroutines/flow/x;Llive/hms/video/sdk/managers/local/muteonphonecall/a;Lkotlin/u/c/l;Llive/hms/video/a/d/j;Lkotlin/u/c/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/p;",
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/a;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;",
            "Llive/hms/video/a/d/j;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    const-string v0, "store"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flow"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "centralTrackStatus"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fireUpdates"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "subscribeDegradationAnalyticsGenerator"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "indicateSubscribeDegradationActive"

    invoke-static {p6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/r;->a:Llive/hms/video/e/p;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/managers/r;->b:Lkotlinx/coroutines/flow/x;

    .line 4
    iput-object p3, p0, Llive/hms/video/sdk/managers/r;->c:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    .line 5
    iput-object p4, p0, Llive/hms/video/sdk/managers/r;->d:Lkotlin/u/c/l;

    .line 6
    iput-object p5, p0, Llive/hms/video/sdk/managers/r;->e:Llive/hms/video/a/d/j;

    .line 7
    iput-object p6, p0, Llive/hms/video/sdk/managers/r;->f:Lkotlin/u/c/l;

    const-string p1, "TrackDegradationManager"

    .line 8
    iput-object p1, p0, Llive/hms/video/sdk/managers/r;->i:Ljava/lang/String;

    .line 9
    sget-object p1, Llive/hms/video/sdk/managers/DegradationRunState;->RUNNING:Llive/hms/video/sdk/managers/DegradationRunState;

    iput-object p1, p0, Llive/hms/video/sdk/managers/r;->j:Llive/hms/video/sdk/managers/DegradationRunState;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/sdk/managers/r;)Llive/hms/video/sdk/managers/local/muteonphonecall/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/r;->c:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/sdk/managers/r;)Llive/hms/video/sdk/managers/DegradationRunState;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/sdk/managers/r;->x()Llive/hms/video/sdk/managers/DegradationRunState;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/sdk/managers/r;)Lkotlin/u/c/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/r;->d:Lkotlin/u/c/l;

    return-object p0
.end method

.method public static final synthetic f(Llive/hms/video/sdk/managers/r;)Lkotlinx/coroutines/flow/x;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/r;->b:Lkotlinx/coroutines/flow/x;

    return-object p0
.end method

.method public static final synthetic g(Llive/hms/video/sdk/managers/r;)Lkotlin/u/c/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/r;->f:Lkotlin/u/c/l;

    return-object p0
.end method

.method public static final synthetic l(Llive/hms/video/sdk/managers/r;)Llive/hms/video/e/p;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/r;->a:Llive/hms/video/e/p;

    return-object p0
.end method

.method public static final synthetic m(Llive/hms/video/sdk/managers/r;)Llive/hms/video/a/d/j;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/r;->e:Llive/hms/video/a/d/j;

    return-object p0
.end method

.method public static final synthetic p(Llive/hms/video/sdk/managers/r;Llive/hms/video/a/d/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/managers/r;->g:Llive/hms/video/a/d/m;

    return-void
.end method

.method private final s(Llive/hms/video/sdk/models/z/e;)Z
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-nez p1, :cond_1

    :cond_0
    const/4 p1, 0x0

    goto :goto_0

    .line 1
    :cond_1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/e;->d()Z

    move-result p1

    if-ne p1, v1, :cond_0

    const/4 p1, 0x1

    :goto_0
    if-eqz p1, :cond_4

    .line 2
    iget-object p1, p0, Llive/hms/video/sdk/managers/r;->a:Llive/hms/video/e/p;

    invoke-virtual {p1}, Llive/hms/video/e/p;->l()Llive/hms/video/e/u/a;

    move-result-object p1

    if-nez p1, :cond_3

    :cond_2
    const/4 p1, 0x0

    goto :goto_1

    :cond_3
    sget-object v2, Llive/hms/video/e/u/b$a;->b:Llive/hms/video/e/u/b$a;

    invoke-virtual {p1, v2}, Llive/hms/video/e/u/a;->a(Llive/hms/video/e/u/b;)Z

    move-result p1

    if-ne p1, v1, :cond_2

    const/4 p1, 0x1

    :goto_1
    if-nez p1, :cond_4

    const/4 v0, 0x1

    :cond_4
    return v0
.end method

.method private final w(Llive/hms/video/sdk/models/z/e;)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/r;->close()V

    .line 2
    invoke-direct {p0, p1}, Llive/hms/video/sdk/managers/r;->s(Llive/hms/video/sdk/models/z/e;)Z

    move-result v0

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Llive/hms/video/sdk/managers/r;->i:Ljava/lang/String;

    const-string v1, "Received degradation params, starting track degradation "

    .line 4
    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 5
    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object v0

    invoke-static {v0}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v0

    .line 7
    iget-object v1, p0, Llive/hms/video/sdk/managers/r;->i:Ljava/lang/String;

    invoke-static {v1}, Llive/hms/video/utils/f;->a(Ljava/lang/String;)Lkotlinx/coroutines/j0;

    move-result-object v2

    const/4 v3, 0x0

    new-instance v4, Llive/hms/video/sdk/managers/r$c;

    const/4 v1, 0x0

    invoke-direct {v4, p0, p1, v0, v1}, Llive/hms/video/sdk/managers/r$c;-><init>(Llive/hms/video/sdk/managers/r;Llive/hms/video/sdk/models/z/e;Lkotlinx/coroutines/o0;Lkotlin/t/d;)V

    const/4 v5, 0x2

    const/4 v6, 0x0

    move-object v1, v0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    .line 8
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    .line 9
    iput-object v0, p0, Llive/hms/video/sdk/managers/r;->h:Lkotlinx/coroutines/o0;

    goto :goto_0

    .line 10
    :cond_1
    iget-object v0, p0, Llive/hms/video/sdk/managers/r;->i:Ljava/lang/String;

    const-string v1, "Params were null or invalid: "

    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method private final x()Llive/hms/video/sdk/managers/DegradationRunState;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/r;->j:Llive/hms/video/sdk/managers/DegradationRunState;

    return-object v0
.end method


# virtual methods
.method public close()V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/r;->g:Llive/hms/video/a/d/m;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/a/d/m;->close()V

    .line 2
    :goto_0
    iget-object v0, p0, Llive/hms/video/sdk/managers/r;->h:Lkotlinx/coroutines/o0;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {v0, v2, v1, v2}, Lkotlinx/coroutines/p0;->c(Lkotlinx/coroutines/o0;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public final y()V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/r;->a:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->x()Llive/hms/video/sdk/models/z/e;

    move-result-object v0

    .line 2
    invoke-direct {p0, v0}, Llive/hms/video/sdk/managers/r;->w(Llive/hms/video/sdk/models/z/e;)V

    return-void
.end method

.method public final z(Llive/hms/video/sdk/managers/DegradationRunState;)V
    .locals 1

    const-string v0, "state"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/managers/r;->j:Llive/hms/video/sdk/managers/DegradationRunState;

    return-void
.end method
