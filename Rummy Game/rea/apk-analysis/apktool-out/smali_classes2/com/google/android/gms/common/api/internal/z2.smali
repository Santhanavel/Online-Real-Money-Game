.class final Lcom/google/android/gms/common/api/internal/z2;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-base@@18.0.1"

# interfaces
.implements Lcom/google/android/gms/common/api/d$c;


# instance fields
.field public final a:I

.field public final b:Lcom/google/android/gms/common/api/d;

.field public final c:Lcom/google/android/gms/common/api/d$c;

.field final synthetic d:Lcom/google/android/gms/common/api/internal/a3;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/common/api/internal/a3;ILcom/google/android/gms/common/api/d;Lcom/google/android/gms/common/api/d$c;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/common/api/internal/z2;->d:Lcom/google/android/gms/common/api/internal/a3;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Lcom/google/android/gms/common/api/internal/z2;->a:I

    iput-object p3, p0, Lcom/google/android/gms/common/api/internal/z2;->b:Lcom/google/android/gms/common/api/d;

    iput-object p4, p0, Lcom/google/android/gms/common/api/internal/z2;->c:Lcom/google/android/gms/common/api/d$c;

    return-void
.end method


# virtual methods
.method public final k(Lcom/google/android/gms/common/b;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "beginFailureResolution for "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "AutoManageHelper"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lcom/google/android/gms/common/api/internal/z2;->d:Lcom/google/android/gms/common/api/internal/a3;

    iget v1, p0, Lcom/google/android/gms/common/api/internal/z2;->a:I

    .line 2
    invoke-virtual {v0, p1, v1}, Lcom/google/android/gms/common/api/internal/f3;->s(Lcom/google/android/gms/common/b;I)V

    return-void
.end method
