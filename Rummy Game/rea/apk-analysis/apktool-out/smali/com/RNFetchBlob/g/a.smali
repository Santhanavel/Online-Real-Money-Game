.class public Lcom/RNFetchBlob/g/a;
.super Lokhttp3/g0;
.source "RNFetchBlobDefaultResp.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/RNFetchBlob/g/a$a;
    }
.end annotation


# instance fields
.field b:Ljava/lang/String;

.field c:Lcom/facebook/react/bridge/ReactApplicationContext;

.field d:Lokhttp3/g0;

.field e:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Lokhttp3/g0;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/RNFetchBlob/g/a;->e:Z

    .line 3
    iput-object p1, p0, Lcom/RNFetchBlob/g/a;->c:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 4
    iput-object p2, p0, Lcom/RNFetchBlob/g/a;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/RNFetchBlob/g/a;->d:Lokhttp3/g0;

    .line 6
    iput-boolean p4, p0, Lcom/RNFetchBlob/g/a;->e:Z

    return-void
.end method


# virtual methods
.method public f()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/RNFetchBlob/g/a;->d:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->f()J

    move-result-wide v0

    return-wide v0
.end method

.method public g()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/RNFetchBlob/g/a;->d:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->g()Lokhttp3/a0;

    move-result-object v0

    return-object v0
.end method

.method public m()Lf2/h;
    .locals 2

    .line 1
    new-instance v0, Lcom/RNFetchBlob/g/a$a;

    iget-object v1, p0, Lcom/RNFetchBlob/g/a;->d:Lokhttp3/g0;

    invoke-virtual {v1}, Lokhttp3/g0;->m()Lf2/h;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Lcom/RNFetchBlob/g/a$a;-><init>(Lcom/RNFetchBlob/g/a;Lf2/h;)V

    invoke-static {v0}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object v0

    return-object v0
.end method
