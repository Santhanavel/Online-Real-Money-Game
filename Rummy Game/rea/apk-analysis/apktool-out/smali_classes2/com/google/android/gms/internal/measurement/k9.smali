.class abstract Lcom/google/android/gms/internal/measurement/k9;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement-base@@21.0.0"


# static fields
.field private static final a:Lcom/google/android/gms/internal/measurement/k9;

.field private static final b:Lcom/google/android/gms/internal/measurement/k9;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/android/gms/internal/measurement/g9;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/g9;-><init>(Lcom/google/android/gms/internal/measurement/f9;)V

    sput-object v0, Lcom/google/android/gms/internal/measurement/k9;->a:Lcom/google/android/gms/internal/measurement/k9;

    new-instance v0, Lcom/google/android/gms/internal/measurement/i9;

    invoke-direct {v0, v1}, Lcom/google/android/gms/internal/measurement/i9;-><init>(Lcom/google/android/gms/internal/measurement/h9;)V

    sput-object v0, Lcom/google/android/gms/internal/measurement/k9;->b:Lcom/google/android/gms/internal/measurement/k9;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/gms/internal/measurement/j9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static c()Lcom/google/android/gms/internal/measurement/k9;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/measurement/k9;->a:Lcom/google/android/gms/internal/measurement/k9;

    return-object v0
.end method

.method static d()Lcom/google/android/gms/internal/measurement/k9;
    .locals 1

    sget-object v0, Lcom/google/android/gms/internal/measurement/k9;->b:Lcom/google/android/gms/internal/measurement/k9;

    return-object v0
.end method


# virtual methods
.method abstract a(Ljava/lang/Object;J)V
.end method

.method abstract b(Ljava/lang/Object;Ljava/lang/Object;J)V
.end method
