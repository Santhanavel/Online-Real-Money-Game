.class public final Llive/hms/video/signal/c/c$a;
.super Ljava/lang/Object;
.source "InitService.kt"

# interfaces
.implements Lokhttp3/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/signal/c/c;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/w<",
            "Llive/hms/video/signal/c/b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlinx/coroutines/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/w<",
            "Llive/hms/video/signal/c/b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/signal/c/c$a;->a:Lkotlinx/coroutines/w;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Lokhttp3/f;Lokhttp3/f0;)V
    .locals 10

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "response"

    invoke-static {p2, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "fetchInitConfig: response="

    .line 1
    invoke-static {p1, p2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "InitService"

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p2}, Lokhttp3/f0;->g()I

    move-result p1

    const/16 v1, 0xc8

    if-eq p1, v1, :cond_0

    .line 3
    sget-object v2, Llive/hms/video/error/ErrorFactory$b;->a:Llive/hms/video/error/ErrorFactory$b;

    .line 4
    invoke-virtual {p2}, Lokhttp3/f0;->g()I

    move-result v3

    .line 5
    sget-object v4, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    .line 6
    invoke-virtual {p2}, Lokhttp3/f0;->z()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Received "

    invoke-static {p2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x18

    const/4 v9, 0x0

    .line 7
    invoke-static/range {v2 .. v9}, Llive/hms/video/error/ErrorFactory$b;->d(Llive/hms/video/error/ErrorFactory$b;ILlive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 8
    iget-object p2, p0, Llive/hms/video/signal/c/c$a;->a:Lkotlinx/coroutines/w;

    invoke-interface {p2, p1}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    return-void

    .line 9
    :cond_0
    invoke-virtual {p2}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    const-string p2, ""

    if-nez p1, :cond_1

    :goto_0
    move-object v3, p2

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, Lokhttp3/g0;->p()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_0

    :cond_2
    move-object v3, p1

    .line 10
    :goto_1
    :try_start_0
    sget-object p1, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {p1}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object p1

    const-class v1, Llive/hms/video/signal/c/b;

    invoke-virtual {p1, v3, v1}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Llive/hms/video/signal/c/b;

    const-string v1, "fetchInitConfig: config="

    .line 11
    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    iget-object v1, p0, Llive/hms/video/signal/c/c$a;->a:Lkotlinx/coroutines/w;

    const-string v2, "config"

    invoke-static {p1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, p1}, Lkotlinx/coroutines/w;->E(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    move-object v5, p1

    .line 13
    sget-object v1, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 14
    sget-object v2, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    .line 15
    invoke-virtual {v5}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_3

    move-object v4, p2

    goto :goto_2

    :cond_3
    move-object v4, p1

    :goto_2
    const/4 v6, 0x0

    const/16 v7, 0x10

    const/4 v8, 0x0

    .line 16
    invoke-static/range {v1 .. v8}, Llive/hms/video/error/ErrorFactory$a;->d(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 17
    sget-object p2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "fetchInitConfig: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1, p1}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 18
    iget-object p2, p0, Llive/hms/video/signal/c/c$a;->a:Lkotlinx/coroutines/w;

    invoke-interface {p2, p1}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    :goto_3
    return-void
.end method

.method public d(Lokhttp3/f;Ljava/io/IOException;)V
    .locals 9

    const-string v0, "call"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "e"

    invoke-static {p2, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v0

    const-string v1, "fetchInitConfig: "

    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "InitService"

    invoke-virtual {p1, v1, v0, p2}, Llive/hms/video/utils/HMSLogger;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2
    sget-object v2, Llive/hms/video/error/ErrorFactory$b;->a:Llive/hms/video/error/ErrorFactory$b;

    .line 3
    sget-object v3, Llive/hms/video/error/ErrorFactory$Action;->INIT:Llive/hms/video/error/ErrorFactory$Action;

    invoke-virtual {p2}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    move-object v4, p1

    const/4 v6, 0x0

    const/16 v7, 0x8

    const/4 v8, 0x0

    move-object v5, p2

    invoke-static/range {v2 .. v8}, Llive/hms/video/error/ErrorFactory$b;->b(Llive/hms/video/error/ErrorFactory$b;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 4
    iget-object p2, p0, Llive/hms/video/signal/c/c$a;->a:Lkotlinx/coroutines/w;

    invoke-interface {p2, p1}, Lkotlinx/coroutines/w;->D(Ljava/lang/Throwable;)Z

    return-void
.end method
