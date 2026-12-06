.class public final Llive/hms/video/b/d;
.super Ljava/lang/Object;
.source "EventsApiClient.kt"


# static fields
.field public static final a:Llive/hms/video/b/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/b/d;

    invoke-direct {v0}, Llive/hms/video/b/d;-><init>()V

    sput-object v0, Llive/hms/video/b/d;->a:Llive/hms/video/b/d;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Llive/hms/video/database/d/a;Ljava/lang/String;)Lokhttp3/d0;
    .locals 4

    .line 1
    sget-object v0, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    invoke-virtual {v0}, Llive/hms/video/utils/l;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "https://event.100ms.live/v2/client/report?user_agent="

    .line 2
    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 3
    sget-object v1, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    const-string v2, "application/json; charset=utf-8"

    invoke-virtual {v1, v2}, Lokhttp3/a0$a;->b(Ljava/lang/String;)Lokhttp3/a0;

    move-result-object v1

    .line 4
    sget-object v2, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    invoke-virtual {v2}, Llive/hms/video/utils/l;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Llive/hms/video/database/d/a;->h(Ljava/lang/String;)V

    .line 5
    sget-object v2, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {v2}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object v2

    invoke-virtual {v2, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 6
    sget-object v2, Lokhttp3/e0;->a:Lokhttp3/e0$a;

    const-string v3, "jsonPayload"

    invoke-static {p1, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, p1, v1}, Lokhttp3/e0$a;->a(Ljava/lang/String;Lokhttp3/a0;)Lokhttp3/e0;

    move-result-object p1

    .line 7
    new-instance v1, Lokhttp3/d0$a;

    invoke-direct {v1}, Lokhttp3/d0$a;-><init>()V

    .line 8
    invoke-virtual {v1, v0}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    const-string v0, "Bearer "

    .line 9
    invoke-static {v0, p2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "Authorization"

    invoke-virtual {v1, v0, p2}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p2, "Accept-Type"

    const-string v0, "application/json"

    .line 10
    invoke-virtual {v1, p2, v0}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 11
    invoke-virtual {v1, p1}, Lokhttp3/d0$a;->h(Lokhttp3/e0;)Lokhttp3/d0$a;

    .line 12
    invoke-virtual {v1}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p1

    const-string p2, "makeInitRequest: request="

    .line 13
    invoke-static {p2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string v0, "EventsApi"

    invoke-static {v0, p2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method


# virtual methods
.method public final b(Llive/hms/video/database/d/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/database/d/a;",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Llive/hms/video/database/d/a;->g()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Llive/hms/video/b/d;->a(Llive/hms/video/database/d/a;Ljava/lang/String;)Lokhttp3/d0;

    move-result-object p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v0

    const/4 v2, 0x0

    .line 3
    :try_start_0
    sget-object v3, Llive/hms/video/c/h;->a:Llive/hms/video/c/h;

    invoke-virtual {v3}, Llive/hms/video/c/h;->a()Lokhttp3/c0;

    move-result-object v3

    invoke-virtual {v3, p1}, Lokhttp3/c0;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->execute(Lokhttp3/f;)Lokhttp3/f0;

    move-result-object p1

    .line 4
    invoke-virtual {p1}, Lokhttp3/f0;->y()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 5
    invoke-static {v1}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 7
    :catch_0
    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    .line 8
    :goto_0
    invoke-interface {v0, p2}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
