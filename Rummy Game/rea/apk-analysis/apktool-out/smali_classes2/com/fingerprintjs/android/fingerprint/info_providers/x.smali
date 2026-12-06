.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/x;
.super Ljava/lang/Object;
.source "MemInfoProvider.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/info_providers/w;


# instance fields
.field private final a:Landroid/app/ActivityManager;

.field private final b:Landroid/os/StatFs;


# direct methods
.method public constructor <init>(Landroid/app/ActivityManager;Landroid/os/StatFs;Landroid/os/StatFs;)V
    .locals 0

    const-string p3, "activityManager"

    invoke-static {p1, p3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "internalStorageStats"

    invoke-static {p2, p3}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/x;->a:Landroid/app/ActivityManager;

    .line 3
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/x;->b:Landroid/os/StatFs;

    return-void
.end method

.method public static final synthetic c(Lcom/fingerprintjs/android/fingerprint/info_providers/x;)Landroid/app/ActivityManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/x;->a:Landroid/app/ActivityManager;

    return-object p0
.end method

.method public static final synthetic d(Lcom/fingerprintjs/android/fingerprint/info_providers/x;)Landroid/os/StatFs;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/x;->b:Landroid/os/StatFs;

    return-object p0
.end method


# virtual methods
.method public a()J
    .locals 3

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/x$a;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/x$a;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/x;)V

    const-wide/16 v1, 0x0

    .line 2
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 3
    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    return-wide v0
.end method

.method public b()J
    .locals 3

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/x$b;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/x$b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/x;)V

    const-wide/16 v1, 0x0

    .line 2
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    .line 3
    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    return-wide v0
.end method
