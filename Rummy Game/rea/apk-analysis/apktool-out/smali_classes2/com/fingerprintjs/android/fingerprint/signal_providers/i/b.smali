.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/e;
.source "InstalledAppsSignalGroupProvider.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/e<",
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

.field private final c:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;


# direct methods
.method public constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/b0;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V
    .locals 1

    const-string v0, "packageManagerDataSource"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hasher"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p3}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;-><init>(I)V

    .line 2
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 3
    new-instance p2, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;

    .line 4
    invoke-interface {p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/b0;->b()Ljava/util/List;

    move-result-object p3

    .line 5
    invoke-interface {p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/b0;->a()Ljava/util/List;

    move-result-object p1

    .line 6
    invoke-direct {p2, p3, p1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;-><init>(Ljava/util/List;Ljava/util/List;)V

    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;

    return-void
.end method

.method private final e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/a0;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;->a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private final f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/a0;",
            ">;>;>;"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v0, v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    .line 1
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;->a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/a;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    invoke-static {v0}, Lkotlin/collections/m;->k([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public b(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;
    .locals 3

    const-string v0, "stabilityLevel"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 2
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->d()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->f()Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->f()Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;->e()Ljava/util/List;

    move-result-object p1

    sget-object v1, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->UNIQUE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    invoke-virtual {p0, p1, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    .line 6
    :goto_0
    invoke-interface {v0, p1}, Lcom/fingerprintjs/android/fingerprint/j/b/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
