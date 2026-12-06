.class final Lcom/google/android/gms/measurement/internal/e5;
.super Lu/b/e;
.source "com.google.android.gms:play-services-measurement@@21.0.0"


# instance fields
.field final synthetic i:Lcom/google/android/gms/measurement/internal/i5;


# direct methods
.method constructor <init>(Lcom/google/android/gms/measurement/internal/i5;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/measurement/internal/e5;->i:Lcom/google/android/gms/measurement/internal/i5;

    const/16 p1, 0x14

    invoke-direct {p0, p1}, Lu/b/e;-><init>(I)V

    return-void
.end method


# virtual methods
.method protected final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    invoke-static {p1}, Lcom/google/android/gms/common/internal/r;->g(Ljava/lang/String;)Ljava/lang/String;

    iget-object v0, p0, Lcom/google/android/gms/measurement/internal/e5;->i:Lcom/google/android/gms/measurement/internal/i5;

    .line 3
    invoke-static {v0, p1}, Lcom/google/android/gms/measurement/internal/i5;->s(Lcom/google/android/gms/measurement/internal/i5;Ljava/lang/String;)Lcom/google/android/gms/internal/measurement/b1;

    move-result-object p1

    return-object p1
.end method
