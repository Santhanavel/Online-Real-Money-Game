.class public final Lcom/fingerprintjs/android/fingerprint/h;
.super Ljava/lang/Object;
.source "FingerprinterImpl.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/f;


# instance fields
.field private final a:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;

.field private final b:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;

.field private final c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

.field private final d:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;

.field private final e:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;

.field private final f:Lcom/fingerprintjs/android/fingerprint/c;

.field private final g:Ljava/util/concurrent/ExecutorService;

.field private h:Lcom/fingerprintjs/android/fingerprint/d;

.field private i:Lcom/fingerprintjs/android/fingerprint/e;


# direct methods
.method public constructor <init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;Lcom/fingerprintjs/android/fingerprint/c;)V
    .locals 1

    const-string v0, "hardwareSignalProvider"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "osBuildSignalProvider"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceIdProvider"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "installedAppsSignalProvider"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceStateSignalProvider"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    invoke-static {p6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/h;->a:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;

    .line 3
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/h;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;

    .line 4
    iput-object p3, p0, Lcom/fingerprintjs/android/fingerprint/h;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

    .line 5
    iput-object p4, p0, Lcom/fingerprintjs/android/fingerprint/h;->d:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;

    .line 6
    iput-object p5, p0, Lcom/fingerprintjs/android/fingerprint/h;->e:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;

    .line 7
    iput-object p6, p0, Lcom/fingerprintjs/android/fingerprint/h;->f:Lcom/fingerprintjs/android/fingerprint/c;

    .line 8
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    const-string p2, "newSingleThreadExecutor()"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/h;->g:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public static final synthetic c(Lcom/fingerprintjs/android/fingerprint/h;)Lcom/fingerprintjs/android/fingerprint/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/h;->f:Lcom/fingerprintjs/android/fingerprint/c;

    return-object p0
.end method

.method private final d(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Lkotlin/u/c/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;",
            "Lkotlin/u/c/l<",
            "-",
            "Lcom/fingerprintjs/android/fingerprint/e;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/h;->i:Lcom/fingerprintjs/android/fingerprint/e;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/h;->g:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lcom/fingerprintjs/android/fingerprint/b;

    invoke-direct {v1, p2, p0, p1}, Lcom/fingerprintjs/android/fingerprint/b;-><init>(Lkotlin/u/c/l;Lcom/fingerprintjs/android/fingerprint/h;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 3
    :cond_0
    invoke-interface {p2, v0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final e(Lkotlin/u/c/l;Lcom/fingerprintjs/android/fingerprint/h;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)V
    .locals 2

    const-string v0, "$listener"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$stabilityLevel"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    iget-object v1, p1, Lcom/fingerprintjs/android/fingerprint/h;->a:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;

    invoke-virtual {v1, p2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->b(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    iget-object v1, p1, Lcom/fingerprintjs/android/fingerprint/h;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;

    invoke-virtual {v1, p2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->b(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    iget-object v1, p1, Lcom/fingerprintjs/android/fingerprint/h;->e:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;

    invoke-virtual {v1, p2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->b(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    iget-object v1, p1, Lcom/fingerprintjs/android/fingerprint/h;->d:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;

    invoke-virtual {v1, p2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->b(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    new-instance p2, Lcom/fingerprintjs/android/fingerprint/h$a;

    invoke-direct {p2, p1, v0}, Lcom/fingerprintjs/android/fingerprint/h$a;-><init>(Lcom/fingerprintjs/android/fingerprint/h;Ljava/lang/StringBuilder;)V

    .line 7
    invoke-interface {p0, p2}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private static final f(Lcom/fingerprintjs/android/fingerprint/h;Lkotlin/u/c/l;)V
    .locals 5

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$listener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/d;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/h;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-static {v1, v2, v3, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->c(Lcom/fingerprintjs/android/fingerprint/signal_providers/e;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 3
    iget-object v2, p0, Lcom/fingerprintjs/android/fingerprint/h;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    move-result-object v2

    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v2

    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 4
    iget-object v3, p0, Lcom/fingerprintjs/android/fingerprint/h;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

    invoke-virtual {v3}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    move-result-object v3

    invoke-virtual {v3}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v3

    invoke-virtual {v3}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 5
    iget-object v4, p0, Lcom/fingerprintjs/android/fingerprint/h;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

    invoke-virtual {v4}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    move-result-object v4

    invoke-virtual {v4}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->f()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v4

    invoke-virtual {v4}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 6
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/fingerprintjs/android/fingerprint/d;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iput-object v0, p0, Lcom/fingerprintjs/android/fingerprint/h;->h:Lcom/fingerprintjs/android/fingerprint/d;

    .line 8
    invoke-interface {p1, v0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public static synthetic h(Lcom/fingerprintjs/android/fingerprint/h;Lkotlin/u/c/l;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/fingerprintjs/android/fingerprint/h;->f(Lcom/fingerprintjs/android/fingerprint/h;Lkotlin/u/c/l;)V

    return-void
.end method

.method public static synthetic i(Lkotlin/u/c/l;Lcom/fingerprintjs/android/fingerprint/h;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/fingerprintjs/android/fingerprint/h;->e(Lkotlin/u/c/l;Lcom/fingerprintjs/android/fingerprint/h;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)V

    return-void
.end method


# virtual methods
.method public a(Lkotlin/u/c/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-",
            "Lcom/fingerprintjs/android/fingerprint/e;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    const-string v0, "listener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    invoke-virtual {p0, v0, p1}, Lcom/fingerprintjs/android/fingerprint/h;->g(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Lkotlin/u/c/l;)V

    return-void
.end method

.method public b(Lkotlin/u/c/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-",
            "Lcom/fingerprintjs/android/fingerprint/d;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    const-string v0, "listener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/h;->h:Lcom/fingerprintjs/android/fingerprint/d;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/h;->g:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lcom/fingerprintjs/android/fingerprint/a;

    invoke-direct {v1, p0, p1}, Lcom/fingerprintjs/android/fingerprint/a;-><init>(Lcom/fingerprintjs/android/fingerprint/h;Lkotlin/u/c/l;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 3
    :cond_0
    invoke-interface {p1, v0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public g(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Lkotlin/u/c/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;",
            "Lkotlin/u/c/l<",
            "-",
            "Lcom/fingerprintjs/android/fingerprint/e;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    const-string v0, "stabilityLevel"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/fingerprintjs/android/fingerprint/h;->d(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Lkotlin/u/c/l;)V

    return-void
.end method
