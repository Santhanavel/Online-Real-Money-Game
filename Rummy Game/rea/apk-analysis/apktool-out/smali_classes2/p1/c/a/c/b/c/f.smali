.class public final Lp1/c/a/c/b/c/f;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-auth@@20.2.0"

# interfaces
.implements Lcom/google/android/gms/auth/api/credentials/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/gms/common/api/d;Lcom/google/android/gms/auth/api/credentials/HintRequest;)Landroid/app/PendingIntent;
    .locals 2

    const-string v0, "client must not be null"

    .line 1
    invoke-static {p1, v0}, Lcom/google/android/gms/common/internal/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "request must not be null"

    .line 2
    invoke-static {p2, v0}, Lcom/google/android/gms/common/internal/r;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    sget-object v0, Lcom/google/android/gms/auth/api/a;->d:Lcom/google/android/gms/common/api/a$g;

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/d;->j(Lcom/google/android/gms/common/api/a$c;)Lcom/google/android/gms/common/api/a$f;

    move-result-object v0

    check-cast v0, Lp1/c/a/c/b/c/h;

    .line 4
    invoke-virtual {v0}, Lp1/c/a/c/b/c/h;->q0()Lcom/google/android/gms/auth/api/a$a;

    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lcom/google/android/gms/common/api/d;->k()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {v0}, Lcom/google/android/gms/auth/api/a$a;->f()Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-static {p1, v0, p2, v1}, Lp1/c/a/c/b/c/g;->a(Landroid/content/Context;Lcom/google/android/gms/auth/api/a$a;Lcom/google/android/gms/auth/api/credentials/HintRequest;Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object p1

    return-object p1
.end method
