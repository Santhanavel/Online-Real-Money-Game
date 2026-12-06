.class public final Lcom/google/android/gms/internal/measurement/g5;
.super Lcom/google/android/gms/internal/measurement/r8;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/y9;


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/h5;->B()Lcom/google/android/gms/internal/measurement/h5;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/measurement/r8;-><init>(Lcom/google/android/gms/internal/measurement/v8;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/gms/internal/measurement/e4;)V
    .locals 0

    .line 2
    invoke-static {}, Lcom/google/android/gms/internal/measurement/h5;->B()Lcom/google/android/gms/internal/measurement/h5;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/measurement/r8;-><init>(Lcom/google/android/gms/internal/measurement/v8;)V

    return-void
.end method


# virtual methods
.method public final q()Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h5;->L(Lcom/google/android/gms/internal/measurement/h5;)V

    return-object p0
.end method

.method public final r()Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h5;->J(Lcom/google/android/gms/internal/measurement/h5;)V

    return-object p0
.end method

.method public final s()Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/h5;->H(Lcom/google/android/gms/internal/measurement/h5;)V

    return-object p0
.end method

.method public final t(D)Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/measurement/h5;->K(Lcom/google/android/gms/internal/measurement/h5;D)V

    return-object p0
.end method

.method public final u(J)Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/measurement/h5;->I(Lcom/google/android/gms/internal/measurement/h5;J)V

    return-object p0
.end method

.method public final v(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0, p1}, Lcom/google/android/gms/internal/measurement/h5;->F(Lcom/google/android/gms/internal/measurement/h5;Ljava/lang/String;)V

    return-object p0
.end method

.method public final x(J)Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/measurement/h5;->E(Lcom/google/android/gms/internal/measurement/h5;J)V

    return-object p0
.end method

.method public final y(Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/g5;
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/google/android/gms/internal/measurement/r8;->p()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/google/android/gms/internal/measurement/r8;->c:Z

    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/r8;->b:Lcom/google/android/gms/internal/measurement/v8;

    .line 2
    check-cast v0, Lcom/google/android/gms/internal/measurement/h5;

    invoke-static {v0, p1}, Lcom/google/android/gms/internal/measurement/h5;->G(Lcom/google/android/gms/internal/measurement/h5;Ljava/lang/String;)V

    return-object p0
.end method
