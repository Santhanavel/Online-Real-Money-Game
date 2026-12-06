.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/b;
.source "OsBuildRawData.kt"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ljava/lang/String;

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lkotlin/k<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lkotlin/k<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;)V"
        }
    .end annotation

    const-string v0, "fingerprint"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "androidVersion"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkVersion"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kernelVersion"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "codecList"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "encryptionStatus"

    invoke-static {p6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "securityProvidersData"

    invoke-static {p7, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/b;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c:Ljava/lang/String;

    .line 5
    iput-object p4, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d:Ljava/lang/String;

    .line 6
    iput-object p5, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->e:Ljava/util/List;

    .line 7
    iput-object p6, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->g:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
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
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$a;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$a;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->e:Ljava/util/List;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$b;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$b;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/util/List;)V

    return-object v2
.end method

.method public final c()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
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
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$c;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$c;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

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
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$d;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$d;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b:Ljava/lang/String;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->e:Ljava/util/List;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->e:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->g:Ljava/util/List;

    iget-object p1, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->g:Ljava/util/List;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final f()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/v;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->e:Ljava/util/List;

    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f:Ljava/lang/String;

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->e:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->g:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d:Ljava/lang/String;

    return-object v0
.end method

.method public final j()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c:Ljava/lang/String;

    return-object v0
.end method

.method public final k()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/k<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->g:Ljava/util/List;

    return-object v0
.end method

.method public final l()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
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
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$e;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$e;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final m()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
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
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$f;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$f;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final n()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/List<",
            "Lkotlin/k<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->g:Ljava/util/List;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$g;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a$g;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/util/List;)V

    return-object v2
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "OsBuildRawData(fingerprint="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", androidVersion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", sdkVersion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", kernelVersion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", codecList="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->e:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", encryptionStatus="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->f:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", securityProvidersData="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/a;->g:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
