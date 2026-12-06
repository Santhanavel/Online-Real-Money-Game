.class public final synthetic Lcom/google/android/gms/common/internal/z/b;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"

# interfaces
.implements Lcom/google/android/gms/common/api/internal/p;


# instance fields
.field public final synthetic a:Lcom/google/android/gms/common/internal/v;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/gms/common/internal/v;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/common/internal/z/b;->a:Lcom/google/android/gms/common/internal/v;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    iget-object v0, p0, Lcom/google/android/gms/common/internal/z/b;->a:Lcom/google/android/gms/common/internal/v;

    check-cast p1, Lcom/google/android/gms/common/internal/z/e;

    check-cast p2, Lcom/google/android/gms/tasks/f;

    sget v1, Lcom/google/android/gms/common/internal/z/d;->n:I

    .line 1
    invoke-virtual {p1}, Lcom/google/android/gms/common/internal/c;->H()Landroid/os/IInterface;

    move-result-object p1

    check-cast p1, Lcom/google/android/gms/common/internal/z/a;

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/internal/z/a;->x(Lcom/google/android/gms/common/internal/v;)V

    const/4 p1, 0x0

    .line 2
    invoke-virtual {p2, p1}, Lcom/google/android/gms/tasks/f;->c(Ljava/lang/Object;)V

    return-void
.end method
