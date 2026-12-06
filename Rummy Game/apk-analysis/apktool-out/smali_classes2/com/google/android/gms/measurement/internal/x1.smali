.class public final synthetic Lcom/google/android/gms/measurement/internal/x1;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-measurement-impl@@21.0.0"

# interfaces
.implements Lcom/google/android/gms/measurement/internal/n3;


# static fields
.field public static final synthetic a:Lcom/google/android/gms/measurement/internal/x1;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/android/gms/measurement/internal/x1;

    invoke-direct {v0}, Lcom/google/android/gms/measurement/internal/x1;-><init>()V

    sput-object v0, Lcom/google/android/gms/measurement/internal/x1;->a:Lcom/google/android/gms/measurement/internal/x1;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final zza()Ljava/lang/Object;
    .locals 1

    sget-object v0, Lcom/google/android/gms/measurement/internal/r3;->b:Lcom/google/android/gms/measurement/internal/q3;

    .line 1
    invoke-static {}, Lcom/google/android/gms/internal/measurement/tc;->c()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
