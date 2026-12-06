.class final Lokhttp3/k0/e/d$a$a;
.super Lkotlin/u/d/m;
.source "DiskLruCache.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/k0/e/d$a;->f(I)Lf2/a0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/l<",
        "Ljava/io/IOException;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lokhttp3/k0/e/d$a;


# direct methods
.method constructor <init>(Lokhttp3/k0/e/d$a;I)V
    .locals 0

    iput-object p1, p0, Lokhttp3/k0/e/d$a$a;->a:Lokhttp3/k0/e/d$a;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/io/IOException;)V
    .locals 1

    const-string v0, "it"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object p1, p0, Lokhttp3/k0/e/d$a$a;->a:Lokhttp3/k0/e/d$a;

    iget-object p1, p1, Lokhttp3/k0/e/d$a;->d:Lokhttp3/k0/e/d;

    monitor-enter p1

    .line 2
    :try_start_0
    iget-object v0, p0, Lokhttp3/k0/e/d$a$a;->a:Lokhttp3/k0/e/d$a;

    invoke-virtual {v0}, Lokhttp3/k0/e/d$a;->c()V

    .line 3
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/io/IOException;

    invoke-virtual {p0, p1}, Lokhttp3/k0/e/d$a$a;->a(Ljava/io/IOException;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
