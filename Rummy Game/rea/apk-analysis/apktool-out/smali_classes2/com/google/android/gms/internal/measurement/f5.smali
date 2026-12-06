.class public final Lcom/google/android/gms/internal/measurement/f5;
.super Lcom/google/android/gms/internal/measurement/v8;
.source "com.google.android.gms:play-services-measurement@@21.0.0"

# interfaces
.implements Lcom/google/android/gms/internal/measurement/y9;


# static fields
.field private static final zza:Lcom/google/android/gms/internal/measurement/f5;


# instance fields
.field private zze:I

.field private zzf:I

.field private zzg:Lcom/google/android/gms/internal/measurement/z8;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/f5;

    invoke-direct {v0}, Lcom/google/android/gms/internal/measurement/f5;-><init>()V

    sput-object v0, Lcom/google/android/gms/internal/measurement/f5;->zza:Lcom/google/android/gms/internal/measurement/f5;

    const-class v1, Lcom/google/android/gms/internal/measurement/f5;

    .line 2
    invoke-static {v1, v0}, Lcom/google/android/gms/internal/measurement/v8;->u(Ljava/lang/Class;Lcom/google/android/gms/internal/measurement/v8;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/android/gms/internal/measurement/v8;-><init>()V

    .line 2
    invoke-static {}, Lcom/google/android/gms/internal/measurement/v8;->o()Lcom/google/android/gms/internal/measurement/z8;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzg:Lcom/google/android/gms/internal/measurement/z8;

    return-void
.end method

.method public static A()Lcom/google/android/gms/internal/measurement/e5;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/measurement/f5;->zza:Lcom/google/android/gms/internal/measurement/f5;

    invoke-virtual {v0}, Lcom/google/android/gms/internal/measurement/v8;->k()Lcom/google/android/gms/internal/measurement/r8;

    move-result-object v0

    check-cast v0, Lcom/google/android/gms/internal/measurement/e5;

    return-object v0
.end method

.method static synthetic B()Lcom/google/android/gms/internal/measurement/f5;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/measurement/f5;->zza:Lcom/google/android/gms/internal/measurement/f5;

    return-object v0
.end method

.method static synthetic D(Lcom/google/android/gms/internal/measurement/f5;I)V
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zze:I

    or-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zze:I

    iput p1, p0, Lcom/google/android/gms/internal/measurement/f5;->zzf:I

    return-void
.end method

.method static synthetic E(Lcom/google/android/gms/internal/measurement/f5;Ljava/lang/Iterable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzg:Lcom/google/android/gms/internal/measurement/z8;

    invoke-interface {v0}, Lcom/google/android/gms/internal/measurement/a9;->E()Z

    move-result v1

    if-nez v1, :cond_0

    .line 2
    invoke-static {v0}, Lcom/google/android/gms/internal/measurement/v8;->p(Lcom/google/android/gms/internal/measurement/z8;)Lcom/google/android/gms/internal/measurement/z8;

    move-result-object v0

    iput-object v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzg:Lcom/google/android/gms/internal/measurement/z8;

    :cond_0
    iget-object p0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzg:Lcom/google/android/gms/internal/measurement/z8;

    .line 3
    invoke-static {p1, p0}, Lcom/google/android/gms/internal/measurement/i7;->h(Ljava/lang/Iterable;Ljava/util/List;)V

    return-void
.end method


# virtual methods
.method public final C()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzg:Lcom/google/android/gms/internal/measurement/z8;

    return-object v0
.end method

.method public final F()Z
    .locals 2

    iget v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zze:I

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method protected final v(ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    add-int/lit8 p1, p1, -0x1

    const/4 p2, 0x1

    if-eqz p1, :cond_4

    const/4 p3, 0x3

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    if-eq p1, p3, :cond_2

    const/4 p2, 0x4

    const/4 p3, 0x0

    if-eq p1, p2, :cond_1

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    return-object p3

    .line 1
    :cond_0
    sget-object p1, Lcom/google/android/gms/internal/measurement/f5;->zza:Lcom/google/android/gms/internal/measurement/f5;

    return-object p1

    .line 2
    :cond_1
    new-instance p1, Lcom/google/android/gms/internal/measurement/e5;

    .line 3
    invoke-direct {p1, p3}, Lcom/google/android/gms/internal/measurement/e5;-><init>(Lcom/google/android/gms/internal/measurement/e4;)V

    return-object p1

    .line 4
    :cond_2
    new-instance p1, Lcom/google/android/gms/internal/measurement/f5;

    .line 5
    invoke-direct {p1}, Lcom/google/android/gms/internal/measurement/f5;-><init>()V

    return-object p1

    :cond_3
    new-array p1, p3, [Ljava/lang/Object;

    const/4 p3, 0x0

    const-string v1, "zze"

    aput-object v1, p1, p3

    const-string p3, "zzf"

    aput-object p3, p1, p2

    const-string p2, "zzg"

    aput-object p2, p1, v0

    .line 6
    sget-object p2, Lcom/google/android/gms/internal/measurement/f5;->zza:Lcom/google/android/gms/internal/measurement/f5;

    const-string p3, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u1004\u0000\u0002\u0014"

    invoke-static {p2, p3, p1}, Lcom/google/android/gms/internal/measurement/v8;->t(Lcom/google/android/gms/internal/measurement/x9;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 7
    :cond_4
    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    return-object p1
.end method

.method public final x()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzg:Lcom/google/android/gms/internal/measurement/z8;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method

.method public final y()I
    .locals 1

    iget v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzf:I

    return v0
.end method

.method public final z(I)J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/measurement/f5;->zzg:Lcom/google/android/gms/internal/measurement/z8;

    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/measurement/z8;->l(I)J

    move-result-wide v0

    return-wide v0
.end method
