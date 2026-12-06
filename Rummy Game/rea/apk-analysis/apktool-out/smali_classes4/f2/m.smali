.class public Lf2/m;
.super Lf2/d0;
.source "ForwardingTimeout.kt"


# instance fields
.field private e:Lf2/d0;


# direct methods
.method public constructor <init>(Lf2/d0;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lf2/d0;-><init>()V

    iput-object p1, p0, Lf2/m;->e:Lf2/d0;

    return-void
.end method


# virtual methods
.method public a()Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0}, Lf2/d0;->a()Lf2/d0;

    move-result-object v0

    return-object v0
.end method

.method public b()Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0}, Lf2/d0;->b()Lf2/d0;

    move-result-object v0

    return-object v0
.end method

.method public c()J
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0}, Lf2/d0;->c()J

    move-result-wide v0

    return-wide v0
.end method

.method public d(J)Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0, p1, p2}, Lf2/d0;->d(J)Lf2/d0;

    move-result-object p1

    return-object p1
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0}, Lf2/d0;->e()Z

    move-result v0

    return v0
.end method

.method public f()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0}, Lf2/d0;->f()V

    return-void
.end method

.method public g(JLjava/util/concurrent/TimeUnit;)Lf2/d0;
    .locals 1

    const-string v0, "unit"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0, p1, p2, p3}, Lf2/d0;->g(JLjava/util/concurrent/TimeUnit;)Lf2/d0;

    move-result-object p1

    return-object p1
.end method

.method public h()J
    .locals 2

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    invoke-virtual {v0}, Lf2/d0;->h()J

    move-result-wide v0

    return-wide v0
.end method

.method public final i()Lf2/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lf2/m;->e:Lf2/d0;

    return-object v0
.end method

.method public final j(Lf2/d0;)Lf2/m;
    .locals 1

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lf2/m;->e:Lf2/d0;

    return-object p0
.end method
