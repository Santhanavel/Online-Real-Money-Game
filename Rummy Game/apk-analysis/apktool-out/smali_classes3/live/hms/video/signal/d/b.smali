.class public final Llive/hms/video/signal/d/b;
.super Llive/hms/video/signal/d/a;
.source "JSONRpcSignal.kt"

# interfaces
.implements Llive/hms/video/signal/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/signal/d/b$a;,
        Llive/hms/video/signal/d/b$b;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/signal/b;

.field private b:Z

.field private c:Lkotlinx/coroutines/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/w<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private d:Lkotlinx/coroutines/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/w<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private e:Lokhttp3/i0;

.field private final f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Llive/hms/video/signal/d/b$a;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Llive/hms/video/connection/models/c;",
            ">;"
        }
    .end annotation
.end field

.field private h:Z

.field private i:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Llive/hms/video/signal/b;)V
    .locals 2

    const-string v0, "observer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Llive/hms/video/signal/d/a;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/signal/d/b;->a:Llive/hms/video/signal/b;

    const/4 p1, 0x0

    const/4 v0, 0x1

    .line 3
    invoke-static {p1, v0, p1}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v1

    iput-object v1, p0, Llive/hms/video/signal/d/b;->c:Lkotlinx/coroutines/w;

    .line 4
    invoke-static {p1, v0, p1}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/signal/d/b;->d:Lkotlinx/coroutines/w;

    .line 5
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Llive/hms/video/signal/d/b;->f:Ljava/util/HashMap;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llive/hms/video/signal/d/b;->g:Ljava/util/ArrayList;

    return-void
.end method

