.class public Lokhttp3/c0;
.super Ljava/lang/Object;
.source "OkHttpClient.kt"

# interfaces
.implements Ljava/lang/Cloneable;
.implements Lokhttp3/f$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/c0$a;,
        Lokhttp3/c0$b;
    }
.end annotation


# static fields
.field private static final T:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/Protocol;",
            ">;"
        }
    .end annotation
.end field

.field private static final U:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/m;",
            ">;"
        }
    .end annotation
.end field

.field public static final V:Lokhttp3/c0$b;


# instance fields
.field private final A:I

.field private final B:I

.field private final C:J

.field private final S:Lokhttp3/internal/connection/i;

.field private final a:Lokhttp3/r;

.field private final b:Lokhttp3/l;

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

.field private final e:Lokhttp3/u$b;

.field private final f:Z

.field private final g:Lokhttp3/c;

.field private final h:Z

.field private final i:Z

.field private final j:Lokhttp3/p;

.field private final k:Lokhttp3/d;

.field private final l:Lokhttp3/t;

.field private final m:Ljava/net/Proxy;

.field private final n:Ljava/net/ProxySelector;

.field private final o:Lokhttp3/c;

.field private final p:Ljavax/net/SocketFactory;

.field private final q:Ljavax/net/ssl/SSLSocketFactory;

.field private final r:Ljavax/net/ssl/X509TrustManager;

.field private final s:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/m;",
            ">;"
        }
    .end annotation
.end field

.field private final t:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lokhttp3/Protocol;",
            ">;"
        }
    .end annotation
.end field

.field private final u:Ljavax/net/ssl/HostnameVerifier;

.field private final v:Lokhttp3/h;

.field private final w:Lokhttp3/k0/l/c;

.field private final x:I

.field private final y:I

