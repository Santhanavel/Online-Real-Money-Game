.class final Lcom/google/android/gms/internal/measurement/ba;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement-base@@21.0.0"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/ia;


# instance fields
.field private final a:Lcom/google/android/gms/internal/measurement/x9;

.field private final b:Lcom/google/android/gms/internal/measurement/za;

.field private final c:Z

.field private final d:Lcom/google/android/gms/internal/measurement/j8;


# direct methods
.method private constructor <init>(Lcom/google/android/gms/internal/measurement/za;Lcom/google/android/gms/internal/measurement/j8;Lcom/google/android/gms/internal/measurement/x9;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/measurement/ba;->b:Lcom/google/android/gms/internal/measurement/za;

    invoke-virtual {p2, p3}, Lcom/google/android/gms/internal/measurement/j8;->c(Lcom/google/android/gms/internal/measurement/x9;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/google/android/gms/internal/measurement/ba;->c:Z

    iput-object p2, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    iput-object p3, p0, Lcom/google/android/gms/internal/measurement/ba;->a:Lcom/google/android/gms/internal/measurement/x9;

    return-void
.end method

.method static j(Lcom/google/android/gms/internal/measurement/za;Lcom/google/android/gms/internal/measurement/j8;Lcom/google/android/gms/internal/measurement/x9;)Lcom/google/android/gms/internal/measurement/ba;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/ba;

    invoke-direct {v0, p0, p1, p2}, Lcom/google/android/gms/internal/measurement/ba;-><init>(Lcom/google/android/gms/internal/measurement/za;Lcom/google/android/gms/internal/measurement/j8;Lcom/google/android/gms/internal/measurement/x9;)V

    return-object v0
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->b:Lcom/google/android/gms/internal/measurement/za;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/za;->g(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    .line 2
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/j8;->b(Ljava/lang/Object;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final b(Ljava/lang/Object;[BIILcom/google/android/gms/internal/measurement/l7;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    move-object p2, p1

    check-cast p2, Lcom/google/android/gms/internal/measurement/v8;

    iget-object p3, p2, Lcom/google/android/gms/internal/measurement/v8;->zzc:Lcom/google/android/gms/internal/measurement/ab;

    invoke-static {}, Lcom/google/android/gms/internal/measurement/ab;->c()Lcom/google/android/gms/internal/measurement/ab;

    move-result-object p4

    if-eq p3, p4, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-static {}, Lcom/google/android/gms/internal/measurement/ab;->e()Lcom/google/android/gms/internal/measurement/ab;

    move-result-object p3

    .line 3
    iput-object p3, p2, Lcom/google/android/gms/internal/measurement/v8;->zzc:Lcom/google/android/gms/internal/measurement/ab;

    .line 4
    :goto_0
    check-cast p1, Lcom/google/android/gms/internal/measurement/s8;

    const/4 p1, 0x0

    .line 5
    throw p1
.end method

.method public final c(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/j8;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/n8;

    const/4 p1, 0x0

    throw p1
.end method

.method public final d(Ljava/lang/Object;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->b:Lcom/google/android/gms/internal/measurement/za;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/za;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    iget-boolean v1, p0, Lcom/google/android/gms/internal/measurement/ba;->c:Z

    if-nez v1, :cond_0

    return v0

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    .line 2
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/j8;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/n8;

    const/4 p1, 0x0

    throw p1
.end method

.method public final e(Ljava/lang/Object;)I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->b:Lcom/google/android/gms/internal/measurement/za;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/za;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 2
    invoke-virtual {v0, v1}, Lcom/google/android/gms/internal/measurement/za;->b(Ljava/lang/Object;)I

    move-result v0

    iget-boolean v1, p0, Lcom/google/android/gms/internal/measurement/ba;->c:Z

    if-nez v1, :cond_0

    return v0

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/j8;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/n8;

    const/4 p1, 0x0

    throw p1
.end method

.method public final f()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->a:Lcom/google/android/gms/internal/measurement/x9;

    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/x9;->b()Lcom/google/android/gms/internal/measurement/w9;

    move-result-object v0

    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/w9;->y0()Lcom/google/android/gms/internal/measurement/x9;

    move-result-object v0

    return-object v0
.end method

.method public final g(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->b:Lcom/google/android/gms/internal/measurement/za;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/measurement/ka;->f(Lcom/google/android/gms/internal/measurement/za;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/ba;->c:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    .line 2
    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/measurement/ka;->e(Lcom/google/android/gms/internal/measurement/j8;Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final h(Ljava/lang/Object;Lcom/google/android/gms/internal/measurement/qb;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p2, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/measurement/j8;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/n8;

    const/4 p1, 0x0

    throw p1
.end method

.method public final i(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/ba;->b:Lcom/google/android/gms/internal/measurement/za;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/measurement/za;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/internal/measurement/ba;->b:Lcom/google/android/gms/internal/measurement/za;

    .line 2
    invoke-virtual {v1, p2}, Lcom/google/android/gms/internal/measurement/za;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    .line 3
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-boolean p2, p0, Lcom/google/android/gms/internal/measurement/ba;->c:Z

    if-nez p2, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    iget-object p2, p0, Lcom/google/android/gms/internal/measurement/ba;->d:Lcom/google/android/gms/internal/measurement/j8;

    .line 4
    invoke-virtual {p2, p1}, Lcom/google/android/gms/internal/measurement/j8;->a(Ljava/lang/Object;)Lcom/google/android/gms/internal/measurement/n8;

    const/4 p1, 0x0

    throw p1
.end method
