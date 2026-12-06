.class public final Lokhttp3/internal/http2/d$e$d;
.super Lokhttp3/k0/f/a;
.source "TaskQueue.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/internal/http2/d$e;->b(ZLokhttp3/internal/http2/l;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic e:Lokhttp3/internal/http2/d$e;

.field final synthetic f:Z

.field final synthetic g:Lokhttp3/internal/http2/l;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLokhttp3/internal/http2/d$e;ZLokhttp3/internal/http2/l;)V
    .locals 0

    iput-object p5, p0, Lokhttp3/internal/http2/d$e$d;->e:Lokhttp3/internal/http2/d$e;

    iput-boolean p6, p0, Lokhttp3/internal/http2/d$e$d;->f:Z

    iput-object p7, p0, Lokhttp3/internal/http2/d$e$d;->g:Lokhttp3/internal/http2/l;

    .line 1
    invoke-direct {p0, p3, p4}, Lokhttp3/k0/f/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public f()J
    .locals 3

    .line 1
    iget-object v0, p0, Lokhttp3/internal/http2/d$e$d;->e:Lokhttp3/internal/http2/d$e;

    iget-boolean v1, p0, Lokhttp3/internal/http2/d$e$d;->f:Z

    iget-object v2, p0, Lokhttp3/internal/http2/d$e$d;->g:Lokhttp3/internal/http2/l;

    invoke-virtual {v0, v1, v2}, Lokhttp3/internal/http2/d$e;->o(ZLokhttp3/internal/http2/l;)V

    const-wide/16 v0, -0x1

    return-wide v0
.end method
