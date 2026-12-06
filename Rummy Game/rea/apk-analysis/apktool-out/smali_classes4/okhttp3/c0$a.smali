.class public final Lokhttp3/c0$a;
.super Ljava/lang/Object;
.source "OkHttpClient.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/c0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private A:I

.field private B:I

.field private C:J

.field private D:Lokhttp3/internal/connection/i;

.field private a:Lokhttp3/r;

.field private b:Lokhttp3/l;

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/y;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/y;",
            ">;"
        }
    .end annotation
.end field

.field private e:Lokhttp3/u$b;

.field private f:Z

.field private g:Lokhttp3/c;

.field private h:Z

.field private i:Z

.field private j:Lokhttp3/p;

.field private k:Lokhttp3/d;

.field private l:Lokhttp3/t;

.field private m:Ljava/net/Proxy;

.field private n:Ljava/net/ProxySelector;

.field private o:Lokhttp3/c;

.field private p:Ljavax/net/SocketFactory;

.field private q:Ljavax/net/ssl/SSLSocketFactory;

.field private r:Ljavax/net/ssl/X509TrustManager;

.field private s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/m;",
            ">;"
        }
    .end annotation
.end field

.field private t:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lokhttp3/Protocol;",
            ">;"
        }
    .end annotation
.end field

.field private u:Ljavax/net/ssl/HostnameVerifier;

.field private v:Lokhttp3/h;

.field private w:Lokhttp3/k0/l/c;

.field private x:I

.field private y:I

.field private z:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lokhttp3/r;

    invoke-direct {v0}, Lokhttp3/r;-><init>()V

    iput-object v0, p0, Lokhttp3/c0$a;->a:Lokhttp3/r;

    .line 3
    new-instance v0, Lokhttp3/l;

    invoke-direct {v0}, Lokhttp3/l;-><init>()V

    iput-object v0, p0, Lokhttp3/c0$a;->b:Lokhttp3/l;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lokhttp3/c0$a;->c:Ljava/util/List;

    .line 5
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lokhttp3/c0$a;->d:Ljava/util/List;

    .line 6
    sget-object v0, Lokhttp3/u;->a:Lokhttp3/u;

    invoke-static {v0}, Lokhttp3/k0/c;->e(Lokhttp3/u;)Lokhttp3/u$b;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->e:Lokhttp3/u$b;

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lokhttp3/c0$a;->f:Z

    .line 8
    sget-object v1, Lokhttp3/c;->a:Lokhttp3/c;

    iput-object v1, p0, Lokhttp3/c0$a;->g:Lokhttp3/c;

    .line 9
    iput-boolean v0, p0, Lokhttp3/c0$a;->h:Z

    .line 10
    iput-boolean v0, p0, Lokhttp3/c0$a;->i:Z

    .line 11
    sget-object v0, Lokhttp3/p;->a:Lokhttp3/p;

    iput-object v0, p0, Lokhttp3/c0$a;->j:Lokhttp3/p;

    .line 12
    sget-object v0, Lokhttp3/t;->a:Lokhttp3/t;

    iput-object v0, p0, Lokhttp3/c0$a;->l:Lokhttp3/t;

    .line 13
    sget-object v0, Lokhttp3/c;->a:Lokhttp3/c;

    iput-object v0, p0, Lokhttp3/c0$a;->o:Lokhttp3/c;

    .line 14
    invoke-static {}, Ljavax/net/SocketFactory;->getDefault()Ljavax/net/SocketFactory;

    move-result-object v0

    const-string v1, "SocketFactory.getDefault()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lokhttp3/c0$a;->p:Ljavax/net/SocketFactory;

    .line 15
    sget-object v0, Lokhttp3/c0;->V:Lokhttp3/c0$b;

    invoke-virtual {v0}, Lokhttp3/c0$b;->a()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->s:Ljava/util/List;

    .line 16
    sget-object v0, Lokhttp3/c0;->V:Lokhttp3/c0$b;

    invoke-virtual {v0}, Lokhttp3/c0$b;->b()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->t:Ljava/util/List;

    .line 17
    sget-object v0, Lokhttp3/k0/l/d;->a:Lokhttp3/k0/l/d;

    iput-object v0, p0, Lokhttp3/c0$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 18
    sget-object v0, Lokhttp3/h;->c:Lokhttp3/h;

    iput-object v0, p0, Lokhttp3/c0$a;->v:Lokhttp3/h;

    const/16 v0, 0x2710

    .line 19
    iput v0, p0, Lokhttp3/c0$a;->y:I

    .line 20
    iput v0, p0, Lokhttp3/c0$a;->z:I

    .line 21
    iput v0, p0, Lokhttp3/c0$a;->A:I

    const-wide/16 v0, 0x400

    .line 22
    iput-wide v0, p0, Lokhttp3/c0$a;->C:J

    return-void
