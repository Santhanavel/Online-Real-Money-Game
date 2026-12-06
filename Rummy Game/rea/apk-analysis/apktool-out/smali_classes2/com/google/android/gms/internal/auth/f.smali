.class final Lcom/google/android/gms/internal/auth/f;
.super Lcom/google/android/gms/internal/auth/g;
.source "com.google.android.gms:play-services-auth-base@@17.1.4"


# instance fields
.field private a:I

.field private final b:I

.field final synthetic c:Lcom/google/android/gms/internal/auth/l;


# direct methods
.method constructor <init>(Lcom/google/android/gms/internal/auth/l;)V
    .locals 0

    iput-object p1, p0, Lcom/google/android/gms/internal/auth/f;->c:Lcom/google/android/gms/internal/auth/l;

    invoke-direct {p0}, Lcom/google/android/gms/internal/auth/g;-><init>()V

    const/4 p1, 0x0

    iput p1, p0, Lcom/google/android/gms/internal/auth/f;->a:I

    iget-object p1, p0, Lcom/google/android/gms/internal/auth/f;->c:Lcom/google/android/gms/internal/auth/l;

    invoke-virtual {p1}, Lcom/google/android/gms/internal/auth/l;->d()I

    move-result p1

    iput p1, p0, Lcom/google/android/gms/internal/auth/f;->b:I

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 2

    iget v0, p0, Lcom/google/android/gms/internal/auth/f;->a:I

    iget v1, p0, Lcom/google/android/gms/internal/auth/f;->b:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final zza()B
    .locals 2

    iget v0, p0, Lcom/google/android/gms/internal/auth/f;->a:I

    iget v1, p0, Lcom/google/android/gms/internal/auth/f;->b:I

    if-ge v0, v1, :cond_0

    add-int/lit8 v1, v0, 0x1

    .line 1
    iput v1, p0, Lcom/google/android/gms/internal/auth/f;->a:I

    iget-object v1, p0, Lcom/google/android/gms/internal/auth/f;->c:Lcom/google/android/gms/internal/auth/l;

    .line 2
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/auth/l;->b(I)B

    move-result v0

    return v0

    .line 3
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 4
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method
