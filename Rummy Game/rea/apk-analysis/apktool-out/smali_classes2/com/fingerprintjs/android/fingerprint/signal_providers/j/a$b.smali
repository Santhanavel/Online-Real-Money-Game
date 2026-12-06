.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$b;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.source "OsBuildRawData.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
        "Ljava/util/List<",
        "+",
        "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/util/List;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const-string v4, "codecsList"

    const-string v5, "Codecs list"

    move-object v0, p0

    move-object v3, p2

    move-object v6, p3

    .line 1
    invoke-direct/range {v0 .. v6}, Lcom/fingerprintjs/android/fingerprint/signal_providers/a;-><init>(ILjava/lang/Integer;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f()Ljava/util/List;

    move-result-object v1

    .line 3
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/fingerprintjs/android/fingerprint/info_providers/v;

    .line 4
    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/info_providers/v;->b()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/info_providers/v;->a()Ljava/util/List;

    move-result-object v2

    .line 6
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 7
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 8
    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "sb.toString()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method
