.class public final Lokhttp3/internal/connection/g$c;
.super Lokhttp3/k0/m/d$c;
.source "RealConnection.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/internal/connection/g;->x(Lokhttp3/internal/connection/c;)Lokhttp3/k0/m/d$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic d:Lokhttp3/internal/connection/c;


# direct methods
.method constructor <init>(Lokhttp3/internal/connection/c;Lf2/h;Lf2/g;ZLf2/h;Lf2/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/internal/connection/g$c;->d:Lokhttp3/internal/connection/c;

    invoke-direct {p0, p4, p5, p6}, Lokhttp3/k0/m/d$c;-><init>(ZLf2/h;Lf2/g;)V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 6

    .line 1
    iget-object v0, p0, Lokhttp3/internal/connection/g$c;->d:Lokhttp3/internal/connection/c;

    const-wide/16 v1, -0x1

    const/4 v3, 0x1

    const/4 v4, 0x1

    const/4 v5, 0x0

    invoke-virtual/range {v0 .. v5}, Lokhttp3/internal/connection/c;->a(JZZLjava/io/IOException;)Ljava/io/IOException;

    return-void
.end method
