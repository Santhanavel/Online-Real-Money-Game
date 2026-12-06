.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/b;
.source "DeviceIdRawData.kt"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "androidId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/b;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->c:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->a:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic b(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->b:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic c(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->c:Ljava/lang/String;

    return-object p0
.end method


# virtual methods
.method public final d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->a:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$a;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$a;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->b:Ljava/lang/String;

    if-nez v1, :cond_0

    const-string v1, ""

    .line 3
    :cond_0
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$b;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$b;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final f()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;->c:Ljava/lang/String;

    if-nez v1, :cond_0

    const-string v1, ""

    .line 3
    :cond_0
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$c;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b$c;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/f/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method
