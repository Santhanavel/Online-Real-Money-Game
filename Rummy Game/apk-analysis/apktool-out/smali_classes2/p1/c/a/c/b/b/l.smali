.class public final synthetic Lp1/c/a/c/b/b/l;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-auth-api-phone@@17.5.1"

# interfaces
.implements Lcom/google/android/gms/common/api/internal/p;


# instance fields
.field public final synthetic a:Lp1/c/a/c/b/b/c;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lp1/c/a/c/b/b/c;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/c/a/c/b/b/l;->a:Lp1/c/a/c/b/b/c;

    iput-object p2, p0, Lp1/c/a/c/b/b/l;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Lp1/c/a/c/b/b/l;->a:Lp1/c/a/c/b/b/c;

    iget-object v1, p0, Lp1/c/a/c/b/b/l;->b:Ljava/lang/String;

    check-cast p1, Lp1/c/a/c/b/b/j;

    check-cast p2, Lcom/google/android/gms/tasks/f;

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lp1/c/a/c/b/b/g;

    new-instance v2, Lp1/c/a/c/b/b/b;

    invoke-direct {v2, v0, p2}, Lp1/c/a/c/b/b/b;-><init>(Lp1/c/a/c/b/b/c;Lcom/google/android/gms/tasks/f;)V

    .line 2
    invoke-virtual {p1, v1, v2}, Lp1/c/a/c/b/b/g;->x(Ljava/lang/String;Lp1/c/a/c/b/b/i;)V

    return-void
.end method