.method public static final synthetic B(Llive/hms/video/signal/d/b;Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Llive/hms/video/signal/HMSSignalMethod;",
            "Llive/hms/video/signal/d/c/a;",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lkotlin/t/d<",
            "-TT;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Llive/hms/video/signal/d/b$c;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Llive/hms/video/signal/d/b$c;

    iget v1, v0, Llive/hms/video/signal/d/b$c;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/signal/d/b$c;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/signal/d/b$c;

    invoke-direct {v0, p0, p4}, Llive/hms/video/signal/d/b$c;-><init>(Llive/hms/video/signal/d/b;Lkotlin/t/d;)V

    :goto_0
    iget-object p4, v0, Llive/hms/video/signal/d/b$c;->d:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/signal/d/b$c;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Llive/hms/video/signal/d/b$c;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object p2, v0, Llive/hms/video/signal/d/b$c;->b:Ljava/lang/Object;

    move-object p3, p2

    check-cast p3, Ljava/lang/Class;

    iget-object p2, v0, Llive/hms/video/signal/d/b$c;->a:Ljava/lang/Object;

    check-cast p2, Llive/hms/video/signal/d/b;

    :try_start_0
    invoke-static {p4}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlin/UninitializedPropertyAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p3

    goto/16 :goto_2

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p4}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    sget-object p4, Llive/hms/video/utils/o;->a:Llive/hms/video/utils/o;

    invoke-virtual {p4}, Llive/hms/video/utils/o;->b()Ljava/lang/String;

    move-result-object p4

    const/4 v2, 0x0

    .line 5
    invoke-static {v2, v3, v2}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v2

    .line 6
    new-instance v4, Llive/hms/video/signal/d/c/b;

    invoke-direct {v4, p4, p1, p2}, Llive/hms/video/signal/d/c/b;-><init>(Ljava/lang/String;Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V

    invoke-virtual {v4}, Llive/hms/video/signal/d/c/b;->d()Ljava/lang/String;

    move-result-object p2

    .line 7
    iget-object v4, p0, Llive/hms/video/signal/d/b;->f:Ljava/util/HashMap;

    new-instance v5, Llive/hms/video/signal/d/b$a;

    invoke-direct {v5, v2, p2, p1}, Llive/hms/video/signal/d/b$a;-><init>(Lkotlinx/coroutines/w;Ljava/lang/String;Llive/hms/video/signal/HMSSignalMethod;)V

    invoke-interface {v4, p4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :try_start_1
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v4, "JsonRPCSignal"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Sending ws message: [size="

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "] "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1, v4, v5}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    iget-object p1, p0, Llive/hms/video/signal/d/b;->e:Lokhttp3/i0;

    invoke-direct {p0, p1, p2}, Llive/hms/video/signal/d/b;->F(Lokhttp3/i0;Ljava/lang/String;)V

    .line 10
    iput-object p0, v0, Llive/hms/video/signal/d/b$c;->a:Ljava/lang/Object;

    iput-object p3, v0, Llive/hms/video/signal/d/b$c;->b:Ljava/lang/Object;

    iput-object p4, v0, Llive/hms/video/signal/d/b$c;->c:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/signal/d/b$c;->f:I

    invoke-interface {v2, v0}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lkotlin/UninitializedPropertyAccessException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object p2, p0

    move-object v7, p4

    move-object p4, p1

    move-object p1, v7

    .line 11
    :goto_1
    :try_start_2
    check-cast p4, Ljava/lang/String;

    .line 12
    iget-object v0, p2, Llive/hms/video/signal/d/b;->f:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    sget-object v0, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {v0}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object v0

    invoke-virtual {v0, p4, p3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p3
    :try_end_2
    .catch Lkotlin/UninitializedPropertyAccessException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 14
    iget-object p2, p2, Llive/hms/video/signal/d/b;->f:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p3

    :catchall_1
    move-exception p3

    move-object p2, p0

    move-object p1, p4

    goto :goto_2

    :catch_0
    move-object p2, p0

    move-object p1, p4

    .line 15
    :catch_1
    :try_start_3
    sget-object v0, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 16
    sget-object v1, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    const-string v2, "Websocket was either not initialized or not connected"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    .line 17
    invoke-static/range {v0 .. v6}, Llive/hms/video/error/ErrorFactory$a;->f(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p3

    throw p3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 18
    :goto_2
    iget-object p2, p2, Llive/hms/video/signal/d/b;->f:Ljava/util/HashMap;

    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    throw p3
.end method

.method private final E(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V
    .locals 2

    .line 1
    new-instance v0, Llive/hms/video/signal/d/c/b;

    invoke-direct {v0, p1, p2}, Llive/hms/video/signal/d/c/b;-><init>(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V

    invoke-virtual {v0}, Llive/hms/video/signal/d/c/b;->d()Ljava/lang/String;

    move-result-object p1

    .line 2
    sget-object p2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Sending ws message: [size="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "] "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "JsonRPCSignal"

    invoke-virtual {p2, v1, v0}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object p2, p0, Llive/hms/video/signal/d/b;->e:Lokhttp3/i0;

    invoke-direct {p0, p2, p1}, Llive/hms/video/signal/d/b;->F(Lokhttp3/i0;Ljava/lang/String;)V

    return-void
.end method

.method private final F(Lokhttp3/i0;Ljava/lang/String;)V
    .locals 0

    if-nez p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    invoke-interface {p1, p2}, Lokhttp3/i0;->b(Ljava/lang/String;)Z

    :goto_0
    return-void
.end method


# virtual methods
.method public A(Lokhttp3/i0;Lokhttp3/f0;)V
    .locals 1

    const-string v0, "webSocket"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "response"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1, p2}, Llive/hms/video/signal/d/a;->A(Lokhttp3/i0;Lokhttp3/f0;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/signal/d/b;->c:Lkotlinx/coroutines/w;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {p1, p2}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    return-void
.end method

.method public D()Llive/hms/video/signal/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/signal/d/b;->a:Llive/hms/video/signal/b;

    return-object v0
.end method

.method public G(Llive/hms/video/connection/models/c;)V
    .locals 2

    const-string v0, "trickle"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Llive/hms/video/signal/d/b;->h:Z

    if-eqz v0, :cond_0

    .line 2
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->TRICKLE:Llive/hms/video/signal/HMSSignalMethod;

    sget-object v1, Llive/hms/video/signal/d/c/a$v;->d:Llive/hms/video/signal/d/c/a$v$a;

    invoke-virtual {v1, p1}, Llive/hms/video/signal/d/c/a$v$a;->a(Llive/hms/video/connection/models/c;)Llive/hms/video/signal/d/c/a$v;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Llive/hms/video/signal/d/b;->E(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Llive/hms/video/signal/d/b;->g:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method

.method public a(Llive/hms/video/sdk/models/c;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/c;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->HLS_STOP:Llive/hms/video/signal/HMSSignalMethod;

    .line 2
    new-instance v1, Llive/hms/video/signal/d/c/a$f;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Llive/hms/video/sdk/models/c;->b()Ljava/util/List;

    move-result-object p1

    :goto_0
    invoke-direct {v1, p1}, Llive/hms/video/signal/d/c/a$f;-><init>(Ljava/util/List;)V

    const-class p1, Lorg/json/JSONObject;

    .line 3
    invoke-direct {p0, v0, v1, p1, p2}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_1

    return-object p1

    :cond_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public b(Llive/hms/video/media/tracks/i;Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/i;",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->TRACK_UPDATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    new-instance v1, Llive/hms/video/signal/d/c/a$u;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->d()Llive/hms/video/d/a/b;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/d/a/b;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p2, v2, p1, p3}, Llive/hms/video/signal/d/c/a$u;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    const-class p1, Lcom/google/gson/JsonObject;

    invoke-direct {p0, v0, v1, p1, p4}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public c(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->PEER_UPDATE:Llive/hms/video/signal/HMSSignalMethod;

    .line 2
    new-instance v7, Llive/hms/video/signal/d/c/a$k;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    move-object v1, v7

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Llive/hms/video/signal/d/c/a$k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/u/d/g;)V

    const-class p1, Lorg/json/JSONObject;

    .line 3
    invoke-direct {p0, v0, v7, p1, p2}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public d(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/signal/d/b$l;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/signal/d/b$l;

    iget v1, v0, Llive/hms/video/signal/d/b$l;->c:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/signal/d/b$l;->c:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/signal/d/b$l;

    invoke-direct {v0, p0, p1}, Llive/hms/video/signal/d/b$l;-><init>(Llive/hms/video/signal/d/b;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/signal/d/b$l;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/signal/d/b$l;->c:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    sget-object p1, Llive/hms/video/signal/HMSSignalMethod;->RTMP_STOP:Llive/hms/video/signal/HMSSignalMethod;

    .line 5
    new-instance v2, Llive/hms/video/signal/d/c/a$p;

    const/4 v4, 0x0

    invoke-direct {v2, v4, v3, v4}, Llive/hms/video/signal/d/c/a$p;-><init>(Ljava/lang/String;ILkotlin/u/d/g;)V

    const-class v4, Lorg/json/JSONObject;

    .line 6
    iput v3, v0, Llive/hms/video/signal/d/b$l;->c:I

    invoke-direct {p0, p1, v2, v4, v0}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    .line 7
    :cond_3
    :goto_1
    check-cast p1, Lorg/json/JSONObject;

    const-string v0, "Result was "

    .line 8
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "JsonRPCSignal"

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public e(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Llive/hms/video/media/tracks/HMSTrackType;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object p5, Llive/hms/video/signal/HMSSignalMethod;->CHANGE_TRACK_MUTE_STATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    .line 2
    new-instance v6, Llive/hms/video/signal/d/c/a$t;

    const/4 v1, 0x0

    move-object v0, v6

    move-object v2, p4

    move-object v3, p2

    move-object v4, p3

    move v5, p1

    invoke-direct/range {v0 .. v5}, Llive/hms/video/signal/d/c/a$t;-><init>(Ljava/lang/String;Ljava/util/List;Llive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Z)V

    const-class p1, Lcom/google/gson/JsonObject;

    .line 3
    invoke-direct {p0, p5, v6, p1, p6}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public f(Ljava/lang/String;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Llive/hms/video/signal/d/b$d;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Llive/hms/video/signal/d/b$d;

    iget v1, v0, Llive/hms/video/signal/d/b$d;->c:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/signal/d/b$d;->c:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/signal/d/b$d;

    invoke-direct {v0, p0, p3}, Llive/hms/video/signal/d/b$d;-><init>(Llive/hms/video/signal/d/b;Lkotlin/t/d;)V

    :goto_0
    iget-object p3, v0, Llive/hms/video/signal/d/b$d;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/signal/d/b$d;->c:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    sget-object p3, Llive/hms/video/signal/HMSSignalMethod;->END_ROOM:Llive/hms/video/signal/HMSSignalMethod;

    new-instance v2, Llive/hms/video/signal/d/c/a$c;

    invoke-direct {v2, p2, p1}, Llive/hms/video/signal/d/c/a$c;-><init>(ZLjava/lang/String;)V

    const-class p1, Lcom/google/gson/JsonObject;

    iput v3, v0, Llive/hms/video/signal/d/b$d;->c:I

    invoke-direct {p0, p3, v2, p1, v0}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    .line 5
    :cond_3
    :goto_1
    invoke-static {v3}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

.method public g(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Llive/hms/video/signal/d/b;->i:Z

    .line 2
    iget-boolean v0, p0, Llive/hms/video/signal/d/b;->b:Z

    if-eqz v0, :cond_1

    .line 3
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->LEAVE:Llive/hms/video/signal/HMSSignalMethod;

    new-instance v1, Llive/hms/video/signal/d/c/a$h;

    const-string v2, "1.0"

    invoke-direct {v1, v2}, Llive/hms/video/signal/d/c/a$h;-><init>(Ljava/lang/String;)V

    invoke-direct {p0, v0, v1}, Llive/hms/video/signal/d/b;->E(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V

    .line 4
    invoke-virtual {p0, p1}, Llive/hms/video/signal/d/b;->n(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 5
    :cond_1
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public h(Llive/hms/video/sdk/models/m;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/m;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->RTMP_START:Llive/hms/video/signal/HMSSignalMethod;

    .line 2
    new-instance v9, Llive/hms/video/signal/d/c/a$o;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/m;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/sdk/models/m;->d()Ljava/util/List;

    move-result-object v3

    invoke-virtual {p1}, Llive/hms/video/sdk/models/m;->b()Z

    move-result v4

    invoke-virtual {p1}, Llive/hms/video/sdk/models/m;->c()Llive/hms/video/media/settings/d;

    move-result-object v5

    const/4 v6, 0x0

    const/16 v7, 0x10

    const/4 v8, 0x0

    move-object v1, v9

    invoke-direct/range {v1 .. v8}, Llive/hms/video/signal/d/c/a$o;-><init>(Ljava/lang/String;Ljava/util/List;ZLlive/hms/video/media/settings/d;Ljava/lang/String;ILkotlin/u/d/g;)V

    const-class p1, Lorg/json/JSONObject;

    .line 3
    invoke-direct {p0, v0, v9, p1, p2}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public i(Llive/hms/video/sdk/models/c;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/c;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->HLS_START:Llive/hms/video/signal/HMSSignalMethod;

    .line 2
    new-instance v1, Llive/hms/video/signal/d/c/a$e;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/c;->b()Ljava/util/List;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/sdk/models/c;->a()Llive/hms/video/sdk/models/g;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Llive/hms/video/signal/d/c/a$e;-><init>(Ljava/util/List;Llive/hms/video/sdk/models/g;)V

    const-class p1, Lorg/json/JSONObject;

    .line 3
    invoke-direct {p0, v0, v1, p1, p2}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public isConnected()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/signal/d/b;->b:Z

    return v0
.end method

.method public j(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->PEER_UPDATE:Llive/hms/video/signal/HMSSignalMethod;

    .line 2
    new-instance v7, Llive/hms/video/signal/d/c/a$k;

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v6, 0x0

    move-object v1, v7

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, Llive/hms/video/signal/d/c/a$k;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/u/d/g;)V

    const-class p1, Lorg/json/JSONObject;

    .line 3
    invoke-direct {p0, v0, v7, p1, p2}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->ROLE_CHANGE:Llive/hms/video/signal/HMSSignalMethod;

    new-instance v1, Llive/hms/video/signal/d/c/a$m;

    invoke-direct {v1, p1, p2}, Llive/hms/video/signal/d/c/a$m;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const-class p1, Lcom/google/gson/JsonObject;

    invoke-direct {p0, v0, v1, p1, p3}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public l(Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/signal/d/c/a;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->BROADCAST:Llive/hms/video/signal/HMSSignalMethod;

    const-class v1, Lcom/google/gson/JsonObject;

    invoke-direct {p0, v0, p1, v1, p2}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public m(Llive/hms/video/connection/models/HMSSessionDescription;)V
    .locals 2

    const-string v0, "answer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->ANSWER:Llive/hms/video/signal/HMSSignalMethod;

    new-instance v1, Llive/hms/video/signal/d/c/a$a;

    invoke-direct {v1, p1}, Llive/hms/video/signal/d/c/a$a;-><init>(Llive/hms/video/connection/models/HMSSessionDescription;)V

    invoke-direct {p0, v0, v1}, Llive/hms/video/signal/d/b;->E(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V

    return-void
.end method

.method public n(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Llive/hms/video/signal/d/b;->e:Lokhttp3/i0;

    const-string v0, "JsonRPCSignal"

    if-eqz p1, :cond_3

    invoke-virtual {p0}, Llive/hms/video/signal/d/b;->isConnected()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    const-string p1, "close: closing socket"

    .line 2
    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Llive/hms/video/signal/d/b;->e:Lokhttp3/i0;

    if-nez p1, :cond_1

    const/4 p1, 0x0

    goto :goto_0

    :cond_1
    const/16 v0, 0x3e8

    const-string v1, "Closing"

    .line 4
    invoke-interface {p1, v0, v1}, Lokhttp3/i0;->f(ILjava/lang/String;)Z

    move-result p1

    invoke-static {p1}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    .line 5
    :goto_0
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_2

    return-object p1

    .line 6
    :cond_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 7
    :cond_3
    :goto_1
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v1, "close: Socket not yet initialized, ignoring `close()` call"

    invoke-virtual {p1, v0, v1}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public o(Ljava/lang/String;ZLjava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->ROLE_CHANGE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    new-instance v1, Llive/hms/video/signal/d/c/a$n;

    invoke-direct {v1, p1, p2, p3}, Llive/hms/video/signal/d/c/a$n;-><init>(Ljava/lang/String;ZLjava/lang/String;)V

    const-class p1, Lcom/google/gson/JsonObject;

    invoke-direct {p0, v0, v1, p1, p4}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public p(Llive/hms/video/connection/models/HMSSessionDescription;Ljava/util/List;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/connection/models/HMSSessionDescription;",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/k$z;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/connection/models/HMSSessionDescription;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/k$z;

    .line 3
    invoke-virtual {p1}, Llive/hms/video/connection/models/HMSSessionDescription;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static {v2, v3, v4, v5, v6}, Lkotlin/text/g;->G(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {v1}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 5
    :cond_1
    new-instance p2, Llive/hms/video/signal/d/c/a$r;

    invoke-direct {p2, p1, v0}, Llive/hms/video/signal/d/c/a$r;-><init>(Llive/hms/video/connection/models/HMSSessionDescription;Ljava/util/HashMap;)V

    .line 6
    sget-object p1, Llive/hms/video/signal/HMSSignalMethod;->OFFER:Llive/hms/video/signal/HMSSignalMethod;

    const-class v0, Llive/hms/video/connection/models/HMSSessionDescription;

    invoke-direct {p0, p1, p2, v0, p3}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public q(Ljava/lang/String;Ljava/lang/String;ZLlive/hms/video/connection/models/HMSSessionDescription;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Llive/hms/video/connection/models/HMSSessionDescription;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/connection/models/HMSSessionDescription;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object v0, p0

    move-object/from16 v1, p5

    instance-of v2, v1, Llive/hms/video/signal/d/b$e;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Llive/hms/video/signal/d/b$e;

    iget v3, v2, Llive/hms/video/signal/d/b$e;->d:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Llive/hms/video/signal/d/b$e;->d:I

    goto :goto_0

    :cond_0
    new-instance v2, Llive/hms/video/signal/d/b$e;

    invoke-direct {v2, p0, v1}, Llive/hms/video/signal/d/b$e;-><init>(Llive/hms/video/signal/d/b;Lkotlin/t/d;)V

    :goto_0
    iget-object v1, v2, Llive/hms/video/signal/d/b$e;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v3

    .line 1
    iget v4, v2, Llive/hms/video/signal/d/b$e;->d:I

    const/4 v5, 0x1

    if-eqz v4, :cond_2

    if-ne v4, v5, :cond_1

    iget-object v2, v2, Llive/hms/video/signal/d/b$e;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/signal/d/b;

    invoke-static {v1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    .line 3
    :cond_2
    invoke-static {v1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    new-instance v1, Llive/hms/video/signal/d/c/a$g;

    const/4 v10, 0x0

    const/16 v12, 0x8

    const/4 v13, 0x0

    move-object v6, v1

    move-object v7, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p4

    move/from16 v11, p3

    invoke-direct/range {v6 .. v13}, Llive/hms/video/signal/d/c/a$g;-><init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/HMSSessionDescription;ZZILkotlin/u/d/g;)V

    .line 5
    sget-object v4, Llive/hms/video/signal/HMSSignalMethod;->JOIN:Llive/hms/video/signal/HMSSignalMethod;

    const-class v6, Llive/hms/video/connection/models/HMSSessionDescription;

    iput-object v0, v2, Llive/hms/video/signal/d/b$e;->a:Ljava/lang/Object;

    iput v5, v2, Llive/hms/video/signal/d/b$e;->d:I

    invoke-direct {p0, v4, v1, v6, v2}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v3, :cond_3

    return-object v3

    :cond_3
    move-object v2, v0

    .line 6
    :goto_1
    check-cast v1, Llive/hms/video/connection/models/HMSSessionDescription;

    .line 7
    iput-boolean v5, v2, Llive/hms/video/signal/d/b;->h:Z

    .line 8
    iget-object v3, v2, Llive/hms/video/signal/d/b;->g:Ljava/util/ArrayList;

    .line 9
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llive/hms/video/connection/models/c;

    .line 10
    invoke-virtual {v2, v4}, Llive/hms/video/signal/d/b;->G(Llive/hms/video/connection/models/c;)V

    goto :goto_2

    .line 11
    :cond_4
    iget-object v2, v2, Llive/hms/video/signal/d/b;->g:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    return-object v1
.end method

.method public r(Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/signal/d/b$k;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/signal/d/b$k;

    iget v1, v0, Llive/hms/video/signal/d/b$k;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/signal/d/b$k;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/signal/d/b$k;

    invoke-direct {v0, p0, p2}, Llive/hms/video/signal/d/b$k;-><init>(Llive/hms/video/signal/d/b;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/signal/d/b$k;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/signal/d/b$k;->e:I

    const-string v3, "JsonRPCSignal"

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Llive/hms/video/signal/d/b$k;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object v0, v0, Llive/hms/video/signal/d/b$k;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/signal/d/b;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "open: Connecting WebSocket to endpoint="

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " \u23f0"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v3, p2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Llive/hms/video/signal/d/b;->c:Lkotlinx/coroutines/w;

    invoke-interface {p2}, Lkotlinx/coroutines/z1;->H()Z

    move-result p2

    if-eqz p2, :cond_3

    const/4 p2, 0x0

    .line 6
    invoke-static {p2, v4, p2}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object p2

    iput-object p2, p0, Llive/hms/video/signal/d/b;->c:Lkotlinx/coroutines/w;

    .line 7
    :cond_3
    sget-object p2, Llive/hms/video/c/h;->a:Llive/hms/video/c/h;

    invoke-virtual {p2, p1, p0}, Llive/hms/video/c/h;->e(Ljava/lang/String;Lokhttp3/j0;)Lokhttp3/i0;

    move-result-object p2

    iput-object p2, p0, Llive/hms/video/signal/d/b;->e:Lokhttp3/i0;

    .line 8
    iget-object p2, p0, Llive/hms/video/signal/d/b;->c:Lkotlinx/coroutines/w;

    iput-object p0, v0, Llive/hms/video/signal/d/b$k;->a:Ljava/lang/Object;

    iput-object p1, v0, Llive/hms/video/signal/d/b$k;->b:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/signal/d/b$k;->e:I

    invoke-interface {p2, v0}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_4

    return-object v1

    :cond_4
    move-object v0, p0

    .line 9
    :goto_1
    iput-boolean v4, v0, Llive/hms/video/signal/d/b;->b:Z

    .line 10
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "open: WebSocket connected to endpoint="

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " \u2705"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public s(Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->PEER_LEAVE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    new-instance v1, Llive/hms/video/signal/d/c/a$l;

    invoke-direct {v1, p1, p2}, Llive/hms/video/signal/d/c/a$l;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const-class p1, Lcom/google/gson/JsonObject;

    invoke-direct {p0, v0, v1, p1, p3}, Llive/hms/video/signal/d/b;->C(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;Ljava/lang/Class;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public t(Llive/hms/video/b/a;)V
    .locals 2

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->ANALYTICS:Llive/hms/video/signal/HMSSignalMethod;

    sget-object v1, Llive/hms/video/signal/d/c/a$d;->e:Llive/hms/video/signal/d/c/a$d$a;

    invoke-virtual {v1, p1}, Llive/hms/video/signal/d/c/a$d$a;->a(Llive/hms/video/b/a;)Llive/hms/video/signal/d/c/a$d;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Llive/hms/video/signal/d/b;->E(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V

    return-void
.end method

.method public u(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/k$z;",
            ">;)V"
        }
    .end annotation

    const-string v0, "tracks"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 2
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/k$z;

    .line 3
    invoke-virtual {v1}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 4
    :cond_0
    new-instance p1, Llive/hms/video/signal/d/c/a$s;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {p1, v0, v2, v1, v2}, Llive/hms/video/signal/d/c/a$s;-><init>(Ljava/util/HashMap;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 5
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->TRACK_UPDATE:Llive/hms/video/signal/HMSSignalMethod;

    invoke-direct {p0, v0, p1}, Llive/hms/video/signal/d/b;->E(Llive/hms/video/signal/HMSSignalMethod;Llive/hms/video/signal/d/c/a;)V

    return-void
.end method

.method public v(Lokhttp3/i0;ILjava/lang/String;)V
    .locals 1

    const-string v0, "webSocket"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reason"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super {p0, p1, p2, p3}, Llive/hms/video/signal/d/a;->v(Lokhttp3/i0;ILjava/lang/String;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Llive/hms/video/signal/d/b;->i:Z

    .line 3
    iput-boolean p1, p0, Llive/hms/video/signal/d/b;->b:Z

    return-void
.end method

.method public x(Lokhttp3/i0;Ljava/lang/Throwable;Lokhttp3/f0;)V
    .locals 11

    const-string v0, "webSocket"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "t"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Llive/hms/video/signal/d/b;->b:Z

    .line 2
    iget-object v1, p0, Llive/hms/video/signal/d/b;->d:Lkotlinx/coroutines/w;

    invoke-interface {v1}, Lkotlinx/coroutines/z1;->a()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Llive/hms/video/signal/d/b;->d:Lkotlinx/coroutines/w;

    invoke-interface {v1, p2}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    :cond_0
    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 3
    invoke-static {v1, v2, v1}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v3

    iput-object v3, p0, Llive/hms/video/signal/d/b;->d:Lkotlinx/coroutines/w;

    .line 4
    iget-boolean v3, p0, Llive/hms/video/signal/d/b;->i:Z

    if-eqz v3, :cond_1

    .line 5
    iput-boolean v0, p0, Llive/hms/video/signal/d/b;->i:Z

    return-void

    .line 6
    :cond_1
    invoke-super {p0, p1, p2, p3}, Llive/hms/video/signal/d/a;->x(Lokhttp3/i0;Ljava/lang/Throwable;Lokhttp3/f0;)V

    .line 7
    sget-object v4, Llive/hms/video/error/ErrorFactory$d;->a:Llive/hms/video/error/ErrorFactory$d;

    .line 8
    sget-object v5, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    const-string p1, "WebSocket Disconnected"

    :cond_2
    move-object v6, p1

    const/4 v8, 0x0

    const/16 v9, 0x8

    const/4 v10, 0x0

    move-object v7, p2

    .line 10
    invoke-static/range {v4 .. v10}, Llive/hms/video/error/ErrorFactory$d;->b(Llive/hms/video/error/ErrorFactory$d;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    if-eqz p3, :cond_6

    .line 11
    invoke-virtual {p3}, Lokhttp3/f0;->g()I

    move-result v3

    const/16 v4, 0x191

    if-eq v3, v4, :cond_3

    invoke-virtual {p3}, Lokhttp3/f0;->g()I

    move-result v3

    const/16 v4, 0x193

    if-ne v3, v4, :cond_6

    .line 12
    :cond_3
    sget-object v5, Llive/hms/video/error/ErrorFactory$b;->a:Llive/hms/video/error/ErrorFactory$b;

    .line 13
    invoke-virtual {p3}, Lokhttp3/f0;->g()I

    move-result v6

    .line 14
    sget-object v7, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    const/4 p1, 0x3

    new-array p1, p1, [Lkotlin/k;

    .line 15
    iget-object v3, p0, Llive/hms/video/signal/d/b;->e:Lokhttp3/i0;

    if-nez v3, :cond_4

    goto :goto_0

    :cond_4
    invoke-interface {v3}, Lokhttp3/i0;->H()Lokhttp3/d0;

    move-result-object v3

    if-nez v3, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v3}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v1

    :goto_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v3, "endpoint"

    invoke-static {v3, v1}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v1

    aput-object v1, p1, v0

    .line 16
    invoke-virtual {p3}, Lokhttp3/f0;->g()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "response_code"

    invoke-static {v1, v0}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object v0

    aput-object v0, p1, v2

    const/4 v0, 0x2

    .line 17
    invoke-virtual {p3}, Lokhttp3/f0;->toString()Ljava/lang/String;

    move-result-object p3

    const-string v1, "response"

    invoke-static {v1, p3}, Lkotlin/o;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/k;

    move-result-object p3

    aput-object p3, p1, v0

    .line 18
    invoke-static {p1}, Lkotlin/collections/d0;->e([Lkotlin/k;)Ljava/util/HashMap;

    move-result-object v10

    const-string v8, "Token Not Authorized"

    move-object v9, p2

    .line 19
    invoke-virtual/range {v5 .. v10}, Llive/hms/video/error/ErrorFactory$b;->c(ILlive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 20
    :cond_6
    iget-object p2, p0, Llive/hms/video/signal/d/b;->c:Lkotlinx/coroutines/w;

    invoke-interface {p2}, Lkotlinx/coroutines/z1;->H()Z

    move-result p2

    if-eqz p2, :cond_7

    .line 21
    invoke-virtual {p0}, Llive/hms/video/signal/d/b;->D()Llive/hms/video/signal/b;

    move-result-object p2

    invoke-interface {p2, p1}, Llive/hms/video/signal/b;->d(Llive/hms/video/error/HMSException;)V

    goto :goto_1

    .line 22
    :cond_7
    iget-object p2, p0, Llive/hms/video/signal/d/b;->c:Lkotlinx/coroutines/w;

    invoke-interface {p2, p1}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    :goto_1
    return-void
.end method

.method public y(Lokhttp3/i0;Ljava/lang/String;)V
    .locals 14

    move-object v0, p0

    move-object/from16 v1, p2

    const-string v2, "webSocket"

    move-object v3, p1

    invoke-static {p1, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "text"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-super/range {p0 .. p2}, Llive/hms/video/signal/d/a;->y(Lokhttp3/i0;Ljava/lang/String;)V

    .line 2
    sget-object v2, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {v2}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object v2

    const-class v3, Lcom/google/gson/JsonObject;

    invoke-virtual {v2, v1, v3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/google/gson/JsonObject;

    const-string v3, "id"

    .line 3
    invoke-virtual {v2, v3}, Lcom/google/gson/JsonObject;->has(Ljava/lang/String;)Z

    move-result v4

    const-string v5, "] "

    const/4 v6, 0x0

    const-string v7, "JsonRPCSignal"

    if-eqz v4, :cond_2

    .line 4
    invoke-virtual {v2, v3}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    move-result-object v3

    .line 5
    iget-object v4, v0, Llive/hms/video/signal/d/b;->f:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    .line 6
    iget-object v4, v0, Llive/hms/video/signal/d/b;->f:Ljava/util/HashMap;

    invoke-virtual {v4, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    invoke-static {v3}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string v4, "callbacks.remove(id)!!"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Llive/hms/video/signal/d/b$a;

    const-string v4, "result"

    .line 7
    invoke-virtual {v2, v4}, Lcom/google/gson/JsonObject;->has(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_0

    .line 8
    invoke-virtual {v3}, Llive/hms/video/signal/d/b$a;->a()Lkotlinx/coroutines/w;

    move-result-object v1

    invoke-virtual {v2, v4}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/gson/JsonElement;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "response.get(\"result\").toString()"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v2}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    goto/16 :goto_0

    .line 9
    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Server Side Error: [size="

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v7, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "error"

    .line 10
    invoke-virtual {v2, v1}, Lcom/google/gson/JsonObject;->getAsJsonObject(Ljava/lang/String;)Lcom/google/gson/JsonObject;

    move-result-object v1

    .line 11
    sget-object v4, Llive/hms/video/error/ErrorFactory$e;->a:Llive/hms/video/error/ErrorFactory$e;

    const-string v2, "code"

    .line 12
    invoke-virtual {v1, v2}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v2

    invoke-virtual {v2}, Lcom/google/gson/JsonElement;->getAsInt()I

    move-result v5

    .line 13
    invoke-virtual {v3}, Llive/hms/video/signal/d/b$a;->b()Llive/hms/video/signal/HMSSignalMethod;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/signal/HMSSignalMethod;->toErrorAction()Llive/hms/video/error/ErrorFactory$Action;

    move-result-object v6

    const-string v2, "message"

    .line 14
    invoke-virtual {v1, v2}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    move-result-object v7

    const-string v1, "error.get(\"message\").asString"

    invoke-static {v7, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x18

    const/4 v11, 0x0

    .line 15
    invoke-static/range {v4 .. v11}, Llive/hms/video/error/ErrorFactory$e;->f(Llive/hms/video/error/ErrorFactory$e;ILlive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v1

    .line 16
    invoke-virtual {v3}, Llive/hms/video/signal/d/b$a;->a()Lkotlinx/coroutines/w;

    move-result-object v2

    invoke-interface {v2, v1}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    goto/16 :goto_0

    .line 17
    :cond_1
    sget-object v3, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-static {v7}, Llive/hms/video/utils/f;->a(Ljava/lang/String;)Lkotlinx/coroutines/j0;

    move-result-object v4

    const/4 v5, 0x0

    new-instance v1, Llive/hms/video/signal/d/b$f;

    invoke-direct {v1, p0, v2, v6}, Llive/hms/video/signal/d/b$f;-><init>(Llive/hms/video/signal/d/b;Lcom/google/gson/JsonObject;Lkotlin/t/d;)V

    const/4 v7, 0x2

    const/4 v8, 0x0

    move-object v6, v1

    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto/16 :goto_0

    :cond_2
    const-string v3, "method"

    .line 18
    invoke-virtual {v2, v3}, Lcom/google/gson/JsonObject;->has(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_9

    .line 19
    invoke-virtual {v2, v3}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v3

    invoke-virtual {v3}, Lcom/google/gson/JsonElement;->getAsString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "on-policy-change"

    .line 20
    invoke-static {v3, v4}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3

    iget-object v4, v0, Llive/hms/video/signal/d/b;->d:Lkotlinx/coroutines/w;

    invoke-interface {v4}, Lkotlinx/coroutines/z1;->H()Z

    move-result v4

    if-nez v4, :cond_3

    iget-object v4, v0, Llive/hms/video/signal/d/b;->d:Lkotlinx/coroutines/w;

    .line 21
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 22
    invoke-interface {v4, v8}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z

    .line 23
    :cond_3
    sget-object v4, Llive/hms/video/signal/HMSSignalMethod;->Companion:Llive/hms/video/signal/HMSSignalMethod$a;

    const-string v8, "methodStr"

    invoke-static {v3, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Llive/hms/video/signal/HMSSignalMethod$a;->a(Ljava/lang/String;)Llive/hms/video/signal/HMSSignalMethod;

    move-result-object v3

    .line 24
    sget-object v4, Llive/hms/video/signal/HMSSignalMethod;->SDK_NOTIFICATION:Llive/hms/video/signal/HMSSignalMethod;

    if-ne v3, v4, :cond_4

    .line 25
    sget-object v8, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-static {v7}, Llive/hms/video/utils/f;->a(Ljava/lang/String;)Lkotlinx/coroutines/j0;

    move-result-object v9

    const/4 v10, 0x0

    new-instance v11, Llive/hms/video/signal/d/b$g;

    invoke-direct {v11, p0, v2, v6}, Llive/hms/video/signal/d/b$g;-><init>(Llive/hms/video/signal/d/b;Lcom/google/gson/JsonObject;Lkotlin/t/d;)V

    const/4 v12, 0x2

    const/4 v13, 0x0

    invoke-static/range {v8 .. v13}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void

    .line 26
    :cond_4
    sget-object v4, Llive/hms/video/signal/d/c/a;->a:Llive/hms/video/signal/d/c/a$b;

    const-string v8, "params"

    invoke-virtual {v2, v8}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v9

    invoke-virtual {v9}, Lcom/google/gson/JsonElement;->getAsJsonObject()Lcom/google/gson/JsonObject;

    move-result-object v9

    const-string v10, "response.get(\"params\").asJsonObject"

    invoke-static {v9, v10}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v3, v9}, Llive/hms/video/signal/d/c/a$b;->a(Llive/hms/video/signal/HMSSignalMethod;Lcom/google/gson/JsonObject;)Llive/hms/video/signal/d/c/a;

    move-result-object v4

    .line 27
    instance-of v9, v4, Llive/hms/video/signal/d/c/a$w;

    if-eqz v9, :cond_5

    .line 28
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    invoke-virtual {v2, v8}, Lcom/google/gson/JsonObject;->get(Ljava/lang/String;)Lcom/google/gson/JsonElement;

    move-result-object v2

    const-string v3, "Ignoring unsupported notification: "

    invoke-static {v3, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v7, v2}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 29
    :cond_5
    sget-object v2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "[method="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v9, "] Received params="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2, v7, v8}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 30
    sget-object v2, Llive/hms/video/signal/d/b$b;->a:[I

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    aget v2, v2, v8

    const/4 v8, 0x1

    if-eq v2, v8, :cond_8

    const/4 v8, 0x2

    if-eq v2, v8, :cond_7

    const/4 v8, 0x3

    if-eq v2, v8, :cond_6

    .line 31
    sget-object v2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 32
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Received unknown "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " message from server, [size="

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 33
    invoke-virtual {v2, v7, v1}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 34
    :cond_6
    sget-object v8, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v9, 0x0

    const/4 v10, 0x0

    new-instance v11, Llive/hms/video/signal/d/b$j;

    invoke-direct {v11, v4, p0, v3, v6}, Llive/hms/video/signal/d/b$j;-><init>(Llive/hms/video/signal/d/c/a;Llive/hms/video/signal/d/b;Llive/hms/video/signal/HMSSignalMethod;Lkotlin/t/d;)V

    const/4 v12, 0x3

    const/4 v13, 0x0

    invoke-static/range {v8 .. v13}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_0

    .line 35
    :cond_7
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v2, 0x0

    const/4 v3, 0x0

    new-instance v5, Llive/hms/video/signal/d/b$i;

    invoke-direct {v5, p0, v4, v6}, Llive/hms/video/signal/d/b$i;-><init>(Llive/hms/video/signal/d/b;Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)V

    const/4 v6, 0x3

    const/4 v7, 0x0

    move-object v4, v5

    move v5, v6

    move-object v6, v7

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_0

    .line 36
    :cond_8
    sget-object v8, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v9, 0x0

    const/4 v10, 0x0

    new-instance v11, Llive/hms/video/signal/d/b$h;

    invoke-direct {v11, p0, v4, v6}, Llive/hms/video/signal/d/b$h;-><init>(Llive/hms/video/signal/d/b;Llive/hms/video/signal/d/c/a;Lkotlin/t/d;)V

    const/4 v12, 0x3

    const/4 v13, 0x0

    invoke-static/range {v8 .. v13}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_0

    .line 37
    :cond_9
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v3, "WebSocket message has no `method` or `id` field, message="

    invoke-static {v3, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v7, v2}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method
