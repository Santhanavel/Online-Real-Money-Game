.class public final Lcom/fingerprintjs/android/fingerprint/c;
.super Ljava/lang/Object;
.source "Configuration.kt"


# instance fields
.field private final a:I

.field private final b:Lcom/fingerprintjs/android/fingerprint/j/b/a;


# direct methods
.method public constructor <init>(ILcom/fingerprintjs/android/fingerprint/j/b/a;)V
    .locals 1

    const-string v0, "hasher"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lcom/fingerprintjs/android/fingerprint/c;->a:I

    .line 3
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/c;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    return-void
.end method

.method public synthetic constructor <init>(ILcom/fingerprintjs/android/fingerprint/j/b/a;ILkotlin/u/d/g;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    new-instance p2, Lcom/fingerprintjs/android/fingerprint/j/b/b;

    invoke-direct {p2}, Lcom/fingerprintjs/android/fingerprint/j/b/b;-><init>()V

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/fingerprintjs/android/fingerprint/c;-><init>(ILcom/fingerprintjs/android/fingerprint/j/b/a;)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/fingerprintjs/android/fingerprint/j/b/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/c;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fingerprintjs/android/fingerprint/c;->a:I

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/fingerprintjs/android/fingerprint/c;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/fingerprintjs/android/fingerprint/c;

    iget v1, p0, Lcom/fingerprintjs/android/fingerprint/c;->a:I

    iget v3, p1, Lcom/fingerprintjs/android/fingerprint/c;->a:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/c;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    iget-object p1, p1, Lcom/fingerprintjs/android/fingerprint/c;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Lcom/fingerprintjs/android/fingerprint/c;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/c;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Configuration(version="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/fingerprintjs/android/fingerprint/c;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", hasher="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/c;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
