.class Lcom/RNFetchBlob/RNFetchBlobReq$b;
.super Ljava/lang/Object;
.source "RNFetchBlobReq.java"

# interfaces
.implements Lokhttp3/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/RNFetchBlob/RNFetchBlobReq;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lokhttp3/d0;

.field final synthetic b:Lcom/RNFetchBlob/RNFetchBlobReq;


# direct methods
.method constructor <init>(Lcom/RNFetchBlob/RNFetchBlobReq;Lokhttp3/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iput-object p2, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->a:Lokhttp3/d0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lokhttp3/y$a;)Lokhttp3/f0;
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->a:Lokhttp3/d0;

    invoke-interface {p1, v1}, Lokhttp3/y$a;->a(Lokhttp3/d0;)Lokhttp3/f0;

    move-result-object v1

    .line 2
    sget-object v2, Lcom/RNFetchBlob/RNFetchBlobReq$d;->b:[I

    iget-object v3, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v3, v3, Lcom/RNFetchBlob/RNFetchBlobReq;->n:Lcom/RNFetchBlob/RNFetchBlobReq$ResponseType;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    aget v2, v2, v3

    if-eq v2, v0, :cond_1

    const/4 v3, 0x2

    if-eq v2, v3, :cond_0

    .line 3
    new-instance v2, Lcom/RNFetchBlob/g/a;

    sget-object v3, Lcom/RNFetchBlob/RNFetchBlob;->RCTContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v4, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v4, v4, Lcom/RNFetchBlob/RNFetchBlobReq;->b:Ljava/lang/String;

    .line 4
    invoke-virtual {v1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v5

    iget-object v6, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v6, v6, Lcom/RNFetchBlob/RNFetchBlobReq;->a:Lcom/RNFetchBlob/b;

    iget-object v6, v6, Lcom/RNFetchBlob/b;->k:Ljava/lang/Boolean;

    .line 5
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-direct {v2, v3, v4, v5, v6}, Lcom/RNFetchBlob/g/a;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/g0;Z)V

    goto :goto_0

    .line 6
    :cond_0
    new-instance v2, Lcom/RNFetchBlob/g/b;

    sget-object v8, Lcom/RNFetchBlob/RNFetchBlob;->RCTContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v3, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v9, v3, Lcom/RNFetchBlob/RNFetchBlobReq;->b:Ljava/lang/String;

    .line 7
    invoke-virtual {v1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v10

    iget-object v3, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v11, v3, Lcom/RNFetchBlob/RNFetchBlobReq;->f:Ljava/lang/String;

    iget-object v3, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v3, v3, Lcom/RNFetchBlob/RNFetchBlobReq;->a:Lcom/RNFetchBlob/b;

    iget-object v3, v3, Lcom/RNFetchBlob/b;->i:Ljava/lang/Boolean;

    .line 8
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    move-object v7, v2

    invoke-direct/range {v7 .. v12}, Lcom/RNFetchBlob/g/b;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/g0;Ljava/lang/String;Z)V

    goto :goto_0

    .line 9
    :cond_1
    new-instance v2, Lcom/RNFetchBlob/g/a;

    sget-object v3, Lcom/RNFetchBlob/RNFetchBlob;->RCTContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v4, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v4, v4, Lcom/RNFetchBlob/RNFetchBlobReq;->b:Ljava/lang/String;

    .line 10
    invoke-virtual {v1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object v5

    iget-object v6, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v6, v6, Lcom/RNFetchBlob/RNFetchBlobReq;->a:Lcom/RNFetchBlob/b;

    iget-object v6, v6, Lcom/RNFetchBlob/b;->k:Ljava/lang/Boolean;

    .line 11
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-direct {v2, v3, v4, v5, v6}, Lcom/RNFetchBlob/g/a;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/g0;Z)V

    .line 12
    :goto_0
    invoke-virtual {v1}, Lokhttp3/f0;->E()Lokhttp3/f0$a;

    move-result-object v1

    invoke-virtual {v1, v2}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1
    :try_end_0
    .catch Ljava/net/SocketException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    return-object p1

    .line 13
    :catch_0
    iget-object v1, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iput-boolean v0, v1, Lcom/RNFetchBlob/RNFetchBlobReq;->q:Z

    goto :goto_1

    .line 14
    :catch_1
    iget-object v1, p0, Lcom/RNFetchBlob/RNFetchBlobReq$b;->b:Lcom/RNFetchBlob/RNFetchBlobReq;

    iput-boolean v0, v1, Lcom/RNFetchBlob/RNFetchBlobReq;->q:Z

    .line 15
    :catch_2
    :goto_1
    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object v0

    invoke-interface {p1, v0}, Lokhttp3/y$a;->a(Lokhttp3/d0;)Lokhttp3/f0;

    move-result-object p1

    return-object p1
.end method
