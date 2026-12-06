.class public final Lokhttp3/internal/http2/d$e$a;
.super Lokhttp3/k0/f/a;
.source "TaskQueue.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/internal/http2/d$e;->o(ZLokhttp3/internal/http2/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic e:Lokhttp3/internal/http2/d$e;

.field final synthetic f:Lkotlin/u/d/x;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLokhttp3/internal/http2/d$e;Lkotlin/u/d/x;ZLokhttp3/internal/http2/l;Lkotlin/u/d/w;Lkotlin/u/d/x;)V
    .locals 0

    iput-object p5, p0, Lokhttp3/internal/http2/d$e$a;->e:Lokhttp3/internal/http2/d$e;

    iput-object p6, p0, Lokhttp3/internal/http2/d$e$a;->f:Lkotlin/u/d/x;

    .line 1
    invoke-direct {p0, p3, p4}, Lokhttp3/k0/f/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public f()J
    .locals 3

    .line 1
    iget-object v0, p0, Lokhttp3/internal/http2/d$e$a;->e:Lokhttp3/internal/http2/d$e;

    iget-object v0, v0, Lokhttp3/internal/http2/d$e;->b:Lokhttp3/internal/http2/d;

    invoke-virtual {v0}, Lokhttp3/internal/http2/d;->Y()Lokhttp3/internal/http2/d$d;

    move-result-object v0

    iget-object v1, p0, Lokhttp3/internal/http2/d$e$a;->e:Lokhttp3/internal/http2/d$e;

    iget-object v1, v1, Lokhttp3/internal/http2/d$e;->b:Lokhttp3/internal/http2/d;

    iget-object v2, p0, Lokhttp3/internal/http2/d$e$a;->f:Lkotlin/u/d/x;

    iget-object v2, v2, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v2, Lokhttp3/internal/http2/l;

    invoke-virtual {v0, v1, v2}, Lokhttp3/internal/http2/d$d;->a(Lokhttp3/internal/http2/d;Lokhttp3/internal/http2/l;)V

    const-wide/16 v0, -0x1

    return-wide v0
.end method
