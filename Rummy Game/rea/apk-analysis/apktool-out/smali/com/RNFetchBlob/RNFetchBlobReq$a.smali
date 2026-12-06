.class Lcom/RNFetchBlob/RNFetchBlobReq$a;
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
.field final synthetic a:Lcom/RNFetchBlob/RNFetchBlobReq;


# direct methods
.method constructor <init>(Lcom/RNFetchBlob/RNFetchBlobReq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/RNFetchBlob/RNFetchBlobReq$a;->a:Lcom/RNFetchBlob/RNFetchBlobReq;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lokhttp3/y$a;)Lokhttp3/f0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/RNFetchBlob/RNFetchBlobReq$a;->a:Lcom/RNFetchBlob/RNFetchBlobReq;

    iget-object v0, v0, Lcom/RNFetchBlob/RNFetchBlobReq;->r:Ljava/util/ArrayList;

    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/x;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2
    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object v0

    invoke-interface {p1, v0}, Lokhttp3/y$a;->a(Lokhttp3/d0;)Lokhttp3/f0;

    move-result-object p1

    return-object p1
.end method
