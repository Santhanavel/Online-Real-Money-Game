.class public final Lokhttp3/e0$a$a;
.super Lokhttp3/e0;
.source "RequestBody.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/e0$a;->e(Lf2/i;Lokhttp3/a0;)Lokhttp3/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lf2/i;

.field final synthetic c:Lokhttp3/a0;


# direct methods
.method constructor <init>(Lf2/i;Lokhttp3/a0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/e0$a$a;->b:Lf2/i;

    iput-object p2, p0, Lokhttp3/e0$a$a;->c:Lokhttp3/a0;

    invoke-direct {p0}, Lokhttp3/e0;-><init>()V

    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/e0$a$a;->b:Lf2/i;

    invoke-virtual {v0}, Lf2/i;->v()I

    move-result v0

    int-to-long v0, v0

    return-wide v0
.end method

.method public b()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/e0$a$a;->c:Lokhttp3/a0;

    return-object v0
.end method

.method public h(Lf2/g;)V
    .locals 1

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lokhttp3/e0$a$a;->b:Lf2/i;

    invoke-interface {p1, v0}, Lf2/g;->s0(Lf2/i;)Lf2/g;

    return-void
.end method
