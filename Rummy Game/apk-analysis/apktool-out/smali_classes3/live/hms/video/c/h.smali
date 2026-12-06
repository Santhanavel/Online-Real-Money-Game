.class public final Llive/hms/video/c/h;
.super Ljava/lang/Object;
.source "OkHttpFactory.kt"


# static fields
.field public static final a:Llive/hms/video/c/h;

.field private static final b:[Ljavax/net/ssl/TrustManager;

.field private static final c:Lokhttp3/c0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Llive/hms/video/c/h;

    invoke-direct {v0}, Llive/hms/video/c/h;-><init>()V

    sput-object v0, Llive/hms/video/c/h;->a:Llive/hms/video/c/h;

    const/4 v0, 0x1

    new-array v0, v0, [Ljavax/net/ssl/TrustManager;

    .line 1
    new-instance v1, Llive/hms/video/c/h$a;

    invoke-direct {v1}, Llive/hms/video/c/h$a;-><init>()V

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    sput-object v0, Llive/hms/video/c/h;->b:[Ljavax/net/ssl/TrustManager;

    .line 3
    sget-object v0, Llive/hms/video/c/h;->a:Llive/hms/video/c/h;

    invoke-direct {v0}, Llive/hms/video/c/h;->c()Lokhttp3/c0;

    move-result-object v0

    sput-object v0, Llive/hms/video/c/h;->c:Lokhttp3/c0;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic b(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 0

    invoke-static {p0, p1}, Llive/hms/video/c/h;->d(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z

    move-result p0

    return p0
.end method

.method private final c()Lokhttp3/c0;
    .locals 6

    const-string v0, "SSL"

    .line 1
    invoke-static {v0}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;)Ljavax/net/ssl/SSLContext;

    move-result-object v0

    .line 2
    sget-object v1, Llive/hms/video/c/h;->b:[Ljavax/net/ssl/TrustManager;

    new-instance v2, Ljava/security/SecureRandom;

    invoke-direct {v2}, Ljava/security/SecureRandom;-><init>()V

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v1, v2}, Ljavax/net/ssl/SSLContext;->init([Ljavax/net/ssl/KeyManager;[Ljavax/net/ssl/TrustManager;Ljava/security/SecureRandom;)V

    .line 3
    new-instance v1, Lokhttp3/c0$a;

    invoke-direct {v1}, Lokhttp3/c0$a;-><init>()V

    const/4 v2, 0x1

    .line 4
    invoke-virtual {v1, v2}, Lokhttp3/c0$a;->U(Z)Lokhttp3/c0$a;

    .line 5
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0xc

    invoke-virtual {v1, v4, v5, v3}, Lokhttp3/c0$a;->Q(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;

    .line 6
    invoke-virtual {v1, v2}, Lokhttp3/c0$a;->j(Z)Lokhttp3/c0$a;

    .line 7
    invoke-virtual {v1, v2}, Lokhttp3/c0$a;->k(Z)Lokhttp3/c0$a;

    .line 8
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v3, 0xb

    invoke-virtual {v1, v3, v4, v2}, Lokhttp3/c0$a;->e(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;

    .line 9
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1, v3, v4, v2}, Lokhttp3/c0$a;->T(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;

    .line 10
    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1, v3, v4, v2}, Lokhttp3/c0$a;->X(JLjava/util/concurrent/TimeUnit;)Lokhttp3/c0$a;

    .line 11
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    const-string v2, "sslContext.socketFactory"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Llive/hms/video/c/h;->b:[Ljavax/net/ssl/TrustManager;

    const/4 v3, 0x0

    aget-object v2, v2, v3

    check-cast v2, Ljavax/net/ssl/X509TrustManager;

    invoke-virtual {v1, v0, v2}, Lokhttp3/c0$a;->W(Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/X509TrustManager;)Lokhttp3/c0$a;

    sget-object v0, Llive/hms/video/c/c;->a:Llive/hms/video/c/c;

    .line 12
    invoke-virtual {v1, v0}, Lokhttp3/c0$a;->P(Ljavax/net/ssl/HostnameVerifier;)Lokhttp3/c0$a;

    .line 13
    invoke-virtual {v1}, Lokhttp3/c0$a;->c()Lokhttp3/c0;

    move-result-object v0

    return-object v0
.end method

.method private static final d(Ljava/lang/String;Ljavax/net/ssl/SSLSession;)Z
    .locals 1

    const-string v0, "$noName_0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "$noName_1"

    invoke-static {p1, p0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p0, 0x1

    return p0
.end method


# virtual methods
.method public final a()Lokhttp3/c0;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/c/h;->c:Lokhttp3/c0;

    return-object v0
.end method

.method public final e(Ljava/lang/String;Lokhttp3/j0;)Lokhttp3/i0;
    .locals 1

    const-string v0, "uri"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lokhttp3/d0$a;

    invoke-direct {v0}, Lokhttp3/d0$a;-><init>()V

    invoke-virtual {v0, p1}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    invoke-virtual {v0}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p1

    .line 2
    sget-object v0, Llive/hms/video/c/h;->c:Lokhttp3/c0;

    invoke-virtual {v0, p1, p2}, Lokhttp3/c0;->z(Lokhttp3/d0;Lokhttp3/j0;)Lokhttp3/i0;

    move-result-object p1

    return-object p1
.end method
