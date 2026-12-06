.class final Lf2/e;
.super Ljava/lang/Object;
.source "Okio.kt"

# interfaces
.implements Lf2/a0;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 0

    return-void
.end method

.method public e0(Lf2/f;J)V
    .locals 1

    const-string v0, "source"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1, p2, p3}, Lf2/f;->e(J)V

    return-void
.end method

.method public flush()V
    .locals 0

    return-void
.end method

.method public j()Lf2/d0;
    .locals 1

    .line 1
    sget-object v0, Lf2/d0;->d:Lf2/d0;

    return-object v0
.end method
