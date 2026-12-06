.class public final Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;
.super Ljava/lang/Object;
.source "HttpRequestHandler.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$HMAC_DATA_TYPE;,
        Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;
    }
.end annotation


# instance fields
.field private final JSON:Lokhttp3/a0;

.field private client:Lokhttp3/c0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "application/json; charset=utf-8"

    .line 2
    invoke-static {v0}, Lokhttp3/a0;->e(Ljava/lang/String;)Lokhttp3/a0;

    move-result-object v0

    iput-object v0, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->JSON:Lokhttp3/a0;

    .line 3
    new-instance v0, Lokhttp3/c0;

    invoke-direct {v0}, Lokhttp3/c0;-><init>()V

    iput-object v0, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->client:Lokhttp3/c0;

    return-void
.end method

.method private final getHmac(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-eqz p2, :cond_1

    if-eqz p3, :cond_1

    if-eqz p1, :cond_1

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "FSDK get hmac post started"

    .line 2
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 3
    new-instance v0, Lokhttp3/d0$a;

    invoke-direct {v0}, Lokhttp3/d0$a;-><init>()V

    const-string v1, "app-version"

    .line 4
    invoke-virtual {v0, v1, p3}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p3, "request-id"

    .line 5
    invoke-virtual {v0, p3, p2}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p2, "accessKey"

    .line 6
    invoke-virtual {v0, p2, p4}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p2, "event_type"

    const-string p3, "DEVICE"

    .line 7
    invoke-virtual {v0, p2, p3}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p2, "Content-Type"

    const-string p3, "application/json"

    .line 8
    invoke-virtual {v0, p2, p3}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 9
    invoke-virtual {v0, p1}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 10
    invoke-virtual {v0}, Lokhttp3/d0$a;->d()Lokhttp3/d0$a;

    .line 11
    invoke-virtual {v0}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p2

    const-string p3, "Builder()\n              \u2026\n                .build()"

    invoke-static {p2, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    iget-object p3, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->client:Lokhttp3/c0;

    invoke-virtual {p3, p2}, Lokhttp3/c0;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p2

    invoke-static {p2}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->execute(Lokhttp3/f;)Lokhttp3/f0;

    move-result-object p2

    .line 13
    invoke-virtual {p2}, Lokhttp3/f0;->g()I

    move-result p3

    const/16 p4, 0x12c

    if-ge p3, p4, :cond_0

    .line 14
    invoke-virtual {p2}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lokhttp3/g0;->p()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 15
    :cond_0
    new-instance p3, Ljava/lang/Exception;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "request failed with status code"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lokhttp3/f0;->g()I

    move-result p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p3

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public static synthetic gethmacKey$default(Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ILjava/lang/Object;)Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;
    .locals 9

    and-int/lit8 v0, p8, 0x40

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    move-object v8, v0

    goto :goto_0

    :cond_0
    move-object/from16 v8, p7

    :goto_0
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move-object v7, p6

    .line 1
    invoke-virtual/range {v1 .. v8}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->gethmacKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final getJSON()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->JSON:Lokhttp3/a0;

    return-object v0
.end method

.method public final gethmacKey(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;
    .locals 1

    const-string v0, "releaseVersion"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workerSessionId"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "brand"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "baseurl"

    invoke-static {p4, p3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "path"

    invoke-static {p5, p3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "accessKey"

    invoke-static {p6, p3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    invoke-static {p4, p5}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    if-eqz p7, :cond_0

    .line 2
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, "/v"

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    .line 3
    :cond_0
    invoke-direct {p0, p3, p2, p1, p6}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->getHmac(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    new-instance p2, Lcom/google/gson/GsonBuilder;

    invoke-direct {p2}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object p2

    invoke-virtual {p2}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object p2

    .line 5
    const-class p3, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$HMAC_DATA_TYPE;

    invoke-virtual {p2, p1, p3}, Lcom/google/gson/Gson;->fromJson(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "gson.fromJson(response, \u2026AC_DATA_TYPE::class.java)"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$HMAC_DATA_TYPE;

    .line 6
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$HMAC_DATA_TYPE;->getHmk()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 7
    invoke-virtual {p1}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$HMAC_DATA_TYPE;->getMk()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    if-eqz p2, :cond_1

    .line 8
    new-instance p3, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;

    invoke-direct {p3, p2, p1}, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler$CRYPTO_KEY_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object p3

    .line 9
    :cond_1
    new-instance p1, Ljava/lang/Exception;

    const-string p2, "No hmac key data in the reponse body"

    invoke-direct {p1, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p1

    .line 10
    new-instance p2, Ljava/lang/Exception;

    invoke-virtual {p1}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public final post(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "json"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "requestId"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accessKey"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK post started"

    .line 1
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->JSON:Lokhttp3/a0;

    invoke-static {v1, p2}, Lokhttp3/e0;->c(Lokhttp3/a0;Ljava/lang/String;)Lokhttp3/e0;

    move-result-object p2

    const-string v1, "create(JSON, json)"

    invoke-static {p2, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v1, Lokhttp3/d0$a;

    invoke-direct {v1}, Lokhttp3/d0$a;-><init>()V

    const-string v2, "request-id"

    .line 4
    invoke-virtual {v1, v2, p3}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 5
    invoke-virtual {v1, v0, p4}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p3, "event_type"

    const-string p4, "DEVICE"

    .line 6
    invoke-virtual {v1, p3, p4}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p3, "Content-Type"

    const-string p4, "application/json"

    .line 7
    invoke-virtual {v1, p3, p4}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 8
    invoke-virtual {v1, p1}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 9
    invoke-virtual {v1, p2}, Lokhttp3/d0$a;->h(Lokhttp3/e0;)Lokhttp3/d0$a;

    .line 10
    invoke-virtual {v1}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p2

    const-string p3, "Builder()\n              \u2026\n                .build()"

    invoke-static {p2, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object p3, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->client:Lokhttp3/c0;

    invoke-virtual {p3, p2}, Lokhttp3/c0;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p2

    invoke-static {p2}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->execute(Lokhttp3/f;)Lokhttp3/f0;

    move-result-object p2

    sget-object p3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 12
    invoke-virtual {p2}, Lokhttp3/f0;->g()I

    move-result p4

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p4

    const-string v0, "FSDK post done with code "

    invoke-static {v0, p4}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 13
    invoke-virtual {p2}, Lokhttp3/f0;->g()I

    move-result p3

    const/16 p4, 0x12c

    if-ge p3, p4, :cond_0

    .line 14
    invoke-virtual {p2}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lokhttp3/g0;->p()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 15
    :cond_0
    new-instance p3, Ljava/lang/Exception;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "request failed with status code"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lokhttp3/f0;->g()I

    move-result p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p3
.end method

.method public final postCpp(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "releaseVersion"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workerSessionId"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "brand"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "url"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accessKey"

    invoke-static {p6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    new-instance v1, Lcom/gameskraft/fraudsdk/helpers/DATA_CPP;

    invoke-direct {v1, p1, p3, p5}, Lcom/gameskraft/fraudsdk/helpers/DATA_CPP;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    new-instance p1, Lcom/google/gson/GsonBuilder;

    invoke-direct {p1}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {p1}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object p1

    .line 3
    invoke-virtual {p1, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    sget-object p3, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p5, "FSDK CPP post started"

    .line 4
    invoke-virtual {p3, p5}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 5
    iget-object p3, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->JSON:Lokhttp3/a0;

    invoke-static {p3, p1}, Lokhttp3/e0;->c(Lokhttp3/a0;Ljava/lang/String;)Lokhttp3/e0;

    move-result-object p1

    const-string p3, "create(JSON, json)"

    invoke-static {p1, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p3, Lokhttp3/d0$a;

    invoke-direct {p3}, Lokhttp3/d0$a;-><init>()V

    const-string p5, "request-id"

    .line 7
    invoke-virtual {p3, p5, p2}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 8
    invoke-virtual {p3, v0, p6}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p2, "event_type"

    const-string p5, "DEVICE"

    .line 9
    invoke-virtual {p3, p2, p5}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p2, "Content-Type"

    const-string p5, "application/json"

    .line 10
    invoke-virtual {p3, p2, p5}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 11
    invoke-virtual {p3, p4}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 12
    invoke-virtual {p3, p1}, Lokhttp3/d0$a;->h(Lokhttp3/e0;)Lokhttp3/d0$a;

    .line 13
    invoke-virtual {p3}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p1

    const-string p2, "Builder()\n              \u2026\n                .build()"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    iget-object p2, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->client:Lokhttp3/c0;

    invoke-virtual {p2, p1}, Lokhttp3/c0;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->execute(Lokhttp3/f;)Lokhttp3/f0;

    move-result-object p1

    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p3, "FSDK CPP post done with code: "

    .line 15
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result p5

    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p5

    invoke-static {p3, p5}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 16
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result p2

    const/16 p3, 0x12c

    if-ge p2, p3, :cond_0

    .line 17
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 18
    :cond_0
    new-instance p2, Ljava/lang/Exception;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, "request failed with status code"

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result p1

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p1

    .line 19
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string p3, "FSDK CPP Request Error: "

    .line 20
    invoke-static {p3, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final postMemDump(Ljava/lang/String;Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const-string v0, "url"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "data"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "requestId"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "accessKey"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    const-string v1, "FSDK analytics post started"

    .line 1
    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {v2, v1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 2
    new-instance v1, Lcom/google/gson/GsonBuilder;

    invoke-direct {v1}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v1}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v1

    .line 3
    invoke-virtual {v1, p2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    .line 4
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->JSON:Lokhttp3/a0;

    invoke-static {v1, p2}, Lokhttp3/e0;->c(Lokhttp3/a0;Ljava/lang/String;)Lokhttp3/e0;

    move-result-object p2

    const-string v1, "create(JSON, json)"

    invoke-static {p2, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    new-instance v1, Lokhttp3/d0$a;

    invoke-direct {v1}, Lokhttp3/d0$a;-><init>()V

    const-string v2, "request-id"

    .line 6
    invoke-virtual {v1, v2, p3}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 7
    invoke-virtual {v1, v0, p4}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p3, "event_type"

    const-string p4, "DEVICE"

    .line 8
    invoke-virtual {v1, p3, p4}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    const-string p3, "Content-Type"

    const-string p4, "application/json"

    .line 9
    invoke-virtual {v1, p3, p4}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 10
    invoke-virtual {v1, p1}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 11
    invoke-virtual {v1, p2}, Lokhttp3/d0$a;->h(Lokhttp3/e0;)Lokhttp3/d0$a;

    .line 12
    invoke-virtual {v1}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object p1

    const-string p2, "Builder()\n              \u2026\n                .build()"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    iget-object p2, p0, Lcom/gameskraft/fraudsdk/helpers/HttpRequestHandler;->client:Lokhttp3/c0;

    invoke-virtual {p2, p1}, Lokhttp3/c0;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->execute(Lokhttp3/f;)Lokhttp3/f0;

    move-result-object p1

    const-string p2, "FSDK analytics post done with code: "

    .line 14
    invoke-virtual {p1}, Lokhttp3/f0;->g()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 15
    sget-object p2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p2, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
