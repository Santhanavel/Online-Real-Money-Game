.class final Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$a;
.super Ljava/lang/Object;
.source "FastImageOkHttpProgressGlideModule.java"

# interfaces
.implements Lokhttp3/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule;->createInterceptor(Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;)Lokhttp3/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;


# direct methods
.method constructor <init>(Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$a;->a:Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lokhttp3/y$a;)Lokhttp3/f0;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lokhttp3/y$a;->H()Lokhttp3/d0;

    move-result-object v0

    .line 2
    invoke-interface {p1, v0}, Lokhttp3/y$a;->a(Lokhttp3/d0;)Lokhttp3/f0;

    move-result-object p1

    .line 3
    invoke-virtual {v0}, Lokhttp3/d0;->l()Lokhttp3/x;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/x;->toString()Ljava/lang/String;

    move-result-object v0

    .line 4
    invoke-virtual {p1}, Lokhttp3/f0;->E()Lokhttp3/f0$a;

    move-result-object v1

    new-instance v2, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;

    .line 5
    invoke-virtual {p1}, Lokhttp3/f0;->a()Lokhttp3/g0;

    move-result-object p1

    iget-object v3, p0, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$a;->a:Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;

    invoke-direct {v2, v0, p1, v3}, Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$c;-><init>(Ljava/lang/String;Lokhttp3/g0;Lcom/dylanvann/fastimage/FastImageOkHttpProgressGlideModule$d;)V

    invoke-virtual {v1, v2}, Lokhttp3/f0$a;->b(Lokhttp3/g0;)Lokhttp3/f0$a;

    .line 6
    invoke-virtual {v1}, Lokhttp3/f0$a;->c()Lokhttp3/f0;

    move-result-object p1

    return-object p1
.end method
