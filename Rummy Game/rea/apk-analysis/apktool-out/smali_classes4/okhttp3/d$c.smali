.class final Lokhttp3/d$c;
.super Ljava/lang/Object;
.source "Cache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# static fields
.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lokhttp3/w;

.field private final c:Ljava/lang/String;

.field private final d:Lokhttp3/Protocol;

.field private final e:I

.field private final f:Ljava/lang/String;

.field private final g:Lokhttp3/w;

.field private final h:Lokhttp3/v;

.field private final i:J

.field private final j:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lokhttp3/k0/j/h;->c:Lokhttp3/k0/j/h$a;

    invoke-virtual {v1}, Lokhttp3/k0/j/h$a;->g()Lokhttp3/k0/j/h;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/k0/j/h;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "-Sent-Millis"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lokhttp3/d$c;->k:Ljava/lang/String;

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lokhttp3/k0/j/h;->c:Lokhttp3/k0/j/h$a;

    invoke-virtual {v1}, Lokhttp3/k0/j/h$a;->g()Lokhttp3/k0/j/h;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/k0/j/h;->g()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "-Received-Millis"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lokhttp3/d$c;->l:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lf2/c0;)V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "rawSource"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    :try_start_0
    invoke-static {p1}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lokhttp3/d$c;->a:Ljava/lang/String;

    .line 4
    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lokhttp3/d$c;->c:Ljava/lang/String;

    .line 5
    new-instance v1, Lokhttp3/w$a;

    invoke-direct {v1}, Lokhttp3/w$a;-><init>()V

    .line 6
    sget-object v2, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {v2, v0}, Lokhttp3/d$b;->c(Lf2/h;)I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_0

    .line 7
    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lokhttp3/w$a;->b(Ljava/lang/String;)Lokhttp3/w$a;

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {v1}, Lokhttp3/w$a;->d()Lokhttp3/w;

    move-result-object v1

    iput-object v1, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    .line 9
    sget-object v1, Lokhttp3/k0/g/k;->d:Lokhttp3/k0/g/k$a;

    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lokhttp3/k0/g/k$a;->a(Ljava/lang/String;)Lokhttp3/k0/g/k;

    move-result-object v1

    .line 10
    iget-object v2, v1, Lokhttp3/k0/g/k;->a:Lokhttp3/Protocol;

    iput-object v2, p0, Lokhttp3/d$c;->d:Lokhttp3/Protocol;

    .line 11
    iget v2, v1, Lokhttp3/k0/g/k;->b:I

    iput v2, p0, Lokhttp3/d$c;->e:I

    .line 12
    iget-object v1, v1, Lokhttp3/k0/g/k;->c:Ljava/lang/String;

    iput-object v1, p0, Lokhttp3/d$c;->f:Ljava/lang/String;

    .line 13
    new-instance v1, Lokhttp3/w$a;

    invoke-direct {v1}, Lokhttp3/w$a;-><init>()V

    .line 14
    sget-object v2, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {v2, v0}, Lokhttp3/d$b;->c(Lf2/h;)I

    move-result v2

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v2, :cond_1

    .line 15
    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Lokhttp3/w$a;->b(Ljava/lang/String;)Lokhttp3/w$a;

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 16
    :cond_1
    sget-object v2, Lokhttp3/d$c;->k:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lokhttp3/w$a;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 17
    sget-object v4, Lokhttp3/d$c;->l:Ljava/lang/String;

    invoke-virtual {v1, v4}, Lokhttp3/w$a;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 18
    sget-object v5, Lokhttp3/d$c;->k:Ljava/lang/String;

    invoke-virtual {v1, v5}, Lokhttp3/w$a;->g(Ljava/lang/String;)Lokhttp3/w$a;

    .line 19
    sget-object v5, Lokhttp3/d$c;->l:Ljava/lang/String;

    invoke-virtual {v1, v5}, Lokhttp3/w$a;->g(Ljava/lang/String;)Lokhttp3/w$a;

    const-wide/16 v5, 0x0

    if-eqz v2, :cond_2

    .line 20
    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v7

    goto :goto_2

    :cond_2
    move-wide v7, v5

    :goto_2
    iput-wide v7, p0, Lokhttp3/d$c;->i:J

    if-eqz v4, :cond_3

    .line 21
    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5

    :cond_3
    iput-wide v5, p0, Lokhttp3/d$c;->j:J

    .line 22
    invoke-virtual {v1}, Lokhttp3/w$a;->d()Lokhttp3/w;

    move-result-object v1

    iput-object v1, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    .line 23
    invoke-direct {p0}, Lokhttp3/d$c;->a()Z

    move-result v1

    if-eqz v1, :cond_7

    .line 24
    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v1

    .line 25
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v2

    if-lez v2, :cond_4

    const/4 v3, 0x1

    :cond_4
    if-nez v3, :cond_6

    .line 26
    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v1

    .line 27
    sget-object v2, Lokhttp3/j;->t:Lokhttp3/j$b;

    invoke-virtual {v2, v1}, Lokhttp3/j$b;->b(Ljava/lang/String;)Lokhttp3/j;

    move-result-object v1

    .line 28
    invoke-direct {p0, v0}, Lokhttp3/d$c;->c(Lf2/h;)Ljava/util/List;

    move-result-object v2

    .line 29
    invoke-direct {p0, v0}, Lokhttp3/d$c;->c(Lf2/h;)Ljava/util/List;

    move-result-object v3

    .line 30
    invoke-interface {v0}, Lf2/h;->I()Z

    move-result v4

    if-nez v4, :cond_5

    .line 31
    sget-object v4, Lokhttp3/TlsVersion;->Companion:Lokhttp3/TlsVersion$a;

    invoke-interface {v0}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Lokhttp3/TlsVersion$a;->a(Ljava/lang/String;)Lokhttp3/TlsVersion;

    move-result-object v0

    goto :goto_3

    .line 32
    :cond_5
    sget-object v0, Lokhttp3/TlsVersion;->SSL_3_0:Lokhttp3/TlsVersion;

    .line 33
    :goto_3
    sget-object v4, Lokhttp3/v;->e:Lokhttp3/v$a;

    invoke-virtual {v4, v0, v1, v2, v3}, Lokhttp3/v$a;->b(Lokhttp3/TlsVersion;Lokhttp3/j;Ljava/util/List;Ljava/util/List;)Lokhttp3/v;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->h:Lokhttp3/v;

    goto :goto_4

    .line 34
    :cond_6
    new-instance v0, Ljava/io/IOException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "expected \"\" but was \""

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x22

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    const/4 v0, 0x0

    .line 35
    iput-object v0, p0, Lokhttp3/d$c;->h:Lokhttp3/v;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    :goto_4
    invoke-interface {p1}, Lf2/c0;->close()V

    return-void

    :catchall_0
    move-exception v0

    invoke-interface {p1}, Lf2/c0;->close()V

    throw v0
