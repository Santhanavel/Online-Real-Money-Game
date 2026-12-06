.class public final Lcom/nimbusds/jose/jwk/f;
.super Ljava/lang/Object;
.source "KeyType.java"

# interfaces
.implements Ld2/a/b/b;
.implements Ljava/io/Serializable;


# static fields
.field public static final b:Lcom/nimbusds/jose/jwk/f;

.field public static final c:Lcom/nimbusds/jose/jwk/f;

.field public static final d:Lcom/nimbusds/jose/jwk/f;

.field public static final e:Lcom/nimbusds/jose/jwk/f;


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/nimbusds/jose/jwk/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "EC"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/jwk/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/jwk/f;->b:Lcom/nimbusds/jose/jwk/f;

    .line 2
    new-instance v0, Lcom/nimbusds/jose/jwk/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->REQUIRED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "RSA"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/jwk/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/jwk/f;->c:Lcom/nimbusds/jose/jwk/f;

    .line 3
    new-instance v0, Lcom/nimbusds/jose/jwk/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "oct"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/jwk/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/jwk/f;->d:Lcom/nimbusds/jose/jwk/f;

    .line 4
    new-instance v0, Lcom/nimbusds/jose/jwk/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "OKP"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/jwk/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/jwk/f;->e:Lcom/nimbusds/jose/jwk/f;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 2
    iput-object p1, p0, Lcom/nimbusds/jose/jwk/f;->a:Ljava/lang/String;

    return-void

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "The key type value must not be null"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static b(Ljava/lang/String;)Lcom/nimbusds/jose/jwk/f;
    .locals 2

    .line 1
    sget-object v0, Lcom/nimbusds/jose/jwk/f;->b:Lcom/nimbusds/jose/jwk/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/jwk/f;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget-object p0, Lcom/nimbusds/jose/jwk/f;->b:Lcom/nimbusds/jose/jwk/f;

    return-object p0

    .line 3
    :cond_0
    sget-object v0, Lcom/nimbusds/jose/jwk/f;->c:Lcom/nimbusds/jose/jwk/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/jwk/f;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    sget-object p0, Lcom/nimbusds/jose/jwk/f;->c:Lcom/nimbusds/jose/jwk/f;

    return-object p0

    .line 5
    :cond_1
    sget-object v0, Lcom/nimbusds/jose/jwk/f;->d:Lcom/nimbusds/jose/jwk/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/jwk/f;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    sget-object p0, Lcom/nimbusds/jose/jwk/f;->d:Lcom/nimbusds/jose/jwk/f;

    return-object p0

    .line 7
    :cond_2
    sget-object v0, Lcom/nimbusds/jose/jwk/f;->e:Lcom/nimbusds/jose/jwk/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/jwk/f;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 8
    sget-object p0, Lcom/nimbusds/jose/jwk/f;->e:Lcom/nimbusds/jose/jwk/f;

    return-object p0

    .line 9
    :cond_3
    new-instance v0, Lcom/nimbusds/jose/jwk/f;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/nimbusds/jose/jwk/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/nimbusds/jose/jwk/f;->a:Ljava/lang/String;

    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/nimbusds/jose/jwk/f;->a:Ljava/lang/String;

    invoke-static {v1}, Ld2/a/b/d;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x22

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    instance-of v0, p1, Lcom/nimbusds/jose/jwk/f;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/nimbusds/jose/jwk/f;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/nimbusds/jose/jwk/f;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/nimbusds/jose/jwk/f;->a:Ljava/lang/String;

    return-object v0
.end method
