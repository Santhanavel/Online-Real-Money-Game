.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/c;
.super Ljava/lang/Object;
.source "RawData.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/fingerprintjs/android/fingerprint/signal_providers/c$a;
    }
.end annotation


# direct methods
.method public static final a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "*>;>;",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;",
            ")",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "*>;>;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "stabilityLevel"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    .line 3
    sget-object v3, Lcom/fingerprintjs/android/fingerprint/signal_providers/c$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    aget v3, v3, v4

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v3, v5, :cond_5

    const/4 v6, 0x2

    if-eq v3, v6, :cond_2

    const/4 v2, 0x3

    if-ne v3, v2, :cond_1

    :goto_1
    const/4 v4, 0x1

    goto :goto_3

    .line 4
    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    .line 5
    :cond_2
    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    move-result-object v3

    sget-object v6, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    if-ne v3, v6, :cond_3

    const/4 v3, 0x1

    goto :goto_2

    :cond_3
    const/4 v3, 0x0

    :goto_2
    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    move-result-object v2

    sget-object v6, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    if-ne v2, v6, :cond_4

    const/4 v4, 0x1

    :cond_4
    or-int/2addr v4, v3

    goto :goto_3

    .line 6
    :cond_5
    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    move-result-object v2

    sget-object v3, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    if-ne v2, v3, :cond_6

    goto :goto_1

    :cond_6
    :goto_3
    if-eqz v4, :cond_0

    .line 7
    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_7
    return-object v0
.end method