.end method

.method public constructor <init>(Lokhttp3/c0;)V
    .locals 2

    const-string v0, "okHttpClient"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-direct {p0}, Lokhttp3/c0$a;-><init>()V

    .line 24
    invoke-virtual {p1}, Lokhttp3/c0;->n()Lokhttp3/r;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->a:Lokhttp3/r;

    .line 25
    invoke-virtual {p1}, Lokhttp3/c0;->k()Lokhttp3/l;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->b:Lokhttp3/l;

    .line 26
    iget-object v0, p0, Lokhttp3/c0$a;->c:Ljava/util/List;

    invoke-virtual {p1}, Lokhttp3/c0;->u()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/collections/m;->u(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 27
    iget-object v0, p0, Lokhttp3/c0$a;->d:Ljava/util/List;

    invoke-virtual {p1}, Lokhttp3/c0;->x()Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/collections/m;->u(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    .line 28
    invoke-virtual {p1}, Lokhttp3/c0;->p()Lokhttp3/u$b;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->e:Lokhttp3/u$b;

    .line 29
    invoke-virtual {p1}, Lokhttp3/c0;->J()Z

    move-result v0

    iput-boolean v0, p0, Lokhttp3/c0$a;->f:Z

    .line 30
    invoke-virtual {p1}, Lokhttp3/c0;->e()Lokhttp3/c;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->g:Lokhttp3/c;

    .line 31
    invoke-virtual {p1}, Lokhttp3/c0;->q()Z

    move-result v0

    iput-boolean v0, p0, Lokhttp3/c0$a;->h:Z

    .line 32
    invoke-virtual {p1}, Lokhttp3/c0;->r()Z

    move-result v0

    iput-boolean v0, p0, Lokhttp3/c0$a;->i:Z

    .line 33
    invoke-virtual {p1}, Lokhttp3/c0;->m()Lokhttp3/p;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->j:Lokhttp3/p;

    .line 34
    invoke-virtual {p1}, Lokhttp3/c0;->f()Lokhttp3/d;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->k:Lokhttp3/d;

    .line 35
    invoke-virtual {p1}, Lokhttp3/c0;->o()Lokhttp3/t;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->l:Lokhttp3/t;

    .line 36
    invoke-virtual {p1}, Lokhttp3/c0;->C()Ljava/net/Proxy;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->m:Ljava/net/Proxy;

    .line 37
    invoke-virtual {p1}, Lokhttp3/c0;->E()Ljava/net/ProxySelector;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->n:Ljava/net/ProxySelector;

    .line 38
    invoke-virtual {p1}, Lokhttp3/c0;->D()Lokhttp3/c;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->o:Lokhttp3/c;

    .line 39
    invoke-virtual {p1}, Lokhttp3/c0;->K()Ljavax/net/SocketFactory;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->p:Ljavax/net/SocketFactory;

    .line 40
    invoke-static {p1}, Lokhttp3/c0;->d(Lokhttp3/c0;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->q:Ljavax/net/ssl/SSLSocketFactory;

    .line 41
    invoke-virtual {p1}, Lokhttp3/c0;->P()Ljavax/net/ssl/X509TrustManager;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->r:Ljavax/net/ssl/X509TrustManager;

    .line 42
    invoke-virtual {p1}, Lokhttp3/c0;->l()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->s:Ljava/util/List;

    .line 43
    invoke-virtual {p1}, Lokhttp3/c0;->B()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->t:Ljava/util/List;

    .line 44
    invoke-virtual {p1}, Lokhttp3/c0;->t()Ljavax/net/ssl/HostnameVerifier;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 45
    invoke-virtual {p1}, Lokhttp3/c0;->i()Lokhttp3/h;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->v:Lokhttp3/h;

    .line 46
    invoke-virtual {p1}, Lokhttp3/c0;->h()Lokhttp3/k0/l/c;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0$a;->w:Lokhttp3/k0/l/c;

    .line 47
    invoke-virtual {p1}, Lokhttp3/c0;->g()I

    move-result v0

    iput v0, p0, Lokhttp3/c0$a;->x:I

    .line 48
    invoke-virtual {p1}, Lokhttp3/c0;->j()I

    move-result v0

    iput v0, p0, Lokhttp3/c0$a;->y:I

    .line 49
    invoke-virtual {p1}, Lokhttp3/c0;->I()I

    move-result v0

    iput v0, p0, Lokhttp3/c0$a;->z:I

    .line 50
    invoke-virtual {p1}, Lokhttp3/c0;->O()I

    move-result v0

    iput v0, p0, Lokhttp3/c0$a;->A:I

    .line 51
    invoke-virtual {p1}, Lokhttp3/c0;->A()I

    move-result v0

    iput v0, p0, Lokhttp3/c0$a;->B:I

    .line 52
    invoke-virtual {p1}, Lokhttp3/c0;->v()J

    move-result-wide v0

    iput-wide v0, p0, Lokhttp3/c0$a;->C:J

    .line 53
    invoke-virtual {p1}, Lokhttp3/c0;->s()Lokhttp3/internal/connection/i;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    return-void
.end method


# virtual methods
.method public final A()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lokhttp3/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->c:Ljava/util/List;

    return-object v0
.end method

.method public final B()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lokhttp3/c0$a;->C:J

    return-wide v0
.end method

.method public final C()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lokhttp3/y;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->d:Ljava/util/List;

    return-object v0
.end method

.method public final D()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0$a;->B:I

    return v0
.end method

.method public final E()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lokhttp3/Protocol;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->t:Ljava/util/List;

    return-object v0
.end method

.method public final F()Ljava/net/Proxy;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->m:Ljava/net/Proxy;

    return-object v0
.end method

.method public final G()Lokhttp3/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->o:Lokhttp3/c;

    return-object v0
.end method

.method public final H()Ljava/net/ProxySelector;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->n:Ljava/net/ProxySelector;

    return-object v0
.end method

.method public final I()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0$a;->z:I

    return v0
.end method

.method public final J()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/c0$a;->f:Z

    return v0
.end method

.method public final K()Lokhttp3/internal/connection/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    return-object v0
.end method

.method public final L()Ljavax/net/SocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->p:Ljavax/net/SocketFactory;

    return-object v0
.end method

.method public final M()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->q:Ljavax/net/ssl/SSLSocketFactory;

    return-object v0
.end method

.method public final N()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0$a;->A:I

    return v0
.end method

.method public final O()Ljavax/net/ssl/X509TrustManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->r:Ljavax/net/ssl/X509TrustManager;

    return-object v0
.end method

.method public final P(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "hostnameVerifier"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->u:Ljavax/net/ssl/HostnameVerifier;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    .line 3
    :cond_0
    iput-object p1, p0, Lokhttp3/c0$a;->u:Ljavax/net/ssl/HostnameVerifier;

    return-object p0
.end method

.method public final Q(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "interval"

    .line 1
    invoke-static {v0, p1, p2, p3}, Lokhttp3/k0/c;->h(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result p1

    iput p1, p0, Lokhttp3/c0$a;->B:I

    return-object p0
.end method

.method public final R(Ljava/util/List;)Lokhttp3/c0$a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lokhttp3/Protocol;",
            ">;)",
            "Lokhttp3/c0$a;"
        }
    .end annotation

    const-string v0, "protocols"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Lkotlin/collections/m;->c0(Ljava/util/Collection;)Ljava/util/List;

    move-result-object p1

    .line 2
    sget-object v0, Lokhttp3/Protocol;->H2_PRIOR_KNOWLEDGE:Lokhttp3/Protocol;

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    sget-object v0, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_9

    .line 3
    sget-object v0, Lokhttp3/Protocol;->H2_PRIOR_KNOWLEDGE:Lokhttp3/Protocol;

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-gt v0, v2, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    if-eqz v1, :cond_8

    .line 4
    sget-object v0, Lokhttp3/Protocol;->HTTP_1_0:Lokhttp3/Protocol;

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    xor-int/2addr v0, v2

    if-eqz v0, :cond_7

    if-eqz p1, :cond_6

    const/4 v0, 0x0

    .line 5
    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    xor-int/2addr v1, v2

    if-eqz v1, :cond_5

    .line 6
    sget-object v1, Lokhttp3/Protocol;->SPDY_3:Lokhttp3/Protocol;

    invoke-interface {p1, v1}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 7
    iget-object v1, p0, Lokhttp3/c0$a;->t:Ljava/util/List;

    invoke-static {p1, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    xor-int/2addr v1, v2

    if-eqz v1, :cond_4

    .line 8
    iput-object v0, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    .line 9
    :cond_4
    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    const-string v0, "Collections.unmodifiableList(protocolsCopy)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lokhttp3/c0$a;->t:Ljava/util/List;

    return-object p0

    .line 10
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "protocols must not contain null"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Protocol?>"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "protocols must not contain http/1.0: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 12
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 13
    :cond_8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "protocols containing h2_prior_knowledge cannot use other protocols: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 14
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 15
    :cond_9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "protocols must contain h2_prior_knowledge or http/1.1: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 16
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final S(Ljava/net/Proxy;)Lokhttp3/c0$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->m:Ljava/net/Proxy;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    .line 3
    :cond_0
    iput-object p1, p0, Lokhttp3/c0$a;->m:Ljava/net/Proxy;

    return-object p0
.end method

.method public final T(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timeout"

    .line 1
    invoke-static {v0, p1, p2, p3}, Lokhttp3/k0/c;->h(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result p1

    iput p1, p0, Lokhttp3/c0$a;->z:I

    return-object p0
.end method

.method public final U(Z)Lokhttp3/c0$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lokhttp3/c0$a;->f:Z

    return-object p0
.end method

.method public final V(Ljavax/net/SocketFactory;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "socketFactory"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v0, p1, Ljavax/net/ssl/SSLSocketFactory;

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lokhttp3/c0$a;->p:Ljavax/net/SocketFactory;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    .line 4
    :cond_0
    iput-object p1, p0, Lokhttp3/c0$a;->p:Ljavax/net/SocketFactory;

    return-object p0

    .line 5
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "socketFactory instanceof SSLSocketFactory"

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final W(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "sslSocketFactory"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trustManager"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->q:Ljavax/net/ssl/SSLSocketFactory;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-nez v0, :cond_0

    iget-object v0, p0, Lokhttp3/c0$a;->r:Ljavax/net/ssl/X509TrustManager;

    invoke-static {p2, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    .line 3
    :cond_1
    iput-object p1, p0, Lokhttp3/c0$a;->q:Ljavax/net/ssl/SSLSocketFactory;

    .line 4
    sget-object p1, Lokhttp3/k0/l/c;->a:Lokhttp3/k0/l/c$a;

    invoke-virtual {p1, p2}, Lokhttp3/k0/l/c$a;->a(Ljavax/net/ssl/X509TrustManager;)Lokhttp3/k0/l/c;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/c0$a;->w:Lokhttp3/k0/l/c;

    .line 5
    iput-object p2, p0, Lokhttp3/c0$a;->r:Ljavax/net/ssl/X509TrustManager;

    return-object p0
.end method

.method public final X(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timeout"

    .line 1
    invoke-static {v0, p1, p2, p3}, Lokhttp3/k0/c;->h(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result p1

    iput p1, p0, Lokhttp3/c0$a;->A:I

    return-object p0
.end method

.method public final a(Lokhttp3/y;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "interceptor"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->c:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public final b(Lokhttp3/y;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "interceptor"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->d:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public final c()Lokhttp3/c0;
    .locals 1

    .line 1
    new-instance v0, Lokhttp3/c0;

    invoke-direct {v0, p0}, Lokhttp3/c0;-><init>(Lokhttp3/c0$a;)V

    return-object v0
.end method

.method public final d(Lokhttp3/d;)Lokhttp3/c0$a;
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/c0$a;->k:Lokhttp3/d;

    return-object p0
.end method

.method public final e(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timeout"

    .line 1
    invoke-static {v0, p1, p2, p3}, Lokhttp3/k0/c;->h(Ljava/lang/String;JLjava/util/concurrent/TimeUnit;)I

    move-result p1

    iput p1, p0, Lokhttp3/c0$a;->y:I

    return-object p0
.end method

.method public final f(Lokhttp3/l;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "connectionPool"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lokhttp3/c0$a;->b:Lokhttp3/l;

    return-object p0
.end method

.method public final g(Ljava/util/List;)Lokhttp3/c0$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lokhttp3/m;",
            ">;)",
            "Lokhttp3/c0$a;"
        }
    .end annotation

    const-string v0, "connectionSpecs"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->s:Ljava/util/List;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lokhttp3/c0$a;->D:Lokhttp3/internal/connection/i;

    .line 3
    :cond_0
    invoke-static {p1}, Lokhttp3/k0/c;->Q(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/c0$a;->s:Ljava/util/List;

    return-object p0
.end method

.method public final h(Lokhttp3/p;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "cookieJar"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lokhttp3/c0$a;->j:Lokhttp3/p;

    return-object p0
.end method

.method public final i(Lokhttp3/u;)Lokhttp3/c0$a;
    .locals 1

    const-string v0, "eventListener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Lokhttp3/k0/c;->e(Lokhttp3/u;)Lokhttp3/u$b;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/c0$a;->e:Lokhttp3/u$b;

    return-object p0
.end method

.method public final j(Z)Lokhttp3/c0$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lokhttp3/c0$a;->h:Z

    return-object p0
.end method

.method public final k(Z)Lokhttp3/c0$a;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lokhttp3/c0$a;->i:Z

    return-object p0
.end method

.method public final l()Lokhttp3/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->g:Lokhttp3/c;

    return-object v0
.end method

.method public final m()Lokhttp3/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->k:Lokhttp3/d;

    return-object v0
.end method

.method public final n()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0$a;->x:I

    return v0
.end method

.method public final o()Lokhttp3/k0/l/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->w:Lokhttp3/k0/l/c;

    return-object v0
.end method

.method public final p()Lokhttp3/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->v:Lokhttp3/h;

    return-object v0
.end method

.method public final q()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0$a;->y:I

    return v0
.end method

.method public final r()Lokhttp3/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->b:Lokhttp3/l;

    return-object v0
.end method

.method public final s()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lokhttp3/m;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->s:Ljava/util/List;

    return-object v0
.end method

.method public final t()Lokhttp3/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->j:Lokhttp3/p;

    return-object v0
.end method

.method public final u()Lokhttp3/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->a:Lokhttp3/r;

    return-object v0
.end method

.method public final v()Lokhttp3/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->l:Lokhttp3/t;

    return-object v0
.end method

.method public final w()Lokhttp3/u$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->e:Lokhttp3/u$b;

    return-object v0
.end method

.method public final x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/c0$a;->h:Z

    return v0
.end method

.method public final y()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/c0$a;->i:Z

    return v0
.end method

.method public final z()Ljavax/net/ssl/HostnameVerifier;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0$a;->u:Ljavax/net/ssl/HostnameVerifier;

    return-object v0
.end method
