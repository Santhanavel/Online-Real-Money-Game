.class public final Lcom/nimbusds/jose/f;
.super Lcom/nimbusds/jose/a;
.source "JWEAlgorithm.java"


# static fields
.field public static final c:Lcom/nimbusds/jose/f;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final d:Lcom/nimbusds/jose/f;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final e:Lcom/nimbusds/jose/f;

.field public static final f:Lcom/nimbusds/jose/f;

.field public static final g:Lcom/nimbusds/jose/f;

.field public static final h:Lcom/nimbusds/jose/f;

.field public static final i:Lcom/nimbusds/jose/f;

.field public static final j:Lcom/nimbusds/jose/f;

.field public static final k:Lcom/nimbusds/jose/f;

.field public static final l:Lcom/nimbusds/jose/f;

.field public static final m:Lcom/nimbusds/jose/f;

.field public static final n:Lcom/nimbusds/jose/f;

.field public static final o:Lcom/nimbusds/jose/f;

.field public static final p:Lcom/nimbusds/jose/f;

.field public static final q:Lcom/nimbusds/jose/f;

.field public static final r:Lcom/nimbusds/jose/f;

.field public static final s:Lcom/nimbusds/jose/f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->REQUIRED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "RSA1_5"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->c:Lcom/nimbusds/jose/f;

    .line 2
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "RSA-OAEP"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->d:Lcom/nimbusds/jose/f;

    .line 3
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "RSA-OAEP-256"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->e:Lcom/nimbusds/jose/f;

    .line 4
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "A128KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->f:Lcom/nimbusds/jose/f;

    .line 5
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "A192KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->g:Lcom/nimbusds/jose/f;

    .line 6
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "A256KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->h:Lcom/nimbusds/jose/f;

    .line 7
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "dir"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->i:Lcom/nimbusds/jose/f;

    .line 8
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "ECDH-ES"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->j:Lcom/nimbusds/jose/f;

    .line 9
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "ECDH-ES+A128KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->k:Lcom/nimbusds/jose/f;

    .line 10
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "ECDH-ES+A192KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->l:Lcom/nimbusds/jose/f;

    .line 11
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "ECDH-ES+A256KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->m:Lcom/nimbusds/jose/f;

    .line 12
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "A128GCMKW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->n:Lcom/nimbusds/jose/f;

    .line 13
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "A192GCMKW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->o:Lcom/nimbusds/jose/f;

    .line 14
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "A256GCMKW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->p:Lcom/nimbusds/jose/f;

    .line 15
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "PBES2-HS256+A128KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->q:Lcom/nimbusds/jose/f;

    .line 16
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "PBES2-HS384+A192KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->r:Lcom/nimbusds/jose/f;

    .line 17
    new-instance v0, Lcom/nimbusds/jose/f;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "PBES2-HS512+A256KW"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/f;->s:Lcom/nimbusds/jose/f;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/nimbusds/jose/a;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/nimbusds/jose/a;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    return-void
.end method

.method public static b(Ljava/lang/String;)Lcom/nimbusds/jose/f;
    .locals 1

    .line 1
    sget-object v0, Lcom/nimbusds/jose/f;->c:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget-object p0, Lcom/nimbusds/jose/f;->c:Lcom/nimbusds/jose/f;

    return-object p0

    .line 3
    :cond_0
    sget-object v0, Lcom/nimbusds/jose/f;->d:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    sget-object p0, Lcom/nimbusds/jose/f;->d:Lcom/nimbusds/jose/f;

    return-object p0

    .line 5
    :cond_1
    sget-object v0, Lcom/nimbusds/jose/f;->e:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    sget-object p0, Lcom/nimbusds/jose/f;->e:Lcom/nimbusds/jose/f;

    return-object p0

    .line 7
    :cond_2
    sget-object v0, Lcom/nimbusds/jose/f;->f:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 8
    sget-object p0, Lcom/nimbusds/jose/f;->f:Lcom/nimbusds/jose/f;

    return-object p0

    .line 9
    :cond_3
    sget-object v0, Lcom/nimbusds/jose/f;->g:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 10
    sget-object p0, Lcom/nimbusds/jose/f;->g:Lcom/nimbusds/jose/f;

    return-object p0

    .line 11
    :cond_4
    sget-object v0, Lcom/nimbusds/jose/f;->h:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 12
    sget-object p0, Lcom/nimbusds/jose/f;->h:Lcom/nimbusds/jose/f;

    return-object p0

    .line 13
    :cond_5
    sget-object v0, Lcom/nimbusds/jose/f;->i:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 14
    sget-object p0, Lcom/nimbusds/jose/f;->i:Lcom/nimbusds/jose/f;

    return-object p0

    .line 15
    :cond_6
    sget-object v0, Lcom/nimbusds/jose/f;->j:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 16
    sget-object p0, Lcom/nimbusds/jose/f;->j:Lcom/nimbusds/jose/f;

    return-object p0

    .line 17
    :cond_7
    sget-object v0, Lcom/nimbusds/jose/f;->k:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 18
    sget-object p0, Lcom/nimbusds/jose/f;->k:Lcom/nimbusds/jose/f;

    return-object p0

    .line 19
    :cond_8
    sget-object v0, Lcom/nimbusds/jose/f;->l:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    .line 20
    sget-object p0, Lcom/nimbusds/jose/f;->l:Lcom/nimbusds/jose/f;

    return-object p0

    .line 21
    :cond_9
    sget-object v0, Lcom/nimbusds/jose/f;->m:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    .line 22
    sget-object p0, Lcom/nimbusds/jose/f;->m:Lcom/nimbusds/jose/f;

    return-object p0

    .line 23
    :cond_a
    sget-object v0, Lcom/nimbusds/jose/f;->n:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    .line 24
    sget-object p0, Lcom/nimbusds/jose/f;->n:Lcom/nimbusds/jose/f;

    return-object p0

    .line 25
    :cond_b
    sget-object v0, Lcom/nimbusds/jose/f;->o:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    .line 26
    sget-object p0, Lcom/nimbusds/jose/f;->o:Lcom/nimbusds/jose/f;

    return-object p0

    .line 27
    :cond_c
    sget-object v0, Lcom/nimbusds/jose/f;->p:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    .line 28
    sget-object p0, Lcom/nimbusds/jose/f;->p:Lcom/nimbusds/jose/f;

    return-object p0

    .line 29
    :cond_d
    sget-object v0, Lcom/nimbusds/jose/f;->q:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    .line 30
    sget-object p0, Lcom/nimbusds/jose/f;->q:Lcom/nimbusds/jose/f;

    return-object p0

    .line 31
    :cond_e
    sget-object v0, Lcom/nimbusds/jose/f;->r:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    .line 32
    sget-object p0, Lcom/nimbusds/jose/f;->r:Lcom/nimbusds/jose/f;

    return-object p0

    .line 33
    :cond_f
    sget-object v0, Lcom/nimbusds/jose/f;->s:Lcom/nimbusds/jose/f;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    .line 34
    sget-object p0, Lcom/nimbusds/jose/f;->s:Lcom/nimbusds/jose/f;

    return-object p0

    .line 35
    :cond_10
    new-instance v0, Lcom/nimbusds/jose/f;

    invoke-direct {v0, p0}, Lcom/nimbusds/jose/f;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
