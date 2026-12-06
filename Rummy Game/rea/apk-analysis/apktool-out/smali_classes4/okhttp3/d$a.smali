.class final Lokhttp3/d$a;
.super Lokhttp3/g0;
.source "Cache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final b:Lf2/h;

.field private final c:Lokhttp3/k0/e/d$c;

.field private final d:Ljava/lang/String;

.field private final e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lokhttp3/k0/e/d$c;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "snapshot"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    iput-object p1, p0, Lokhttp3/d$a;->c:Lokhttp3/k0/e/d$c;

    iput-object p2, p0, Lokhttp3/d$a;->d:Ljava/lang/String;

    iput-object p3, p0, Lokhttp3/d$a;->e:Ljava/lang/String;

    const/4 p2, 0x1

    .line 2
    invoke-virtual {p1, p2}, Lokhttp3/k0/e/d$c;->b(I)Lf2/c0;

    move-result-object p1

    .line 3
    new-instance p2, Lokhttp3/d$a$a;

    invoke-direct {p2, p0, p1, p1}, Lokhttp3/d$a$a;-><init>(Lokhttp3/d$a;Lf2/c0;Lf2/c0;)V

    .line 4
    invoke-static {p2}, Lf2/q;->d(Lf2/c0;)Lf2/h;

    move-result-object p1

    iput-object p1, p0, Lokhttp3/d$a;->b:Lf2/h;

    return-void
.end method


# virtual methods
.method public f()J
    .locals 3

    .line 1
    iget-object v0, p0, Lokhttp3/d$a;->e:Ljava/lang/String;

    const-wide/16 v1, -0x1

    if-eqz v0, :cond_0

    invoke-static {v0, v1, v2}, Lokhttp3/k0/c;->S(Ljava/lang/String;J)J

    move-result-wide v1

    :cond_0
    return-wide v1
.end method

.method public g()Lokhttp3/a0;
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/d$a;->d:Ljava/lang/String;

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
    iget-object v0, p0, Lokhttp3/d$a;->b:Lf2/h;

    return-object v0
.end method

.method public final s()Lokhttp3/k0/e/d$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/d$a;->c:Lokhttp3/k0/e/d$c;

    return-object v0
.end method
