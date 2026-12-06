.class final Lokhttp3/internal/connection/g$a;
.super Lkotlin/u/d/m;
.source "RealConnection.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/internal/connection/g;->i(Lokhttp3/internal/connection/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Ljava/util/List<",
        "+",
        "Ljava/security/cert/Certificate;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lokhttp3/h;

.field final synthetic b:Lokhttp3/v;

.field final synthetic c:Lokhttp3/a;


# direct methods
.method constructor <init>(Lokhttp3/h;Lokhttp3/v;Lokhttp3/a;)V
    .locals 0

    iput-object p1, p0, Lokhttp3/internal/connection/g$a;->a:Lokhttp3/h;

    iput-object p2, p0, Lokhttp3/internal/connection/g$a;->b:Lokhttp3/v;

    iput-object p3, p0, Lokhttp3/internal/connection/g$a;->c:Lokhttp3/a;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/security/cert/Certificate;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/g$a;->a:Lokhttp3/h;

    invoke-virtual {v0}, Lokhttp3/h;->d()Lokhttp3/k0/l/c;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iget-object v1, p0, Lokhttp3/internal/connection/g$a;->b:Lokhttp3/v;

    invoke-virtual {v1}, Lokhttp3/v;->d()Ljava/util/List;

    move-result-object v1

    .line 2
    iget-object v2, p0, Lokhttp3/internal/connection/g$a;->c:Lokhttp3/a;

    invoke-virtual {v2}, Lokhttp3/a;->l()Lokhttp3/x;

    move-result-object v2

    invoke-virtual {v2}, Lokhttp3/x;->h()Ljava/lang/String;

    move-result-object v2

    .line 3
    invoke-virtual {v0, v1, v2}, Lokhttp3/k0/l/c;->a(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lokhttp3/internal/connection/g$a;->a()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
