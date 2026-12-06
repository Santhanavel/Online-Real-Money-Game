.class public final Lcom/nimbusds/jose/g;
.super Lcom/nimbusds/jose/a;
.source "JWSAlgorithm.java"


# static fields
.field public static final c:Lcom/nimbusds/jose/g;

.field public static final d:Lcom/nimbusds/jose/g;

.field public static final e:Lcom/nimbusds/jose/g;

.field public static final f:Lcom/nimbusds/jose/g;

.field public static final g:Lcom/nimbusds/jose/g;

.field public static final h:Lcom/nimbusds/jose/g;

.field public static final i:Lcom/nimbusds/jose/g;

.field public static final j:Lcom/nimbusds/jose/g;

.field public static final k:Lcom/nimbusds/jose/g;

.field public static final l:Lcom/nimbusds/jose/g;

.field public static final m:Lcom/nimbusds/jose/g;

.field public static final n:Lcom/nimbusds/jose/g;

.field public static final o:Lcom/nimbusds/jose/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->REQUIRED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "HS256"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->c:Lcom/nimbusds/jose/g;

    .line 2
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "HS384"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->d:Lcom/nimbusds/jose/g;

    .line 3
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "HS512"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->e:Lcom/nimbusds/jose/g;

    .line 4
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "RS256"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->f:Lcom/nimbusds/jose/g;

    .line 5
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "RS384"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->g:Lcom/nimbusds/jose/g;

    .line 6
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "RS512"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->h:Lcom/nimbusds/jose/g;

    .line 7
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->RECOMMENDED:Lcom/nimbusds/jose/Requirement;

    const-string v2, "ES256"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->i:Lcom/nimbusds/jose/g;

    .line 8
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "ES384"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->j:Lcom/nimbusds/jose/g;

    .line 9
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "ES512"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->k:Lcom/nimbusds/jose/g;

    .line 10
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "PS256"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->l:Lcom/nimbusds/jose/g;

    .line 11
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "PS384"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->m:Lcom/nimbusds/jose/g;

    .line 12
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "PS512"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->n:Lcom/nimbusds/jose/g;

    .line 13
    new-instance v0, Lcom/nimbusds/jose/g;

    sget-object v1, Lcom/nimbusds/jose/Requirement;->OPTIONAL:Lcom/nimbusds/jose/Requirement;

    const-string v2, "EdDSA"

    invoke-direct {v0, v2, v1}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;Lcom/nimbusds/jose/Requirement;)V

    sput-object v0, Lcom/nimbusds/jose/g;->o:Lcom/nimbusds/jose/g;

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

.method public static b(Ljava/lang/String;)Lcom/nimbusds/jose/g;
    .locals 1

    .line 1
    sget-object v0, Lcom/nimbusds/jose/g;->c:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    sget-object p0, Lcom/nimbusds/jose/g;->c:Lcom/nimbusds/jose/g;

    return-object p0

    .line 3
    :cond_0
    sget-object v0, Lcom/nimbusds/jose/g;->d:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    sget-object p0, Lcom/nimbusds/jose/g;->d:Lcom/nimbusds/jose/g;

    return-object p0

    .line 5
    :cond_1
    sget-object v0, Lcom/nimbusds/jose/g;->e:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 6
    sget-object p0, Lcom/nimbusds/jose/g;->e:Lcom/nimbusds/jose/g;

    return-object p0

    .line 7
    :cond_2
    sget-object v0, Lcom/nimbusds/jose/g;->f:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    .line 8
    sget-object p0, Lcom/nimbusds/jose/g;->f:Lcom/nimbusds/jose/g;

    return-object p0

    .line 9
    :cond_3
    sget-object v0, Lcom/nimbusds/jose/g;->g:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 10
    sget-object p0, Lcom/nimbusds/jose/g;->g:Lcom/nimbusds/jose/g;

    return-object p0

    .line 11
    :cond_4
    sget-object v0, Lcom/nimbusds/jose/g;->h:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 12
    sget-object p0, Lcom/nimbusds/jose/g;->h:Lcom/nimbusds/jose/g;

    return-object p0

    .line 13
    :cond_5
    sget-object v0, Lcom/nimbusds/jose/g;->i:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    .line 14
    sget-object p0, Lcom/nimbusds/jose/g;->i:Lcom/nimbusds/jose/g;

    return-object p0

    .line 15
    :cond_6
    sget-object v0, Lcom/nimbusds/jose/g;->j:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    .line 16
    sget-object p0, Lcom/nimbusds/jose/g;->j:Lcom/nimbusds/jose/g;

    return-object p0

    .line 17
    :cond_7
    sget-object v0, Lcom/nimbusds/jose/g;->k:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    .line 18
    sget-object p0, Lcom/nimbusds/jose/g;->k:Lcom/nimbusds/jose/g;

    return-object p0

    .line 19
    :cond_8
    sget-object v0, Lcom/nimbusds/jose/g;->l:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    .line 20
    sget-object p0, Lcom/nimbusds/jose/g;->l:Lcom/nimbusds/jose/g;

    return-object p0

    .line 21
    :cond_9
    sget-object v0, Lcom/nimbusds/jose/g;->m:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    .line 22
    sget-object p0, Lcom/nimbusds/jose/g;->m:Lcom/nimbusds/jose/g;

    return-object p0

    .line 23
    :cond_a
    sget-object v0, Lcom/nimbusds/jose/g;->n:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    .line 24
    sget-object p0, Lcom/nimbusds/jose/g;->n:Lcom/nimbusds/jose/g;

    return-object p0

    .line 25
    :cond_b
    sget-object v0, Lcom/nimbusds/jose/g;->o:Lcom/nimbusds/jose/g;

    invoke-virtual {v0}, Lcom/nimbusds/jose/a;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    .line 26
    sget-object p0, Lcom/nimbusds/jose/g;->o:Lcom/nimbusds/jose/g;

    return-object p0

    .line 27
    :cond_c
    new-instance v0, Lcom/nimbusds/jose/g;

    invoke-direct {v0, p0}, Lcom/nimbusds/jose/g;-><init>(Ljava/lang/String;)V

    return-object v0
.end method
