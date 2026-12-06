.class final Lcom/google/android/gms/measurement/internal/i6;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:J

.field final synthetic e:Lcom/google/android/gms/measurement/internal/j6;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/j6;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/i6;->e:Lcom/google/android/gms/measurement/internal/j6;

    iput-object p2, p0, Lcom/google/android/gms/measurement/internal/i6;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/google/android/gms/measurement/internal/i6;->b:Ljava/lang/String;

    iput-object p4, p0, Lcom/google/android/gms/measurement/internal/i6;->c:Ljava/lang/String;

    iput-wide p5, p0, Lcom/google/android/gms/measurement/internal/i6;->d:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/ee;->b()Z

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/i6;->e:Lcom/google/android/gms/measurement/internal/j6;

    invoke-static {v0}, Lcom/google/android/gms/measurement/internal/j6;->x(Lcom/google/android/gms/measurement/internal/j6;)Lcom/google/android/gms/measurement/internal/ua;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/ua;->S()Lcom/google/android/gms/measurement/internal/h;

    move-result-object v0

    sget-object v1, Lcom/google/android/gms/measurement/internal/r3;->r0:Lcom/google/android/gms/measurement/internal/q3;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Lcom/google/android/gms/measurement/internal/h;->B(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/q3;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/i6;->a:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/i6;->e:Lcom/google/android/gms/measurement/internal/j6;

    invoke-static {v0}, Lcom/google/android/gms/measurement/internal/j6;->x(Lcom/google/android/gms/measurement/internal/j6;)Lcom/google/android/gms/measurement/internal/ua;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/i6;->b:Ljava/lang/String;

    .line 3
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/measurement/internal/ua;->v(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/d8;)V

    return-void

    :cond_0
    new-instance v1, Lcom/google/android/gms/measurement/internal/d8;

    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/i6;->c:Ljava/lang/String;

    iget-wide v3, p0, Lcom/google/android/gms/measurement/internal/i6;->d:J

    invoke-direct {v1, v2, v0, v3, v4}, Lcom/google/android/gms/measurement/internal/d8;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/i6;->e:Lcom/google/android/gms/measurement/internal/j6;

    invoke-static {v0}, Lcom/google/android/gms/measurement/internal/j6;->x(Lcom/google/android/gms/measurement/internal/j6;)Lcom/google/android/gms/measurement/internal/ua;

    move-result-object v0

    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/i6;->b:Ljava/lang/String;

    .line 4
    invoke-virtual {v0, v2, v1}, Lcom/google/android/gms/measurement/internal/ua;->v(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/d8;)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/i6;->a:Ljava/lang/String;

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/i6;->e:Lcom/google/android/gms/measurement/internal/j6;

    invoke-static {v0}, Lcom/google/android/gms/measurement/internal/j6;->x(Lcom/google/android/gms/measurement/internal/j6;)Lcom/google/android/gms/measurement/internal/ua;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/ua;->a0()Lcom/google/android/gms/measurement/internal/q5;

    move-result-object v0

    .line 6
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/q5;->K()Lcom/google/android/gms/measurement/internal/m8;

    move-result-object v0

    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/i6;->b:Ljava/lang/String;

    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/google/android/gms/measurement/internal/m8;->G(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/d8;)V

    return-void

    :cond_2
    new-instance v1, Lcom/google/android/gms/measurement/internal/d8;

    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/i6;->c:Ljava/lang/String;

    iget-wide v3, p0, Lcom/google/android/gms/measurement/internal/i6;->d:J

    invoke-direct {v1, v2, v0, v3, v4}, Lcom/google/android/gms/measurement/internal/d8;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/i6;->e:Lcom/google/android/gms/measurement/internal/j6;

    invoke-static {v0}, Lcom/google/android/gms/measurement/internal/j6;->x(Lcom/google/android/gms/measurement/internal/j6;)Lcom/google/android/gms/measurement/internal/ua;

    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/ua;->a0()Lcom/google/android/gms/measurement/internal/q5;

    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/q5;->K()Lcom/google/android/gms/measurement/internal/m8;

    move-result-object v0

    iget-object v2, p0, Lcom/google/android/gms/measurement/internal/i6;->b:Ljava/lang/String;

    .line 10
    invoke-virtual {v0, v2, v1}, Lcom/google/android/gms/measurement/internal/m8;->G(Ljava/lang/String;Lcom/google/android/gms/measurement/internal/d8;)V

    return-void
.end method
