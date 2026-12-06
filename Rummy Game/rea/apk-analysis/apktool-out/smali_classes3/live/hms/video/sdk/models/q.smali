.class public final Llive/hms/video/sdk/models/q;
.super Ljava/lang/Object;
.source "HMSRoom.kt"


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private final c:Llive/hms/video/e/p;

.field private d:Ljava/lang/Long;

.field private e:Llive/hms/video/sdk/models/r;

.field private f:Llive/hms/video/sdk/models/s;

.field private g:Llive/hms/video/sdk/models/a;

.field private h:Llive/hms/video/sdk/models/e;

.field private i:Llive/hms/video/sdk/models/v;

.field private j:I

.field private k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/e/p;Ljava/lang/Long;)V
    .locals 1

    const-string v0, "roomId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "store"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/models/q;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Llive/hms/video/sdk/models/q;->c:Llive/hms/video/e/p;

    .line 5
    iput-object p4, p0, Llive/hms/video/sdk/models/q;->d:Ljava/lang/Long;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/e/p;Ljava/lang/Long;ILkotlin/u/d/g;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Llive/hms/video/sdk/models/q;-><init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/e/p;Ljava/lang/Long;)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/sdk/models/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->g:Llive/hms/video/sdk/models/a;

    return-object v0
.end method

.method public final b()Llive/hms/video/sdk/models/v;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->i:Llive/hms/video/sdk/models/v;

    return-object v0
.end method

.method public final c()Llive/hms/video/sdk/models/e;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->h:Llive/hms/video/sdk/models/e;

    return-object v0
.end method

.method public final d()Llive/hms/video/sdk/models/h;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->c:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->b:Ljava/lang/String;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/sdk/models/q;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/sdk/models/q;

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->a:Ljava/lang/String;

    iget-object v3, p1, Llive/hms/video/sdk/models/q;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/sdk/models/q;->b:Ljava/lang/String;

    iget-object v3, p1, Llive/hms/video/sdk/models/q;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Llive/hms/video/sdk/models/q;->c:Llive/hms/video/e/p;

    iget-object v3, p1, Llive/hms/video/sdk/models/q;->c:Llive/hms/video/e/p;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Llive/hms/video/sdk/models/q;->d:Ljava/lang/Long;

    iget-object p1, p1, Llive/hms/video/sdk/models/q;->d:Ljava/lang/Long;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final f()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/sdk/models/q;->j:I

    return v0
.end method

.method public final g()[Llive/hms/video/sdk/models/l;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->c:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->s()[Llive/hms/video/sdk/models/l;

    move-result-object v0

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->a:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Llive/hms/video/sdk/models/q;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->c:Llive/hms/video/e/p;

    invoke-virtual {v1}, Llive/hms/video/e/p;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->d:Ljava/lang/Long;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final i()Llive/hms/video/sdk/models/r;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->e:Llive/hms/video/sdk/models/r;

    return-object v0
.end method

.method public final j()Llive/hms/video/sdk/models/s;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->f:Llive/hms/video/sdk/models/s;

    return-object v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->k:Ljava/lang/String;

    return-object v0
.end method

.method public final l()Ljava/lang/Long;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/q;->d:Ljava/lang/Long;

    return-object v0
.end method

.method public final m(Llive/hms/video/sdk/models/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->g:Llive/hms/video/sdk/models/a;

    return-void
.end method

.method public final n(Llive/hms/video/sdk/models/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->i:Llive/hms/video/sdk/models/v;

    return-void
.end method

.method public final o(Llive/hms/video/sdk/models/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->h:Llive/hms/video/sdk/models/e;

    return-void
.end method

.method public final p(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->b:Ljava/lang/String;

    return-void
.end method

.method public final q(I)V
    .locals 0

    .line 1
    iput p1, p0, Llive/hms/video/sdk/models/q;->j:I

    return-void
.end method

.method public final r(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->a:Ljava/lang/String;

    return-void
.end method

.method public final s(Llive/hms/video/sdk/models/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->e:Llive/hms/video/sdk/models/r;

    return-void
.end method

.method public final t(Llive/hms/video/sdk/models/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->f:Llive/hms/video/sdk/models/s;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSRoom(roomId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", name="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", store="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->c:Llive/hms/video/e/p;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", startedAt="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/q;->d:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->k:Ljava/lang/String;

    return-void
.end method

.method public final v(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/models/q;->d:Ljava/lang/Long;

    return-void
.end method
