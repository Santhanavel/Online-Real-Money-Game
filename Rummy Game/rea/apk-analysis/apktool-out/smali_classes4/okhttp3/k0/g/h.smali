.class public final Lokhttp3/k0/g/h;
.super Lokhttp3/g0;
.source "RealResponseBody.kt"


# instance fields
.field private final b:Ljava/lang/String;

.field private final c:J

.field private final d:Lf2/h;


# direct methods
.method public constructor <init>(Ljava/lang/String;JLf2/h;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/g/h;->b:Ljava/lang/String;

    iput-wide p2, p0, Lokhttp3/k0/g/h;->c:J

    iput-object p4, p0, Lokhttp3/k0/g/h;->d:Lf2/h;

    return-void
.end method


# virtual methods
.method public f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lokhttp3/k0/g/h;->c:J

    return-wide v0
.end method

.method public g()Lokhttp3/a0;
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/k0/g/h;->b:Ljava/lang/String;

    if-eqz v0, :cond_0

    sget-object v1, Lokhttp3/a0;->f:Lokhttp3/a0$a;

    invoke-virtual {v1, v0}, Lokhttp3/a0$a;->b(Ljava/lang/String;)Lokhttp3/a0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public m()Lf2/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/g/h;->d:Lf2/h;

    return-object v0
.end method