.field private final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lokhttp3/c0$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lokhttp3/c0$b;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lokhttp3/c0;->V:Lokhttp3/c0$b;

    const/4 v0, 0x2

    new-array v1, v0, [Lokhttp3/Protocol;

    .line 1
    sget-object v2, Lokhttp3/Protocol;->HTTP_2:Lokhttp3/Protocol;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    sget-object v2, Lokhttp3/Protocol;->HTTP_1_1:Lokhttp3/Protocol;

    const/4 v4, 0x1

    aput-object v2, v1, v4

    invoke-static {v1}, Lokhttp3/k0/c;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lokhttp3/c0;->T:Ljava/util/List;

    new-array v0, v0, [Lokhttp3/m;

    .line 2
    sget-object v1, Lokhttp3/m;->g:Lokhttp3/m;

    aput-object v1, v0, v3

    sget-object v1, Lokhttp3/m;->i:Lokhttp3/m;

    aput-object v1, v0, v4

    .line 3
    invoke-static {v0}, Lokhttp3/k0/c;->t([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lokhttp3/c0;->U:Ljava/util/List;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 50
    new-instance v0, Lokhttp3/c0$a;

    invoke-direct {v0}, Lokhttp3/c0$a;-><init>()V

    invoke-direct {p0, v0}, Lokhttp3/c0;-><init>(Lokhttp3/c0$a;)V

    return-void
.end method

.method public constructor <init>(Lokhttp3/c0$a;)V
    .locals 3

    const-string v0, "builder"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Lokhttp3/c0$a;->u()Lokhttp3/r;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->a:Lokhttp3/r;

    .line 3
    invoke-virtual {p1}, Lokhttp3/c0$a;->r()Lokhttp3/l;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->b:Lokhttp3/l;

    .line 4
    invoke-virtual {p1}, Lokhttp3/c0$a;->A()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lokhttp3/k0/c;->Q(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->c:Ljava/util/List;

    .line 5
    invoke-virtual {p1}, Lokhttp3/c0$a;->C()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lokhttp3/k0/c;->Q(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->d:Ljava/util/List;

    .line 6
    invoke-virtual {p1}, Lokhttp3/c0$a;->w()Lokhttp3/u$b;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->e:Lokhttp3/u$b;

    .line 7
    invoke-virtual {p1}, Lokhttp3/c0$a;->J()Z

    move-result v0

    iput-boolean v0, p0, Lokhttp3/c0;->f:Z

    .line 8
    invoke-virtual {p1}, Lokhttp3/c0$a;->l()Lokhttp3/c;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->g:Lokhttp3/c;

    .line 9
    invoke-virtual {p1}, Lokhttp3/c0$a;->x()Z

    move-result v0

    iput-boolean v0, p0, Lokhttp3/c0;->h:Z

    .line 10
    invoke-virtual {p1}, Lokhttp3/c0$a;->y()Z

    move-result v0

    iput-boolean v0, p0, Lokhttp3/c0;->i:Z

    .line 11
    invoke-virtual {p1}, Lokhttp3/c0$a;->t()Lokhttp3/p;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->j:Lokhttp3/p;

    .line 12
    invoke-virtual {p1}, Lokhttp3/c0$a;->m()Lokhttp3/d;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->k:Lokhttp3/d;

    .line 13
    invoke-virtual {p1}, Lokhttp3/c0$a;->v()Lokhttp3/t;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->l:Lokhttp3/t;

    .line 14
    invoke-virtual {p1}, Lokhttp3/c0$a;->F()Ljava/net/Proxy;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->m:Ljava/net/Proxy;

    .line 15
    invoke-virtual {p1}, Lokhttp3/c0$a;->F()Ljava/net/Proxy;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v0, Lokhttp3/k0/k/a;->a:Lokhttp3/k0/k/a;

    goto :goto_1

    .line 16
    :cond_0
    invoke-virtual {p1}, Lokhttp3/c0$a;->H()Ljava/net/ProxySelector;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, Ljava/net/ProxySelector;->getDefault()Ljava/net/ProxySelector;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    sget-object v0, Lokhttp3/k0/k/a;->a:Lokhttp3/k0/k/a;

    .line 17
    :goto_1
    iput-object v0, p0, Lokhttp3/c0;->n:Ljava/net/ProxySelector;

    .line 18
    invoke-virtual {p1}, Lokhttp3/c0$a;->G()Lokhttp3/c;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->o:Lokhttp3/c;

    .line 19
    invoke-virtual {p1}, Lokhttp3/c0$a;->L()Ljavax/net/SocketFactory;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->p:Ljavax/net/SocketFactory;

    .line 20
    invoke-virtual {p1}, Lokhttp3/c0$a;->s()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->s:Ljava/util/List;

    .line 21
    invoke-virtual {p1}, Lokhttp3/c0$a;->E()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->t:Ljava/util/List;

    .line 22
    invoke-virtual {p1}, Lokhttp3/c0$a;->z()Ljavax/net/ssl/HostnameVerifier;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->u:Ljavax/net/ssl/HostnameVerifier;

    .line 23
    invoke-virtual {p1}, Lokhttp3/c0$a;->n()I

    move-result v0

    iput v0, p0, Lokhttp3/c0;->x:I

    .line 24
    invoke-virtual {p1}, Lokhttp3/c0$a;->q()I

    move-result v0

    iput v0, p0, Lokhttp3/c0;->y:I

    .line 25
    invoke-virtual {p1}, Lokhttp3/c0$a;->I()I

    move-result v0

    iput v0, p0, Lokhttp3/c0;->z:I

    .line 26
    invoke-virtual {p1}, Lokhttp3/c0$a;->N()I

    move-result v0

    iput v0, p0, Lokhttp3/c0;->A:I

    .line 27
    invoke-virtual {p1}, Lokhttp3/c0$a;->D()I

    move-result v0

    iput v0, p0, Lokhttp3/c0;->B:I

    .line 28
    invoke-virtual {p1}, Lokhttp3/c0$a;->B()J

    move-result-wide v0

    iput-wide v0, p0, Lokhttp3/c0;->C:J

    .line 29
    invoke-virtual {p1}, Lokhttp3/c0$a;->K()Lokhttp3/internal/connection/i;

    move-result-object v0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    new-instance v0, Lokhttp3/internal/connection/i;

    invoke-direct {v0}, Lokhttp3/internal/connection/i;-><init>()V

    :goto_2
    iput-object v0, p0, Lokhttp3/c0;->S:Lokhttp3/internal/connection/i;

    .line 30
    iget-object v0, p0, Lokhttp3/c0;->s:Ljava/util/List;

    .line 31
    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_3

    .line 32
    :cond_4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lokhttp3/m;

    .line 33
    invoke-virtual {v1}, Lokhttp3/m;->f()Z

    move-result v1

    if-eqz v1, :cond_5

    const/4 v2, 0x0

    :cond_6
    :goto_3
    if-eqz v2, :cond_7

    const/4 p1, 0x0

    .line 34
    iput-object p1, p0, Lokhttp3/c0;->q:Ljavax/net/ssl/SSLSocketFactory;

    .line 35
    iput-object p1, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    .line 36
    iput-object p1, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    .line 37
    sget-object p1, Lokhttp3/h;->c:Lokhttp3/h;

    iput-object p1, p0, Lokhttp3/c0;->v:Lokhttp3/h;

    goto :goto_4

    .line 38
    :cond_7
    invoke-virtual {p1}, Lokhttp3/c0$a;->M()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    if-eqz v0, :cond_8

    .line 39
    invoke-virtual {p1}, Lokhttp3/c0$a;->M()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->q:Ljavax/net/ssl/SSLSocketFactory;

    .line 40
    invoke-virtual {p1}, Lokhttp3/c0$a;->o()Lokhttp3/k0/l/c;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iput-object v0, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    .line 41
    invoke-virtual {p1}, Lokhttp3/c0$a;->O()Ljavax/net/ssl/X509TrustManager;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iput-object v0, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    .line 42
    invoke-virtual {p1}, Lokhttp3/c0$a;->p()Lokhttp3/h;

    move-result-object p1

    .line 43
    iget-object v0, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lokhttp3/h;->e(Lokhttp3/k0/l/c;)Lokhttp3/h;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/c0;->v:Lokhttp3/h;

    goto :goto_4

    .line 44
    :cond_8
    sget-object v0, Lokhttp3/k0/j/h;->c:Lokhttp3/k0/j/h$a;

    invoke-virtual {v0}, Lokhttp3/k0/j/h$a;->g()Lokhttp3/k0/j/h;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/k0/j/h;->p()Ljavax/net/ssl/X509TrustManager;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    .line 45
    sget-object v0, Lokhttp3/k0/j/h;->c:Lokhttp3/k0/j/h$a;

    invoke-virtual {v0}, Lokhttp3/k0/j/h$a;->g()Lokhttp3/k0/j/h;

    move-result-object v0

    iget-object v1, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lokhttp3/k0/j/h;->o(Ljavax/net/ssl/X509TrustManager;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->q:Ljavax/net/ssl/SSLSocketFactory;

    .line 46
    sget-object v0, Lokhttp3/k0/l/c;->a:Lokhttp3/k0/l/c$a;

    iget-object v1, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    invoke-static {v1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lokhttp3/k0/l/c$a;->a(Ljavax/net/ssl/X509TrustManager;)Lokhttp3/k0/l/c;

    move-result-object v0

    iput-object v0, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    .line 47
    invoke-virtual {p1}, Lokhttp3/c0$a;->p()Lokhttp3/h;

    move-result-object p1

    .line 48
    iget-object v0, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1, v0}, Lokhttp3/h;->e(Lokhttp3/k0/l/c;)Lokhttp3/h;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/c0;->v:Lokhttp3/h;

    .line 49
    :goto_4
    invoke-direct {p0}, Lokhttp3/c0;->N()V

    return-void
.end method

.method private final N()V
    .locals 4

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->c:Ljava/util/List;

    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>"

    if-eqz v0, :cond_11

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x1

    xor-int/2addr v0, v3

    if-eqz v0, :cond_10

    .line 2
    iget-object v0, p0, Lokhttp3/c0;->d:Ljava/util/List;

    if-eqz v0, :cond_f

    invoke-interface {v0, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    xor-int/2addr v0, v3

    if-eqz v0, :cond_e

    .line 3
    iget-object v0, p0, Lokhttp3/c0;->s:Ljava/util/List;

    .line 4
    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    .line 5
    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lokhttp3/m;

    .line 6
    invoke-virtual {v1}, Lokhttp3/m;->f()Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_a

    .line 7
    iget-object v0, p0, Lokhttp3/c0;->q:Ljavax/net/ssl/SSLSocketFactory;

    if-nez v0, :cond_3

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    const-string v1, "Check failed."

    if-eqz v0, :cond_9

    .line 8
    iget-object v0, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    if-nez v0, :cond_4

    const/4 v0, 0x1

    goto :goto_2

    :cond_4
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_8

    .line 9
    iget-object v0, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    if-nez v0, :cond_5

    goto :goto_3

    :cond_5
    const/4 v3, 0x0

    :goto_3
    if-eqz v3, :cond_7

    .line 10
    iget-object v0, p0, Lokhttp3/c0;->v:Lokhttp3/h;

    sget-object v2, Lokhttp3/h;->c:Lokhttp3/h;

    invoke-static {v0, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_4

    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 11
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 12
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 13
    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 14
    :cond_a
    iget-object v0, p0, Lokhttp3/c0;->q:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v0, :cond_d

    .line 15
    iget-object v0, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    if-eqz v0, :cond_c

    .line 16
    iget-object v0, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    if-eqz v0, :cond_b

    :goto_4
    return-void

    :cond_b
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "x509TrustManager == null"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 17
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "certificateChainCleaner == null"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 18
    :cond_d
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "sslSocketFactory == null"

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 19
    :cond_e
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Null network interceptor: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lokhttp3/c0;->d:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 20
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_f
    new-instance v0, Ljava/lang/NullPointerException;

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 21
    :cond_10
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Null interceptor: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lokhttp3/c0;->c:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 22
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_11
    new-instance v0, Ljava/lang/NullPointerException;

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final synthetic b()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lokhttp3/c0;->U:Ljava/util/List;

    return-object v0
.end method

.method public static final synthetic c()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lokhttp3/c0;->T:Ljava/util/List;

    return-object v0
.end method

.method public static final synthetic d(Lokhttp3/c0;)Ljavax/net/ssl/SSLSocketFactory;
    .locals 0

    .line 1
    iget-object p0, p0, Lokhttp3/c0;->q:Ljavax/net/ssl/SSLSocketFactory;

    return-object p0
.end method


# virtual methods
.method public final A()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0;->B:I

    return v0
.end method

.method public final B()Ljava/util/List;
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
    iget-object v0, p0, Lokhttp3/c0;->t:Ljava/util/List;

    return-object v0
.end method

.method public final C()Ljava/net/Proxy;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->m:Ljava/net/Proxy;

    return-object v0
.end method

.method public final D()Lokhttp3/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->o:Lokhttp3/c;

    return-object v0
.end method

.method public final E()Ljava/net/ProxySelector;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->n:Ljava/net/ProxySelector;

    return-object v0
.end method

.method public final I()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0;->z:I

    return v0
.end method

.method public final J()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/c0;->f:Z

    return v0
.end method

.method public final K()Ljavax/net/SocketFactory;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->p:Ljavax/net/SocketFactory;

    return-object v0
.end method

.method public final M()Ljavax/net/ssl/SSLSocketFactory;
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->q:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "CLEARTEXT-only client"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final O()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0;->A:I

    return v0
.end method

.method public final P()Ljavax/net/ssl/X509TrustManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->r:Ljavax/net/ssl/X509TrustManager;

    return-object v0
.end method

.method public a(Lokhttp3/d0;)Lokhttp3/f;
    .locals 2

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lokhttp3/internal/connection/e;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lokhttp3/internal/connection/e;-><init>(Lokhttp3/c0;Lokhttp3/d0;Z)V

    return-object v0
.end method

.method public clone()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final e()Lokhttp3/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->g:Lokhttp3/c;

    return-object v0
.end method

.method public final f()Lokhttp3/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->k:Lokhttp3/d;

    return-object v0
.end method

.method public final g()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0;->x:I

    return v0
.end method

.method public final h()Lokhttp3/k0/l/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->w:Lokhttp3/k0/l/c;

    return-object v0
.end method

.method public final i()Lokhttp3/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->v:Lokhttp3/h;

    return-object v0
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/c0;->y:I

    return v0
.end method

.method public final k()Lokhttp3/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->b:Lokhttp3/l;

    return-object v0
.end method

.method public final l()Ljava/util/List;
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
    iget-object v0, p0, Lokhttp3/c0;->s:Ljava/util/List;

    return-object v0
.end method

.method public final m()Lokhttp3/p;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->j:Lokhttp3/p;

    return-object v0
.end method

.method public final n()Lokhttp3/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->a:Lokhttp3/r;

    return-object v0
.end method

.method public final o()Lokhttp3/t;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->l:Lokhttp3/t;

    return-object v0
.end method

.method public final p()Lokhttp3/u$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->e:Lokhttp3/u$b;

    return-object v0
.end method

.method public final q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/c0;->h:Z

    return v0
.end method

.method public final r()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/c0;->i:Z

    return v0
.end method

.method public final s()Lokhttp3/internal/connection/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->S:Lokhttp3/internal/connection/i;

    return-object v0
.end method

.method public final t()Ljavax/net/ssl/HostnameVerifier;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/c0;->u:Ljavax/net/ssl/HostnameVerifier;

    return-object v0
.end method

.method public final u()Ljava/util/List;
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
    iget-object v0, p0, Lokhttp3/c0;->c:Ljava/util/List;

    return-object v0
.end method

.method public final v()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lokhttp3/c0;->C:J

    return-wide v0
.end method

.method public final x()Ljava/util/List;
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
    iget-object v0, p0, Lokhttp3/c0;->d:Ljava/util/List;

    return-object v0
.end method

.method public y()Lokhttp3/c0$a;
    .locals 1

    .line 1
    new-instance v0, Lokhttp3/c0$a;

    invoke-direct {v0, p0}, Lokhttp3/c0$a;-><init>(Lokhttp3/c0;)V

    return-object v0
.end method

.method public z(Lokhttp3/d0;Lokhttp3/j0;)Lokhttp3/i0;
    .locals 11

    const-string v0, "request"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lokhttp3/k0/m/d;

    .line 2
    sget-object v2, Lokhttp3/k0/f/e;->h:Lokhttp3/k0/f/e;

    .line 3
    new-instance v5, Ljava/util/Random;

    invoke-direct {v5}, Ljava/util/Random;-><init>()V

    .line 4
    iget v1, p0, Lokhttp3/c0;->B:I

    int-to-long v6, v1

    .line 5
    iget-wide v9, p0, Lokhttp3/c0;->C:J

    const/4 v8, 0x0

    move-object v1, v0

    move-object v3, p1

    move-object v4, p2

    .line 6
    invoke-direct/range {v1 .. v10}, Lokhttp3/k0/m/d;-><init>(Lokhttp3/k0/f/e;Lokhttp3/d0;Lokhttp3/j0;Ljava/util/Random;JLokhttp3/k0/m/e;J)V

    .line 7
    invoke-virtual {v0, p0}, Lokhttp3/k0/m/d;->p(Lokhttp3/c0;)V

    return-object v0
.end method