.end method

.method public constructor <init>(Lokhttp3/f0;)V
    .locals 2

    const-string v0, "response"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 37
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lokhttp3/f0;->J()Lokhttp3/d0;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/x;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->a:Ljava/lang/String;

    .line 38
    sget-object v0, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {v0, p1}, Lokhttp3/d$b;->f(Lokhttp3/f0;)Lokhttp3/w;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    .line 39
    invoke-virtual {p1}, Lokhttp3/f0;->J()Lokhttp3/d0;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->c:Ljava/lang/String;

    .line 40
    invoke-virtual {p1}, Lokhttp3/f0;->G()Lokhttp3/Protocol;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->d:Lokhttp3/Protocol;

    .line 41
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result v0

    iput v0, p0, Lokhttp3/d$c;->e:I

    .line 42
    invoke-virtual {p1}, Lokhttp3/f0;->z()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->f:Ljava/lang/String;

    .line 43
    invoke-virtual {p1}, Lokhttp3/f0;->x()Lokhttp3/w;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    .line 44
    invoke-virtual {p1}, Lokhttp3/f0;->m()Lokhttp3/v;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/d$c;->h:Lokhttp3/v;

    .line 45
    invoke-virtual {p1}, Lokhttp3/f0;->L()J

    move-result-wide v0

    iput-wide v0, p0, Lokhttp3/d$c;->i:J

    .line 46
    invoke-virtual {p1}, Lokhttp3/f0;->H()J

    move-result-wide v0

    iput-wide v0, p0, Lokhttp3/d$c;->j:J

    return-void
.end method

