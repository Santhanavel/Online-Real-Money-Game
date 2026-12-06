.class final Lcom/google/android/gms/measurement/internal/na;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field final synthetic a:Lcom/google/android/gms/measurement/internal/hb;

.field final synthetic b:Lcom/google/android/gms/measurement/internal/ua;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/ua;Lcom/google/android/gms/measurement/internal/hb;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/na;->b:Lcom/google/android/gms/measurement/internal/ua;

    iput-object p2, p0, Lcom/google/android/gms/measurement/internal/na;->a:Lcom/google/android/gms/measurement/internal/hb;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic call()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/na;->b:Lcom/google/android/gms/measurement/internal/ua;

    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/na;->a:Lcom/google/android/gms/measurement/internal/hb;

    iget-object v1, v1, Lcom/google/android/gms/measurement/internal/hb;->a:Ljava/lang/String;

    invoke-static {v1}, Lcom/google/android/gms/common/internal/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/google/android/gms/measurement/internal/ua;->T(Ljava/lang/String;)Lcom/google/android/gms/measurement/internal/i;

    move-result-object v0

    .line 2
    sget-object v1, Lcom/google/android/gms/measurement/internal/zzah;->zzb:Lcom/google/android/gms/measurement/internal/zzah;

    .line 3
    invoke-virtual {v0, v1}, Lcom/google/android/gms/measurement/internal/i;->i(Lcom/google/android/gms/measurement/internal/zzah;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/na;->a:Lcom/google/android/gms/measurement/internal/hb;

    iget-object v0, v0, Lcom/google/android/gms/measurement/internal/hb;->v:Ljava/lang/String;

    .line 4
    invoke-static {v0}, Lcom/google/android/gms/measurement/internal/i;->b(Ljava/lang/String;)Lcom/google/android/gms/measurement/internal/i;

    move-result-object v0

    sget-object v1, Lcom/google/android/gms/measurement/internal/zzah;->zzb:Lcom/google/android/gms/measurement/internal/zzah;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/android/gms/measurement/internal/i;->i(Lcom/google/android/gms/measurement/internal/zzah;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/na;->b:Lcom/google/android/gms/measurement/internal/ua;

    iget-object v1, p0, Lcom/google/android/gms/measurement/internal/na;->a:Lcom/google/android/gms/measurement/internal/hb;

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/android/gms/measurement/internal/ua;->R(Lcom/google/android/gms/measurement/internal/hb;)Lcom/google/android/gms/measurement/internal/g6;

    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/g6;->f0()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/na;->b:Lcom/google/android/gms/measurement/internal/ua;

    .line 10
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/ua;->b()Lcom/google/android/gms/measurement/internal/f4;

    move-result-object v0

    .line 11
    invoke-virtual {v0}, Lcom/google/android/gms/measurement/internal/f4;->v()Lcom/google/android/gms/measurement/internal/c4;

    move-result-object v0

    const-string v1, "Analytics storage consent denied. Returning null app instance id"

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/android/gms/measurement/internal/c4;->a(Ljava/lang/String;)V

    const/4 v0, 0x0

    :goto_1
    return-object v0
.end method
