.class public final Lokhttp3/d$a$a;
.super Lf2/l;
.source "Cache.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/d$a;-><init>(Lokhttp3/k0/e/d$c;Ljava/lang/String;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lokhttp3/d$a;


# direct methods
.method constructor <init>(Lokhttp3/d$a;Lf2/c0;Lf2/c0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lf2/c0;",
            "Lf2/c0;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lokhttp3/d$a$a;->b:Lokhttp3/d$a;

    invoke-direct {p0, p3}, Lf2/l;-><init>(Lf2/c0;)V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lokhttp3/d$a$a;->b:Lokhttp3/d$a;

    invoke-virtual {v0}, Lokhttp3/d$a;->s()Lokhttp3/k0/e/d$c;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/k0/e/d$c;->close()V

    .line 2
    invoke-super {p0}, Lf2/l;->close()V

    return-void
.end method
