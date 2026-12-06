.class public Lcom/facebook/react/modules/network/j;
.super Lokhttp3/g0;
.source "ProgressResponseBody.java"


# instance fields
.field private final b:Lokhttp3/g0;

.field private final c:Lcom/facebook/react/modules/network/h;

.field private d:Lf2/h;

.field private e:J


# direct methods
.method public constructor <init>(Lokhttp3/g0;Lcom/facebook/react/modules/network/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/react/modules/network/j;->b:Lokhttp3/g0;

    .line 3
    iput-object p2, p0, Lcom/facebook/react/modules/network/j;->c:Lcom/facebook/react/modules/network/h;

    const-wide/16 p1, 0x0

    .line 4
    iput-wide p1, p0, Lcom/facebook/react/modules/network/j;->e:J

    return-void
.end method

.method static synthetic s(Lcom/facebook/react/modules/network/j;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/modules/network/j;->e:J

    return-wide v0
.end method

.method static synthetic w(Lcom/facebook/react/modules/network/j;J)J
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/react/modules/network/j;->e:J

    return-wide p1
.end method

.method static synthetic x(Lcom/facebook/react/modules/network/j;)Lokhttp3/g0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/modules/network/j;->b:Lokhttp3/g0;

    return-object p0
.end method

.method static synthetic y(Lcom/facebook/react/modules/network/j;)Lcom/facebook/react/modules/network/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/modules/network/j;->c:Lcom/facebook/react/modules/network/h;

    return-object p0
.end method

.method private z(Lf2/c0;)Lf2/c0;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/modules/network/j$a;

    invoke-direct {v0, p0, p1}, Lcom/facebook/react/modules/network/j$a;-><init>(Lcom/facebook/react/modules/network/j;Lf2/c0;)V

    return-object v0
.end method


# virtual methods
.method public D()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/react/modules/network/j;->e:J

    return-wide v0
.end method

.method public f()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/modules/network/j;->b:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->f()J

    move-result-wide v0

    return-wide v0
.end method

.method public g()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/modules/network/j;->b:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->g()Lokhttp3/a0;

    move-result-object v0

    return-object v0
.end method

.method public m()Lf2/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/modules/network/j;->d:Lf2/h;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/react/modules/network/j;->b:Lokhttp3/g0;

    invoke-virtual {v0}, Lokhttp3/g0;->m()Lf2/h;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/facebook/react/modules/network/j;->z(Lf2/c0;)Lf2/c0;

    move-result-object v0

    invoke-static {v0}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/react/modules/network/j;->d:Lf2/h;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/modules/network/j;->d:Lf2/h;

    return-object v0
.end method