.method private final a()Z
    .locals 5

    .line 1
    iget-object v0, p0, Lokhttp3/d$c;->a:Ljava/lang/String;

    const-string v1, "https://"

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-static {v0, v1, v2, v3, v4}, Lkotlin/text/g;->B(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method private final c(Lf2/h;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/h;",
            ")",
            "Ljava/util/List<",
            "Ljava/security/cert/Certificate;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lokhttp3/d;->g:Lokhttp3/d$b;

    invoke-virtual {v0, p1}, Lokhttp3/d$b;->c(Lf2/h;)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    .line 2
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_0
    :try_start_0
    const-string v1, "X.509"

    .line 3
    invoke-static {v1}, Ljava/security/cert/CertificateFactory;->getInstance(Ljava/lang/String;)Ljava/security/cert/CertificateFactory;

    move-result-object v1

    .line 4
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v0, :cond_1

    .line 5
    invoke-interface {p1}, Lf2/h;->n0()Ljava/lang/String;

    move-result-object v4

    .line 6
    new-instance v5, Lf2/f;

    invoke-direct {v5}, Lf2/f;-><init>()V

    .line 7
    sget-object v6, Lf2/i;->e:Lf2/i$a;

    invoke-virtual {v6, v4}, Lf2/i$a;->a(Ljava/lang/String;)Lf2/i;

    move-result-object v4

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v5, v4}, Lf2/f;->N0(Lf2/i;)Lf2/f;

    .line 8
    invoke-virtual {v5}, Lf2/f;->H0()Ljava/io/InputStream;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/security/cert/CertificateFactory;->generateCertificate(Ljava/io/InputStream;)Ljava/security/cert/Certificate;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    return-object v2

    :catch_0
    move-exception p1

    .line 9
    new-instance v0, Ljava/io/IOException;

    invoke-virtual {p1}, Ljava/security/cert/CertificateException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private final e(Lf2/g;Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/g;",
            "Ljava/util/List<",
            "+",
            "Ljava/security/cert/Certificate;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    int-to-long v0, v0

    invoke-interface {p1, v0, v1}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v0

    const/16 v1, 0xa

    invoke-interface {v0, v1}, Lf2/g;->K(I)Lf2/g;

    const/4 v0, 0x0

    .line 2
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    :goto_0
    if-ge v0, v2, :cond_0

    .line 3
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/security/cert/Certificate;

    invoke-virtual {v3}, Ljava/security/cert/Certificate;->getEncoded()[B

    move-result-object v5

    .line 4
    sget-object v4, Lf2/i;->e:Lf2/i$a;

    const-string v3, "bytes"

    invoke-static {v5, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x3

    const/4 v9, 0x0

    invoke-static/range {v4 .. v9}, Lf2/i$a;->g(Lf2/i$a;[BIIILjava/lang/Object;)Lf2/i;

    move-result-object v3

    invoke-virtual {v3}, Lf2/i;->a()Ljava/lang/String;

    move-result-object v3

    .line 5
    invoke-interface {p1, v3}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v3

    invoke-interface {v3, v1}, Lf2/g;->K(I)Lf2/g;
    :try_end_0
    .catch Ljava/security/cert/CertificateEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void

    :catch_0
    move-exception p1

    .line 6
    new-instance p2, Ljava/io/IOException;

    invoke-virtual {p1}, Ljava/security/cert/CertificateEncodingException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final b(Lokhttp3/d0;Lokhttp3/f0;)Z
    .locals 2

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "response"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/d$c;->a:Ljava/lang/String;

    .line 2
    invoke-virtual {p1}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/x;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lokhttp3/d$c;->c:Ljava/lang/String;

    invoke-virtual {p1}, Lokhttp3/d0;->h()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lokhttp3/d;->g:Lokhttp3/d$b;

    .line 3
    iget-object v1, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    invoke-virtual {v0, p2, v1, p1}, Lokhttp3/d$b;->g(Lokhttp3/f0;Lokhttp3/w;Lokhttp3/d0;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final d(Lokhttp3/k0/e/d$c;)Lokhttp3/f0;
    .locals 5

    const-string v0, "snapshot"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    const-string v1, "Content-Type"

    invoke-virtual {v0, v1}, Lokhttp3/w;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    const-string v2, "Content-Length"

    invoke-virtual {v1, v2}, Lokhttp3/w;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 3
    new-instance v2, Lokhttp3/d0$a;

    invoke-direct {v2}, Lokhttp3/d0$a;-><init>()V

    .line 4
    iget-object v3, p0, Lokhttp3/d$c;->a:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 5
    iget-object v3, p0, Lokhttp3/d$c;->c:Ljava/lang/String;

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lokhttp3/d0$a;->g(Ljava/lang/String;Lokhttp3/e0;)Lokhttp3/d0$a;

    .line 6
    iget-object v3, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    invoke-virtual {v2, v3}, Lokhttp3/d0$a;->f(Lokhttp3/w;)Lokhttp3/d0$a;

    .line 7
    invoke-virtual {v2}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object v2

    .line 8
    new-instance v3, Lokhttp3/f0$a;

    invoke-direct {v3}, Lokhttp3/f0$a;-><init>()V

    .line 9
    invoke-virtual {v3, v2}, Lokhttp3/f0$a;->r(Lokhttp3/d0;)Lokhttp3/f0$a;

    .line 10
    iget-object v2, p0, Lokhttp3/d$c;->d:Lokhttp3/Protocol;

    invoke-virtual {v3, v2}, Lokhttp3/f0$a;->p(Lokhttp3/Protocol;)Lokhttp3/f0$a;

    .line 11
    iget v2, p0, Lokhttp3/d$c;->e:I

    invoke-virtual {v3, v2}, Lokhttp3/f0$a;->g(I)Lokhttp3/f0$a;

    .line 12
    iget-object v2, p0, Lokhttp3/d$c;->f:Ljava/lang/String;

    invoke-virtual {v3, v2}, Lokhttp3/f0$a;->m(Ljava/lang/String;)Lokhttp3/f0$a;

    .line 13
    iget-object v2, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    invoke-virtual {v3, v2}, Lokhttp3/f0$a;->k(Lokhttp3/w;)Lokhttp3/f0$a;

    .line 14
    new-instance v2, Lokhttp3/d$a;

    invoke-direct {v2, p1, v0, v1}, Lokhttp3/d$a;-><init>(Lokhttp3/k0/e/d$c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 15
    iget-object p1, p0, Lokhttp3/d$c;->h:Lokhttp3/v;

    invoke-virtual {v3, p1}, Lokhttp3/f0$a;->i(Lokhttp3/v;)Lokhttp3/f0$a;

    .line 16
    iget-wide v0, p0, Lokhttp3/d$c;->i:J

    invoke-virtual {v3, v0, v1}, Lokhttp3/f0$a;->s(J)Lokhttp3/f0$a;

    .line 17
    iget-wide v0, p0, Lokhttp3/d$c;->j:J

    invoke-virtual {v3, v0, v1}, Lokhttp3/f0$a;->q(J)Lokhttp3/f0$a;

    .line 18
    invoke-virtual {v3}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1

    return-object p1
.end method

.method public final f(Lokhttp3/k0/e/d$a;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "editor"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Lokhttp3/k0/e/d$a;->f(I)Lf2/a0;

    move-result-object p1

    invoke-static {p1}, Lf2/q;->c(Lf2/a0;)Lf2/g;

    move-result-object p1

    .line 2
    :try_start_0
    iget-object v1, p0, Lokhttp3/d$c;->a:Ljava/lang/String;

    invoke-interface {p1, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v1

    const/16 v2, 0xa

    invoke-interface {v1, v2}, Lf2/g;->K(I)Lf2/g;

    .line 3
    iget-object v1, p0, Lokhttp3/d$c;->c:Ljava/lang/String;

    invoke-interface {p1, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v1

    invoke-interface {v1, v2}, Lf2/g;->K(I)Lf2/g;

    .line 4
    iget-object v1, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    invoke-virtual {v1}, Lokhttp3/w;->size()I

    move-result v1

    int-to-long v3, v1

    invoke-interface {p1, v3, v4}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v1

    invoke-interface {v1, v2}, Lf2/g;->K(I)Lf2/g;

    .line 5
    iget-object v1, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    invoke-virtual {v1}, Lokhttp3/w;->size()I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v3, 0x0

    :goto_0
    const-string v4, ": "

    if-ge v3, v1, :cond_0

    .line 6
    :try_start_1
    iget-object v5, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    invoke-virtual {v5, v3}, Lokhttp3/w;->b(I)Ljava/lang/String;

    move-result-object v5

    invoke-interface {p1, v5}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v5

    .line 7
    invoke-interface {v5, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v4

    .line 8
    iget-object v5, p0, Lokhttp3/d$c;->b:Lokhttp3/w;

    invoke-virtual {v5, v3}, Lokhttp3/w;->h(I)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v5}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v4

    .line 9
    invoke-interface {v4, v2}, Lf2/g;->K(I)Lf2/g;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    .line 10
    :cond_0
    new-instance v1, Lokhttp3/k0/g/k;

    iget-object v3, p0, Lokhttp3/d$c;->d:Lokhttp3/Protocol;

    iget v5, p0, Lokhttp3/d$c;->e:I

    iget-object v6, p0, Lokhttp3/d$c;->f:Ljava/lang/String;

    invoke-direct {v1, v3, v5, v6}, Lokhttp3/k0/g/k;-><init>(Lokhttp3/Protocol;ILjava/lang/String;)V

    invoke-virtual {v1}, Lokhttp3/k0/g/k;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v1}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v1

    invoke-interface {v1, v2}, Lf2/g;->K(I)Lf2/g;

    .line 11
    iget-object v1, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    invoke-virtual {v1}, Lokhttp3/w;->size()I

    move-result v1

    add-int/lit8 v1, v1, 0x2

    int-to-long v5, v1

    invoke-interface {p1, v5, v6}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v1

    invoke-interface {v1, v2}, Lf2/g;->K(I)Lf2/g;

    .line 12
    iget-object v1, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    invoke-virtual {v1}, Lokhttp3/w;->size()I

    move-result v1

    :goto_1
    if-ge v0, v1, :cond_1

    .line 13
    iget-object v3, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    invoke-virtual {v3, v0}, Lokhttp3/w;->b(I)Ljava/lang/String;

    move-result-object v3

    invoke-interface {p1, v3}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v3

    .line 14
    invoke-interface {v3, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v3

    .line 15
    iget-object v5, p0, Lokhttp3/d$c;->g:Lokhttp3/w;

    invoke-virtual {v5, v0}, Lokhttp3/w;->h(I)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, v5}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v3

    .line 16
    invoke-interface {v3, v2}, Lf2/g;->K(I)Lf2/g;

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 17
    :cond_1
    sget-object v0, Lokhttp3/d$c;->k:Ljava/lang/String;

    invoke-interface {p1, v0}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v0

    .line 18
    invoke-interface {v0, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v0

    .line 19
    iget-wide v5, p0, Lokhttp3/d$c;->i:J

    invoke-interface {v0, v5, v6}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v0

    .line 20
    invoke-interface {v0, v2}, Lf2/g;->K(I)Lf2/g;

    .line 21
    sget-object v0, Lokhttp3/d$c;->l:Ljava/lang/String;

    invoke-interface {p1, v0}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v0

    .line 22
    invoke-interface {v0, v4}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v0

    .line 23
    iget-wide v3, p0, Lokhttp3/d$c;->j:J

    invoke-interface {v0, v3, v4}, Lf2/g;->D0(J)Lf2/g;

    move-result-object v0

    .line 24
    invoke-interface {v0, v2}, Lf2/g;->K(I)Lf2/g;

    .line 25
    invoke-direct {p0}, Lokhttp3/d$c;->a()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 26
    invoke-interface {p1, v2}, Lf2/g;->K(I)Lf2/g;

    .line 27
    iget-object v0, p0, Lokhttp3/d$c;->h:Lokhttp3/v;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lokhttp3/v;->a()Lokhttp3/j;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/j;->c()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v0

    invoke-interface {v0, v2}, Lf2/g;->K(I)Lf2/g;

    .line 28
    iget-object v0, p0, Lokhttp3/d$c;->h:Lokhttp3/v;

    invoke-virtual {v0}, Lokhttp3/v;->d()Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lokhttp3/d$c;->e(Lf2/g;Ljava/util/List;)V

    .line 29
    iget-object v0, p0, Lokhttp3/d$c;->h:Lokhttp3/v;

    invoke-virtual {v0}, Lokhttp3/v;->c()Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lokhttp3/d$c;->e(Lf2/g;Ljava/util/List;)V

    .line 30
    iget-object v0, p0, Lokhttp3/d$c;->h:Lokhttp3/v;

    invoke-virtual {v0}, Lokhttp3/v;->e()Lokhttp3/TlsVersion;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/TlsVersion;->javaName()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Lf2/g;->X(Ljava/lang/String;)Lf2/g;

    move-result-object v0

    invoke-interface {v0, v2}, Lf2/g;->K(I)Lf2/g;

    .line 31
    :cond_2
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v0, 0x0

    .line 32
    invoke-static {p1, v0}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :catchall_1
    move-exception v1

    invoke-static {p1, v0}, Lkotlin/io/a;->a(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1
.end method
