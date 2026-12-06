.class public final Lokhttp3/internal/http2/a;
.super Ljava/lang/Object;
.source "Header.kt"


# static fields
.field public static final d:Lf2/i;

.field public static final e:Lf2/i;

.field public static final f:Lf2/i;

.field public static final g:Lf2/i;

.field public static final h:Lf2/i;

.field public static final i:Lf2/i;


# instance fields
.field public final a:I

.field public final b:Lf2/i;

.field public final c:Lf2/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    const-string v1, ":"

    invoke-virtual {v0, v1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    sput-object v0, Lokhttp3/internal/http2/a;->d:Lf2/i;

    .line 2
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    const-string v1, ":status"

    invoke-virtual {v0, v1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    sput-object v0, Lokhttp3/internal/http2/a;->e:Lf2/i;

    .line 3
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    const-string v1, ":method"

    invoke-virtual {v0, v1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    sput-object v0, Lokhttp3/internal/http2/a;->f:Lf2/i;

    .line 4
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    const-string v1, ":path"

    invoke-virtual {v0, v1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    sput-object v0, Lokhttp3/internal/http2/a;->g:Lf2/i;

    .line 5
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    const-string v1, ":scheme"

    invoke-virtual {v0, v1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    sput-object v0, Lokhttp3/internal/http2/a;->h:Lf2/i;

    .line 6
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    const-string v1, ":authority"

    invoke-virtual {v0, v1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    sput-object v0, Lokhttp3/internal/http2/a;->i:Lf2/i;

    return-void
.end method

.method public constructor <init>(Lf2/i;Lf2/i;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokhttp3/internal/http2/a;->b:Lf2/i;

    iput-object p2, p0, Lokhttp3/internal/http2/a;->c:Lf2/i;

    .line 2
    invoke-virtual {p1}, Lf2/i;->v()I

    move-result p1

    add-int/lit8 p1, p1, 0x20

    iget-object p2, p0, Lokhttp3/internal/http2/a;->c:Lf2/i;

    invoke-virtual {p2}, Lf2/i;->v()I

    move-result p2

    add-int/2addr p1, p2

    iput p1, p0, Lokhttp3/internal/http2/a;->a:I

    return-void
.end method

.method public constructor <init>(Lf2/i;Ljava/lang/String;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    invoke-virtual {v0, p2}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lokhttp3/internal/http2/a;-><init>(Lf2/i;Lf2/i;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    invoke-virtual {v0, p1}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object p1

    sget-object v0, Lf2/i;->e:Lf2/i$a;

    invoke-virtual {v0, p2}, Lf2/i$a;->d(Ljava/lang/String;)Lf2/i;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lokhttp3/internal/http2/a;-><init>(Lf2/i;Lf2/i;)V

    return-void
.end method


# virtual methods
.method public final a()Lf2/i;
    .locals 1

    iget-object v0, p0, Lokhttp3/internal/http2/a;->b:Lf2/i;

    return-object v0
.end method

.method public final b()Lf2/i;
    .locals 1

    iget-object v0, p0, Lokhttp3/internal/http2/a;->c:Lf2/i;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Lokhttp3/internal/http2/a;

    if-eqz v0, :cond_0

    check-cast p1, Lokhttp3/internal/http2/a;

    iget-object v0, p0, Lokhttp3/internal/http2/a;->b:Lf2/i;

    iget-object v1, p1, Lokhttp3/internal/http2/a;->b:Lf2/i;

    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lokhttp3/internal/http2/a;->c:Lf2/i;

    iget-object p1, p1, Lokhttp3/internal/http2/a;->c:Lf2/i;

    invoke-static {v0, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lokhttp3/internal/http2/a;->b:Lf2/i;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lf2/i;->hashCode()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lokhttp3/internal/http2/a;->c:Lf2/i;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lf2/i;->hashCode()I

    move-result v1

    :cond_1
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lokhttp3/internal/http2/a;->b:Lf2/i;

    invoke-virtual {v1}, Lf2/i;->z()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lokhttp3/internal/http2/a;->c:Lf2/i;

    invoke-virtual {v1}, Lf2/i;->z()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
