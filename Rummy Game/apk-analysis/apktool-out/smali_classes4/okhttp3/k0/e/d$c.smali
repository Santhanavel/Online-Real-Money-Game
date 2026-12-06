.class public final Lokhttp3/k0/e/d$c;
.super Ljava/lang/Object;
.source "DiskLruCache.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/k0/e/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:J

.field private final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lf2/c0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Lokhttp3/k0/e/d;


# direct methods
.method public constructor <init>(Lokhttp3/k0/e/d;Ljava/lang/String;JLjava/util/List;[J)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Ljava/util/List<",
            "+",
            "Lf2/c0;",
            ">;[J)V"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sources"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lengths"

    invoke-static {p6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lokhttp3/k0/e/d$c;->d:Lokhttp3/k0/e/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lokhttp3/k0/e/d$c;->a:Ljava/lang/String;

    iput-wide p3, p0, Lokhttp3/k0/e/d$c;->b:J

    iput-object p5, p0, Lokhttp3/k0/e/d$c;->c:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a()Lokhttp3/k0/e/d$a;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d$c;->d:Lokhttp3/k0/e/d;

    iget-object v1, p0, Lokhttp3/k0/e/d$c;->a:Ljava/lang/String;

    iget-wide v2, p0, Lokhttp3/k0/e/d$c;->b:J

    invoke-virtual {v0, v1, v2, v3}, Lokhttp3/k0/e/d;->y(Ljava/lang/String;J)Lokhttp3/k0/e/d$a;

    move-result-object v0

    return-object v0
.end method

.method public final b(I)Lf2/c0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d$c;->c:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lf2/c0;

    return-object p1
.end method

.method public close()V
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/d$c;->c:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf2/c0;

    .line 2
    invoke-static {v1}, Lokhttp3/k0/c;->j(Ljava/io/Closeable;)V

    goto :goto_0

    :cond_0
    return-void
.end method
