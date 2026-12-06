.class public final Lp1/c/a/c/b/b/d;
.super Ljava/lang/Object;
.source "com.google.android.gms:play-services-auth-api-phone@@17.5.1"


# static fields
.field public static final a:Lcom/google/android/gms/common/d;

.field public static final b:Lcom/google/android/gms/common/d;

.field public static final c:Lcom/google/android/gms/common/d;

.field public static final d:Lcom/google/android/gms/common/d;

.field public static final e:[Lcom/google/android/gms/common/d;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/google/android/gms/common/d;

    const-string v1, "sms_code_autofill"

    const-wide/16 v2, 0x2

    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/gms/common/d;-><init>(Ljava/lang/String;J)V

    sput-object v0, Lp1/c/a/c/b/b/d;->a:Lcom/google/android/gms/common/d;

    new-instance v0, Lcom/google/android/gms/common/d;

    const-string v1, "sms_code_browser"

    .line 2
    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/gms/common/d;-><init>(Ljava/lang/String;J)V

    sput-object v0, Lp1/c/a/c/b/b/d;->b:Lcom/google/android/gms/common/d;

    new-instance v0, Lcom/google/android/gms/common/d;

    const-string v1, "sms_retrieve"

    const-wide/16 v2, 0x1

    .line 3
    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/gms/common/d;-><init>(Ljava/lang/String;J)V

    sput-object v0, Lp1/c/a/c/b/b/d;->c:Lcom/google/android/gms/common/d;

    new-instance v0, Lcom/google/android/gms/common/d;

    const-string v1, "user_consent"

    const-wide/16 v2, 0x3

    .line 4
    invoke-direct {v0, v1, v2, v3}, Lcom/google/android/gms/common/d;-><init>(Ljava/lang/String;J)V

    sput-object v0, Lp1/c/a/c/b/b/d;->d:Lcom/google/android/gms/common/d;

    const/4 v1, 0x4

    new-array v1, v1, [Lcom/google/android/gms/common/d;

    sget-object v2, Lp1/c/a/c/b/b/d;->a:Lcom/google/android/gms/common/d;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    sget-object v2, Lp1/c/a/c/b/b/d;->b:Lcom/google/android/gms/common/d;

    const/4 v3, 0x1

    aput-object v2, v1, v3

    sget-object v2, Lp1/c/a/c/b/b/d;->c:Lcom/google/android/gms/common/d;

    const/4 v3, 0x2

    aput-object v2, v1, v3

    const/4 v2, 0x3

    aput-object v0, v1, v2

    sput-object v1, Lp1/c/a/c/b/b/d;->e:[Lcom/google/android/gms/common/d;

    return-void
.end method
