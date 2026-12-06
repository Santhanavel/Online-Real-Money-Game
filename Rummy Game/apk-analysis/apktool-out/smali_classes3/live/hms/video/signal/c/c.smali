.class public final Llive/hms/video/signal/c/c;
.super Ljava/lang/Object;
.source "InitService.kt"


# static fields
.field public static final a:Llive/hms/video/signal/c/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/signal/c/c;

    invoke-direct {v0}, Llive/hms/video/signal/c/c;-><init>()V

    sput-object v0, Llive/hms/video/signal/c/c;->a:Llive/hms/video/signal/c/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic b(Llive/hms/video/signal/c/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_0

    const-string p2, ""

    :cond_0
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_1

    const-string p3, "https://prod-init.100ms.live/init"

    .line 1
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Llive/hms/video/signal/c/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0;
    .locals 2

    .line 1
    sget-object v0, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    invoke-virtual {v0}, Llive/hms/video/utils/l;->b()Ljava/lang/String;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "?user_agent="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 3
    invoke-static {p3}, Lkotlin/text/g;->E0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "&region="

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p3}, Lkotlin/text/g;->E0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 4
    :cond_1
    new-instance p3, Lokhttp3/d0$a;

    invoke-direct {p3}, Lokhttp3/d0$a;-><init>()V

    .line 5
    invoke-virtual {p3, p1}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p1, "Bearer "

    .line 6
    invoke-static {p1, p2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "Authorization"

    invoke-virtual {p3, p2, p1}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p1, "Accept-Type"

    const-string p2, "application/json"

    .line 7
    invoke-virtual {p3, p1, p2}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 8
    invoke-virtual {p3}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p1

    const-string p2, "makeInitRequest: request="

    .line 9
    invoke-static {p2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string p3, "InitService"

    invoke-static {p3, p2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/signal/c/b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p3, p1, p2}, Llive/hms/video/signal/c/c;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0;

    move-result-object p1

    const/4 p2, 0x0

    const/4 p3, 0x1

    .line 2
    invoke-static {p2, p3, p2}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object p2

    .line 3
    sget-object p3, Llive/hms/video/c/h;->a:Llive/hms/video/c/h;

    invoke-virtual {p3}, Llive/hms/video/c/h;->a()Lokhttp3/c0;

    move-result-object p3

    invoke-virtual {p3, p1}, Lokhttp3/c0;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p1

    new-instance p3, Llive/hms/video/signal/c/c$a;

    invoke-direct {p3, p2}, Llive/hms/video/signal/c/c$a;-><init>(Lkotlinx/coroutines/w;)V

    invoke-static {p1, p3}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->enqueue(Lokhttp3/f;Lokhttp3/g;)V

    .line 4
    invoke-interface {p2, p4}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
