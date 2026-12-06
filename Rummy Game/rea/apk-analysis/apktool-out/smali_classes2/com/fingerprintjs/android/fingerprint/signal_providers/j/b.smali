.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/e;
.source "OsBuildSignalGroupProvider.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/e<",
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

.field private final c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;


# direct methods
.method public constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/y;Lcom/fingerprintjs/android/fingerprint/info_providers/f;Lcom/fingerprintjs/android/fingerprint/info_providers/l;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V
    .locals 9

    const-string v0, "osBuildInfoProvider"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceSecurityInfoProvider"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hasher"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p5}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;-><init>(I)V

    .line 2
    iput-object p4, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 3
    new-instance p4, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    .line 4
    invoke-interface {p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/y;->d()Ljava/lang/String;

    move-result-object v2

    .line 5
    invoke-interface {p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/y;->a()Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-interface {p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/y;->c()Ljava/lang/String;

    move-result-object v4

    .line 7
    invoke-interface {p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/y;->e()Ljava/lang/String;

    move-result-object v5

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 8
    :cond_0
    invoke-interface {p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/f;->a()Ljava/util/List;

    move-result-object p1

    :goto_0
    if-nez p1, :cond_1

    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object p1

    :cond_1
    move-object v6, p1

    .line 9
    invoke-interface {p3}, Lcom/fingerprintjs/android/fingerprint/info_providers/l;->a()Ljava/lang/String;

    move-result-object v7

    .line 10
    invoke-interface {p3}, Lcom/fingerprintjs/android/fingerprint/info_providers/l;->b()Ljava/util/List;

    move-result-object v8

    move-object v1, p4

    .line 11
    invoke-direct/range {v1 .. v8}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V

    iput-object p4, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    return-void
.end method

.method private final e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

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
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    const/4 v0, 0x6

    new-array v0, v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    .line 1
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->m()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->l()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 4
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    .line 5
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->n()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 6
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 7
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
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 2
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->d()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->f()Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->f()Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 5
    :cond_1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;->e()Ljava/util/List;

    move-result-object v1

    .line 6
    :goto_0
    invoke-virtual {p0, v1, p1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lcom/fingerprintjs/android/fingerprint/j/b/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
