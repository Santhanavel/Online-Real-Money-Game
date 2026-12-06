.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/e;
.source "DeviceIdProvider.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/e<",
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;",
        ">;"
    }
.end annotation


# instance fields
.field private final b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;


# direct methods
.method public constructor <init>(Lcom/fingerprintjs/android/fingerprint/i/b;Lcom/fingerprintjs/android/fingerprint/i/a;Lcom/fingerprintjs/android/fingerprint/i/c;I)V
    .locals 1

    const-string v0, "gsfIdProvider"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "androidIdProvider"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mediaDrmIdProvider"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p4}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;-><init>(I)V

    .line 2
    new-instance p4, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    .line 3
    invoke-virtual {p2}, Lcom/fingerprintjs/android/fingerprint/i/a;->b()Ljava/lang/String;

    move-result-object p2

    .line 4
    invoke-virtual {p1}, Lcom/fingerprintjs/android/fingerprint/i/b;->b()Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-virtual {p3}, Lcom/fingerprintjs/android/fingerprint/i/c;->b()Ljava/lang/String;

    move-result-object p3

    .line 6
    invoke-direct {p4, p2, p1, p3}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object p4, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    return-void
.end method

.method private final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v0

    goto :goto_1

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v0

    .line 4
    :goto_1
    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method private final g()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v3, 0x0

    if-eqz v0, :cond_1

    move-object v0, v3

    goto :goto_1

    .line 2
    :cond_1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 3
    :goto_1
    iget-object v4, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v4}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->f()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v4

    invoke-virtual {v4}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-nez v4, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    if-eqz v1, :cond_3

    goto :goto_3

    .line 4
    :cond_3
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->f()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Ljava/lang/String;

    :goto_3
    if-nez v0, :cond_5

    if-nez v3, :cond_4

    .line 5
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/d;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_4

    :cond_4
    move-object v0, v3

    :cond_5
    :goto_4
    return-object v0
.end method


# virtual methods
.method public b(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;
    .locals 1

    const-string v0, "stabilityLevel"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->d()I

    move-result p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_2

    const/4 v0, 0x2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    if-eq p1, v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->g()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 3
    :cond_0
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->g()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 4
    :cond_1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->f()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_2
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->f()Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public e()Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;->b:Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;

    return-object v0
.end method
