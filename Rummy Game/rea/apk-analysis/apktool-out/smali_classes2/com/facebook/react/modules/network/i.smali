.class public Lcom/facebook/react/modules/network/i;
.super Lokhttp3/e0;
.source "ProgressRequestBody.java"


# instance fields
.field private final b:Lokhttp3/e0;

.field private final c:Lcom/facebook/react/modules/network/h;

.field private d:J


# direct methods
.method public constructor <init>(Lokhttp3/e0;Lcom/facebook/react/modules/network/h;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lokhttp3/e0;-><init>()V

    const-wide/16 v0, 0x0

    .line 2
    iput-wide v0, p0, Lcom/facebook/react/modules/network/i;->d:J

    .line 3
    iput-object p1, p0, Lcom/facebook/react/modules/network/i;->b:Lokhttp3/e0;

    .line 4
    iput-object p2, p0, Lcom/facebook/react/modules/network/i;->c:Lcom/facebook/react/modules/network/h;

    return-void
.end method

.method static synthetic i(Lcom/facebook/react/modules/network/i;)Lcom/facebook/react/modules/network/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/modules/network/i;->c:Lcom/facebook/react/modules/network/h;

    return-object p0
.end method

.method private j(Lf2/g;)Lf2/a0;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/modules/network/i$a;

    .line 2
    invoke-interface {p1}, Lf2/g;->E0()Ljava/io/OutputStream;

    move-result-object p1

    invoke-direct {v0, p0, p1}, Lcom/facebook/react/modules/network/i$a;-><init>(Lcom/facebook/react/modules/network/i;Ljava/io/OutputStream;)V

    .line 3
    invoke-static {v0}, Lf2/q;->g(Ljava/io/OutputStream;)Lf2/a0;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public a()J
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/modules/network/i;->d:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/react/modules/network/i;->b:Lokhttp3/e0;

    invoke-virtual {v0}, Lokhttp3/e0;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/facebook/react/modules/network/i;->d:J

    .line 3
    :cond_0
    iget-wide v0, p0, Lcom/facebook/react/modules/network/i;->d:J

    return-wide v0
.end method

.method public b()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/modules/network/i;->b:Lokhttp3/e0;

    invoke-virtual {v0}, Lokhttp3/e0;->b()Lokhttp3/a0;

    move-result-object v0

    return-object v0
.end method

.method public h(Lf2/g;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/modules/network/i;->j(Lf2/g;)Lf2/a0;

    move-result-object p1

    invoke-static {p1}, Lf2/q;->c(Lf2/a0;)Lf2/g;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/modules/network/i;->a()J

    .line 3
    iget-object v0, p0, Lcom/facebook/react/modules/network/i;->b:Lokhttp3/e0;

    invoke-virtual {v0, p1}, Lokhttp3/e0;->h(Lf2/g;)V

    .line 4
    invoke-interface {p1}, Lf2/g;->flush()V

    return-void
.end method
