.class final Lg2/a/a/k;
.super Lg2/a/a/j;


# instance fields
.field private final b:Lg2/a/a/g;

.field private final c:I

.field private final d:I

.field private final e:I

.field private f:I

.field private g:I

.field private h:Lg2/a/a/b;

.field private i:Lg2/a/a/b;

.field private j:Lg2/a/a/b;

.field private k:Lg2/a/a/b;

.field private l:Lg2/a/a/c;


# direct methods
.method constructor <init>(Lg2/a/a/g;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const/high16 v0, 0x50000

    invoke-direct {p0, v0}, Lg2/a/a/j;-><init>(I)V

    iget-object v0, p1, Lg2/a/a/g;->G:Lg2/a/a/k;

    if-nez v0, :cond_0

    iput-object p0, p1, Lg2/a/a/g;->G:Lg2/a/a/k;

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lg2/a/a/g;->H:Lg2/a/a/k;

    iput-object p0, v0, Lg2/a/a/j;->a:Lg2/a/a/j;

    :goto_0
    iput-object p0, p1, Lg2/a/a/g;->H:Lg2/a/a/k;

    iput-object p1, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    iput p2, p0, Lg2/a/a/k;->c:I

    invoke-virtual {p1, p3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lg2/a/a/k;->d:I

    invoke-virtual {p1, p4}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lg2/a/a/k;->e:I

    if-eqz p5, :cond_1

    invoke-virtual {p1, p5}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result p2

    iput p2, p0, Lg2/a/a/k;->f:I

    :cond_1
    if-eqz p6, :cond_2

    invoke-virtual {p1, p6}, Lg2/a/a/g;->s(Ljava/lang/Object;)Lg2/a/a/o;

    move-result-object p1

    iget p1, p1, Lg2/a/a/o;->a:I

    iput p1, p0, Lg2/a/a/k;->g:I

    :cond_2
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Z)Lg2/a/a/a;
    .locals 6

    new-instance v4, Lg2/a/a/d;

    invoke-direct {v4}, Lg2/a/a/d;-><init>()V

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    invoke-virtual {v0, p1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result p1

    invoke-virtual {v4, p1}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    const/4 p1, 0x0

    invoke-virtual {v4, p1}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    new-instance p1, Lg2/a/a/b;

    iget-object v1, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const/4 v2, 0x1

    const/4 v5, 0x2

    move-object v0, p1

    move-object v3, v4

    invoke-direct/range {v0 .. v5}, Lg2/a/a/b;-><init>(Lg2/a/a/g;ZLg2/a/a/d;Lg2/a/a/d;I)V

    if-eqz p2, :cond_0

    iget-object p2, p0, Lg2/a/a/k;->h:Lg2/a/a/b;

    iput-object p2, p1, Lg2/a/a/b;->g:Lg2/a/a/b;

    iput-object p1, p0, Lg2/a/a/k;->h:Lg2/a/a/b;

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lg2/a/a/k;->i:Lg2/a/a/b;

    iput-object p2, p1, Lg2/a/a/b;->g:Lg2/a/a/b;

    iput-object p1, p0, Lg2/a/a/k;->i:Lg2/a/a/b;

    :goto_0
    return-object p1
.end method

.method public b(Lg2/a/a/c;)V
    .locals 1

    iget-object v0, p0, Lg2/a/a/k;->l:Lg2/a/a/c;

    iput-object v0, p1, Lg2/a/a/c;->c:Lg2/a/a/c;

    iput-object p1, p0, Lg2/a/a/k;->l:Lg2/a/a/c;

    return-void
.end method

.method public c()V
    .locals 0

    return-void
.end method

.method public d(ILg2/a/a/u;Ljava/lang/String;Z)Lg2/a/a/a;
    .locals 6

    new-instance v4, Lg2/a/a/d;

    invoke-direct {v4}, Lg2/a/a/d;-><init>()V

    invoke-static {p1, p2, v4}, Lg2/a/a/b;->g(ILg2/a/a/u;Lg2/a/a/d;)V

    iget-object p1, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    invoke-virtual {p1, p3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result p1

    invoke-virtual {v4, p1}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    const/4 p1, 0x0

    invoke-virtual {v4, p1}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    new-instance p1, Lg2/a/a/b;

    iget-object v1, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    iget p2, v4, Lg2/a/a/d;->b:I

    add-int/lit8 v5, p2, -0x2

    const/4 v2, 0x1

    move-object v0, p1

    move-object v3, v4

    invoke-direct/range {v0 .. v5}, Lg2/a/a/b;-><init>(Lg2/a/a/g;ZLg2/a/a/d;Lg2/a/a/d;I)V

    if-eqz p4, :cond_0

    iget-object p2, p0, Lg2/a/a/k;->j:Lg2/a/a/b;

    iput-object p2, p1, Lg2/a/a/b;->g:Lg2/a/a/b;

    iput-object p1, p0, Lg2/a/a/k;->j:Lg2/a/a/b;

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lg2/a/a/k;->k:Lg2/a/a/b;

    iput-object p2, p1, Lg2/a/a/b;->g:Lg2/a/a/b;

    iput-object p1, p0, Lg2/a/a/k;->k:Lg2/a/a/b;

    :goto_0
    return-object p1
.end method

.method e()I
    .locals 7

    iget v0, p0, Lg2/a/a/k;->g:I

    const/16 v1, 0x8

    if-eqz v0, :cond_0

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v2, "ConstantValue"

    invoke-virtual {v0, v2}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    const/16 v0, 0x10

    goto :goto_0

    :cond_0
    const/16 v0, 0x8

    :goto_0
    iget v2, p0, Lg2/a/a/k;->c:I

    and-int/lit16 v3, v2, 0x1000

    if-eqz v3, :cond_2

    iget-object v3, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    iget v3, v3, Lg2/a/a/g;->b:I

    const v4, 0xffff

    and-int/2addr v3, v4

    const/16 v4, 0x31

    if-lt v3, v4, :cond_1

    const/high16 v3, 0x40000

    and-int/2addr v2, v3

    if-eqz v2, :cond_2

    :cond_1
    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v3, "Synthetic"

    invoke-virtual {v2, v3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    add-int/lit8 v0, v0, 0x6

    :cond_2
    iget v2, p0, Lg2/a/a/k;->c:I

    const/high16 v3, 0x20000

    and-int/2addr v2, v3

    if-eqz v2, :cond_3

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v3, "Deprecated"

    invoke-virtual {v2, v3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    add-int/lit8 v0, v0, 0x6

    :cond_3
    iget v2, p0, Lg2/a/a/k;->f:I

    if-eqz v2, :cond_4

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v3, "Signature"

    invoke-virtual {v2, v3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    add-int/lit8 v0, v0, 0x8

    :cond_4
    iget-object v2, p0, Lg2/a/a/k;->h:Lg2/a/a/b;

    if-eqz v2, :cond_5

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v3, "RuntimeVisibleAnnotations"

    invoke-virtual {v2, v3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    iget-object v2, p0, Lg2/a/a/k;->h:Lg2/a/a/b;

    invoke-virtual {v2}, Lg2/a/a/b;->f()I

    move-result v2

    add-int/2addr v2, v1

    add-int/2addr v0, v2

    :cond_5
    iget-object v2, p0, Lg2/a/a/k;->i:Lg2/a/a/b;

    if-eqz v2, :cond_6

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v3, "RuntimeInvisibleAnnotations"

    invoke-virtual {v2, v3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    iget-object v2, p0, Lg2/a/a/k;->i:Lg2/a/a/b;

    invoke-virtual {v2}, Lg2/a/a/b;->f()I

    move-result v2

    add-int/2addr v2, v1

    add-int/2addr v0, v2

    :cond_6
    iget-object v2, p0, Lg2/a/a/k;->j:Lg2/a/a/b;

    if-eqz v2, :cond_7

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v3, "RuntimeVisibleTypeAnnotations"

    invoke-virtual {v2, v3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    iget-object v2, p0, Lg2/a/a/k;->j:Lg2/a/a/b;

    invoke-virtual {v2}, Lg2/a/a/b;->f()I

    move-result v2

    add-int/2addr v2, v1

    add-int/2addr v0, v2

    :cond_7
    iget-object v2, p0, Lg2/a/a/k;->k:Lg2/a/a/b;

    if-eqz v2, :cond_8

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v3, "RuntimeInvisibleTypeAnnotations"

    invoke-virtual {v2, v3}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    iget-object v2, p0, Lg2/a/a/k;->k:Lg2/a/a/b;

    invoke-virtual {v2}, Lg2/a/a/b;->f()I

    move-result v2

    add-int/2addr v2, v1

    add-int/2addr v0, v2

    :cond_8
    iget-object v1, p0, Lg2/a/a/k;->l:Lg2/a/a/c;

    if-eqz v1, :cond_9

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x1

    invoke-virtual/range {v1 .. v6}, Lg2/a/a/c;->b(Lg2/a/a/g;[BIII)I

    move-result v1

    add-int/2addr v0, v1

    :cond_9
    return v0
.end method

.method f(Lg2/a/a/d;)V
    .locals 8

    iget v0, p0, Lg2/a/a/k;->c:I

    const/high16 v1, 0x40000

    and-int v2, v0, v1

    div-int/lit8 v2, v2, 0x40

    const/high16 v3, 0x60000

    or-int/2addr v2, v3

    not-int v2, v2

    and-int/2addr v0, v2

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget v0, p0, Lg2/a/a/k;->d:I

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget v0, p0, Lg2/a/a/k;->e:I

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget v0, p0, Lg2/a/a/k;->g:I

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget v3, p0, Lg2/a/a/k;->c:I

    and-int/lit16 v4, v3, 0x1000

    const/16 v5, 0x31

    const v6, 0xffff

    if-eqz v4, :cond_2

    iget-object v4, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    iget v4, v4, Lg2/a/a/g;->b:I

    and-int/2addr v4, v6

    if-lt v4, v5, :cond_1

    and-int/2addr v3, v1

    if-eqz v3, :cond_2

    :cond_1
    add-int/lit8 v0, v0, 0x1

    :cond_2
    iget v3, p0, Lg2/a/a/k;->c:I

    const/high16 v4, 0x20000

    and-int/2addr v3, v4

    if-eqz v3, :cond_3

    add-int/lit8 v0, v0, 0x1

    :cond_3
    iget v3, p0, Lg2/a/a/k;->f:I

    if-eqz v3, :cond_4

    add-int/lit8 v0, v0, 0x1

    :cond_4
    iget-object v3, p0, Lg2/a/a/k;->h:Lg2/a/a/b;

    if-eqz v3, :cond_5

    add-int/lit8 v0, v0, 0x1

    :cond_5
    iget-object v3, p0, Lg2/a/a/k;->i:Lg2/a/a/b;

    if-eqz v3, :cond_6

    add-int/lit8 v0, v0, 0x1

    :cond_6
    iget-object v3, p0, Lg2/a/a/k;->j:Lg2/a/a/b;

    if-eqz v3, :cond_7

    add-int/lit8 v0, v0, 0x1

    :cond_7
    iget-object v3, p0, Lg2/a/a/k;->k:Lg2/a/a/b;

    if-eqz v3, :cond_8

    add-int/lit8 v0, v0, 0x1

    :cond_8
    iget-object v3, p0, Lg2/a/a/k;->l:Lg2/a/a/c;

    if-eqz v3, :cond_9

    invoke-virtual {v3}, Lg2/a/a/c;->a()I

    move-result v3

    add-int/2addr v0, v3

    :cond_9
    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget v0, p0, Lg2/a/a/k;->g:I

    const/4 v3, 0x2

    if-eqz v0, :cond_a

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v7, "ConstantValue"

    invoke-virtual {v0, v7}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    invoke-virtual {p1, v3}, Lg2/a/a/d;->g(I)Lg2/a/a/d;

    iget v0, p0, Lg2/a/a/k;->g:I

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    :cond_a
    iget v0, p0, Lg2/a/a/k;->c:I

    and-int/lit16 v7, v0, 0x1000

    if-eqz v7, :cond_c

    iget-object v7, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    iget v7, v7, Lg2/a/a/g;->b:I

    and-int/2addr v6, v7

    if-lt v6, v5, :cond_b

    and-int/2addr v0, v1

    if-eqz v0, :cond_c

    :cond_b
    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v1, "Synthetic"

    invoke-virtual {v0, v1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    invoke-virtual {p1, v2}, Lg2/a/a/d;->g(I)Lg2/a/a/d;

    :cond_c
    iget v0, p0, Lg2/a/a/k;->c:I

    and-int/2addr v0, v4

    if-eqz v0, :cond_d

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v1, "Deprecated"

    invoke-virtual {v0, v1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    invoke-virtual {p1, v2}, Lg2/a/a/d;->g(I)Lg2/a/a/d;

    :cond_d
    iget v0, p0, Lg2/a/a/k;->f:I

    if-eqz v0, :cond_e

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v1, "Signature"

    invoke-virtual {v0, v1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    invoke-virtual {p1, v3}, Lg2/a/a/d;->g(I)Lg2/a/a/d;

    iget v0, p0, Lg2/a/a/k;->f:I

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    :cond_e
    iget-object v0, p0, Lg2/a/a/k;->h:Lg2/a/a/b;

    if-eqz v0, :cond_f

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v1, "RuntimeVisibleAnnotations"

    invoke-virtual {v0, v1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget-object v0, p0, Lg2/a/a/k;->h:Lg2/a/a/b;

    invoke-virtual {v0, p1}, Lg2/a/a/b;->h(Lg2/a/a/d;)V

    :cond_f
    iget-object v0, p0, Lg2/a/a/k;->i:Lg2/a/a/b;

    if-eqz v0, :cond_10

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v1, "RuntimeInvisibleAnnotations"

    invoke-virtual {v0, v1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget-object v0, p0, Lg2/a/a/k;->i:Lg2/a/a/b;

    invoke-virtual {v0, p1}, Lg2/a/a/b;->h(Lg2/a/a/d;)V

    :cond_10
    iget-object v0, p0, Lg2/a/a/k;->j:Lg2/a/a/b;

    if-eqz v0, :cond_11

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v1, "RuntimeVisibleTypeAnnotations"

    invoke-virtual {v0, v1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget-object v0, p0, Lg2/a/a/k;->j:Lg2/a/a/b;

    invoke-virtual {v0, p1}, Lg2/a/a/b;->h(Lg2/a/a/d;)V

    :cond_11
    iget-object v0, p0, Lg2/a/a/k;->k:Lg2/a/a/b;

    if-eqz v0, :cond_12

    iget-object v0, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const-string v1, "RuntimeInvisibleTypeAnnotations"

    invoke-virtual {v0, v1}, Lg2/a/a/g;->N(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p1, v0}, Lg2/a/a/d;->i(I)Lg2/a/a/d;

    iget-object v0, p0, Lg2/a/a/k;->k:Lg2/a/a/b;

    invoke-virtual {v0, p1}, Lg2/a/a/b;->h(Lg2/a/a/d;)V

    :cond_12
    iget-object v1, p0, Lg2/a/a/k;->l:Lg2/a/a/c;

    if-eqz v1, :cond_13

    iget-object v2, p0, Lg2/a/a/k;->b:Lg2/a/a/g;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, -0x1

    const/4 v6, -0x1

    move-object v7, p1

    invoke-virtual/range {v1 .. v7}, Lg2/a/a/c;->c(Lg2/a/a/g;[BIIILg2/a/a/d;)V

    :cond_13
    return-void
.end method
