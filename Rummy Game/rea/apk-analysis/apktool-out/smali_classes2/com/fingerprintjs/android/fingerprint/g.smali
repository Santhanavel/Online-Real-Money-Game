.class public final Lcom/fingerprintjs/android/fingerprint/g;
.super Ljava/lang/Object;
.source "FingerprinterFactory.kt"


# static fields
.field public static final a:Lcom/fingerprintjs/android/fingerprint/g;

.field private static b:Lcom/fingerprintjs/android/fingerprint/c;

.field private static c:Lcom/fingerprintjs/android/fingerprint/f;

.field private static d:Lcom/fingerprintjs/android/fingerprint/j/b/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lcom/fingerprintjs/android/fingerprint/g;

    invoke-direct {v0}, Lcom/fingerprintjs/android/fingerprint/g;-><init>()V

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/g;->a:Lcom/fingerprintjs/android/fingerprint/g;

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/c;

    const/4 v1, 0x3

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-direct {v0, v1, v2, v3, v2}, Lcom/fingerprintjs/android/fingerprint/c;-><init>(ILcom/fingerprintjs/android/fingerprint/j/b/a;ILkotlin/u/d/g;)V

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    .line 2
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/j/b/b;

    invoke-direct {v0}, Lcom/fingerprintjs/android/fingerprint/j/b/b;-><init>()V

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/g;->d:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/i/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/i/a;

    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/i/a;-><init>(Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method private final b(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/b;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/b;

    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/b;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method private final c()Lcom/fingerprintjs/android/fingerprint/info_providers/d;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/e;

    invoke-direct {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/e;-><init>()V

    return-object v0
.end method

.method private final d()Lcom/fingerprintjs/android/fingerprint/info_providers/g;
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-lt v0, v1, :cond_0

    .line 2
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/g;

    .line 3
    new-instance v1, Landroid/media/MediaCodecList;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/media/MediaCodecList;-><init>(I)V

    .line 4
    invoke-direct {v0, v1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g;-><init>(Landroid/media/MediaCodecList;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method private final e()Lcom/fingerprintjs/android/fingerprint/info_providers/i;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/i;

    invoke-direct {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/i;-><init>()V

    return-object v0
.end method

.method private final f(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;
    .locals 4

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

    .line 2
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->l(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/i/b;

    move-result-object v1

    .line 3
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->a(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/i/a;

    move-result-object p1

    .line 4
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/g;->p()Lcom/fingerprintjs/android/fingerprint/i/c;

    move-result-object v2

    .line 5
    sget-object v3, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    invoke-virtual {v3}, Lcom/fingerprintjs/android/fingerprint/c;->b()I

    move-result v3

    .line 6
    invoke-direct {v0, v1, p1, v2, v3}, Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;-><init>(Lcom/fingerprintjs/android/fingerprint/i/b;Lcom/fingerprintjs/android/fingerprint/i/a;Lcom/fingerprintjs/android/fingerprint/i/c;I)V

    return-object v0
.end method

.method private final g(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/k;
    .locals 4

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/k;

    .line 2
    new-instance v1, Landroid/media/RingtoneManager;

    invoke-direct {v1, p1}, Landroid/media/RingtoneManager;-><init>(Landroid/content/Context;)V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v2

    const-string v3, "context.assets"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p1

    const-string v3, "context.resources.configuration"

    invoke-static {p1, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {v0, v1, v2, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/k;-><init>(Landroid/media/RingtoneManager;Landroid/content/res/AssetManager;Landroid/content/res/Configuration;)V

    return-object v0
.end method

.method private final h(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/m;
    .locals 3

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/m;

    const-string v1, "device_policy"

    .line 2
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1

    check-cast v1, Landroid/app/admin/DevicePolicyManager;

    const-string v2, "keyguard"

    .line 3
    invoke-virtual {p1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Landroid/app/KeyguardManager;

    .line 4
    invoke-direct {v0, v1, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/m;-><init>(Landroid/app/admin/DevicePolicyManager;Landroid/app/KeyguardManager;)V

    return-object v0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.app.KeyguardManager"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 6
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final i(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;
    .locals 8

    .line 1
    new-instance v7, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;

    .line 2
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->v(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/h0;

    move-result-object v1

    .line 3
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->g(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/k;

    move-result-object v2

    .line 4
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->h(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/m;

    move-result-object v3

    .line 5
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->j(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/p;

    move-result-object v4

    .line 6
    sget-object v5, Lcom/fingerprintjs/android/fingerprint/g;->d:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 7
    sget-object p1, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    invoke-virtual {p1}, Lcom/fingerprintjs/android/fingerprint/c;->b()I

    move-result v6

    move-object v0, v7

    .line 8
    invoke-direct/range {v0 .. v6}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/g0;Lcom/fingerprintjs/android/fingerprint/info_providers/j;Lcom/fingerprintjs/android/fingerprint/info_providers/l;Lcom/fingerprintjs/android/fingerprint/info_providers/o;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V

    return-object v7
.end method

.method private final j(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/p;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/p;

    .line 2
    invoke-static {p1}, Landroidx/core/a/a/a;->a(Landroid/content/Context;)Landroidx/core/a/a/a;

    move-result-object p1

    const-string v1, "from(context)"

    invoke-static {p1, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/p;-><init>(Landroidx/core/a/a/a;)V

    return-object v0
.end method

.method private final k(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/r;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/r;

    const-string v1, "activity"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Landroid/app/ActivityManager;

    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/r;-><init>(Landroid/app/ActivityManager;)V

    return-object v0

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.app.ActivityManager"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final l(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/i/b;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/i/b;

    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/i/b;-><init>(Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method private final m(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;
    .locals 12

    .line 1
    new-instance v11, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;

    .line 2
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/g;->e()Lcom/fingerprintjs/android/fingerprint/info_providers/i;

    move-result-object v1

    .line 3
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->q(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/w;

    move-result-object v2

    .line 4
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/g;->r()Lcom/fingerprintjs/android/fingerprint/info_providers/z;

    move-result-object v3

    .line 5
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->u(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/f0;

    move-result-object v4

    .line 6
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->n(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/u;

    move-result-object v5

    .line 7
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->b(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/b;

    move-result-object v6

    .line 8
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/g;->c()Lcom/fingerprintjs/android/fingerprint/info_providers/d;

    move-result-object v7

    .line 9
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->k(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/r;

    move-result-object v8

    .line 10
    sget-object v9, Lcom/fingerprintjs/android/fingerprint/g;->d:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 11
    sget-object p1, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    invoke-virtual {p1}, Lcom/fingerprintjs/android/fingerprint/c;->b()I

    move-result v10

    move-object v0, v11

    .line 12
    invoke-direct/range {v0 .. v10}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/h;Lcom/fingerprintjs/android/fingerprint/info_providers/w;Lcom/fingerprintjs/android/fingerprint/info_providers/y;Lcom/fingerprintjs/android/fingerprint/info_providers/e0;Lcom/fingerprintjs/android/fingerprint/info_providers/t;Lcom/fingerprintjs/android/fingerprint/info_providers/a;Lcom/fingerprintjs/android/fingerprint/info_providers/d;Lcom/fingerprintjs/android/fingerprint/info_providers/q;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V

    return-object v11
.end method

.method private final n(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/u;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/u;

    const-string v1, "input"

    .line 2
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Landroid/hardware/input/InputManager;

    .line 3
    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/u;-><init>(Landroid/hardware/input/InputManager;)V

    return-object v0

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.hardware.input.InputManager"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final o(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;
    .locals 3

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;

    .line 2
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->t(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/c0;

    move-result-object p1

    .line 3
    sget-object v1, Lcom/fingerprintjs/android/fingerprint/g;->d:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 4
    sget-object v2, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/c;->b()I

    move-result v2

    .line 5
    invoke-direct {v0, p1, v1, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/b0;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V

    return-object v0
.end method

.method private final p()Lcom/fingerprintjs/android/fingerprint/i/c;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/i/c;

    invoke-direct {v0}, Lcom/fingerprintjs/android/fingerprint/i/c;-><init>()V

    return-object v0
.end method

.method private final q(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/w;
    .locals 3

    const-string v0, "activity"

    .line 1
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    check-cast v0, Landroid/app/ActivityManager;

    .line 2
    invoke-static {}, Landroid/os/Environment;->getRootDirectory()Ljava/io/File;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    .line 3
    new-instance v2, Landroid/os/StatFs;

    invoke-direct {v2, v1}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    .line 4
    invoke-virtual {p1, v1}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    if-nez p1, :cond_0

    move-object p1, v1

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_1

    .line 5
    new-instance v1, Landroid/os/StatFs;

    invoke-direct {v1, p1}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 6
    :cond_1
    new-instance p1, Lcom/fingerprintjs/android/fingerprint/info_providers/x;

    invoke-direct {p1, v0, v2, v1}, Lcom/fingerprintjs/android/fingerprint/info_providers/x;-><init>(Landroid/app/ActivityManager;Landroid/os/StatFs;Landroid/os/StatFs;)V

    return-object p1

    .line 7
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.app.ActivityManager"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final r()Lcom/fingerprintjs/android/fingerprint/info_providers/z;
    .locals 1

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/z;

    invoke-direct {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/z;-><init>()V

    return-object v0
.end method

.method private final s(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;
    .locals 7

    .line 1
    new-instance v6, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;

    .line 2
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/g;->r()Lcom/fingerprintjs/android/fingerprint/info_providers/z;

    move-result-object v1

    .line 3
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/g;->d()Lcom/fingerprintjs/android/fingerprint/info_providers/g;

    move-result-object v2

    .line 4
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->h(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/m;

    move-result-object v3

    .line 5
    sget-object v4, Lcom/fingerprintjs/android/fingerprint/g;->d:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 6
    sget-object p1, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    invoke-virtual {p1}, Lcom/fingerprintjs/android/fingerprint/c;->b()I

    move-result v5

    move-object v0, v6

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/y;Lcom/fingerprintjs/android/fingerprint/info_providers/f;Lcom/fingerprintjs/android/fingerprint/info_providers/l;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V

    return-object v6
.end method

.method private final t(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/c0;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/c0;

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p1

    const-string v1, "context.packageManager"

    invoke-static {p1, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/c0;-><init>(Landroid/content/pm/PackageManager;)V

    return-object v0
.end method

.method private final u(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/f0;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/f0;

    const-string v1, "sensor"

    .line 2
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Landroid/hardware/SensorManager;

    .line 3
    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/f0;-><init>(Landroid/hardware/SensorManager;)V

    return-object v0

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.hardware.SensorManager"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final v(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/info_providers/h0;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p1

    const-string v1, "context.contentResolver"

    invoke-static {p1, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {v0, p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/h0;-><init>(Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method public static final w(Landroid/content/Context;Lcom/fingerprintjs/android/fingerprint/c;)Lcom/fingerprintjs/android/fingerprint/f;
    .locals 2

    const-string v0, "context"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "configuration"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    invoke-static {v0, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    .line 2
    sput-object v0, Lcom/fingerprintjs/android/fingerprint/g;->c:Lcom/fingerprintjs/android/fingerprint/f;

    .line 3
    :cond_0
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/g;->c:Lcom/fingerprintjs/android/fingerprint/f;

    if-nez v0, :cond_2

    const-class v0, Lcom/fingerprintjs/android/fingerprint/g;

    .line 4
    monitor-enter v0

    .line 5
    :try_start_0
    sget-object v1, Lcom/fingerprintjs/android/fingerprint/g;->c:Lcom/fingerprintjs/android/fingerprint/f;

    if-nez v1, :cond_1

    .line 6
    sget-object v1, Lcom/fingerprintjs/android/fingerprint/g;->a:Lcom/fingerprintjs/android/fingerprint/g;

    invoke-direct {v1, p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->x(Landroid/content/Context;Lcom/fingerprintjs/android/fingerprint/c;)Lcom/fingerprintjs/android/fingerprint/f;

    move-result-object p0

    sput-object p0, Lcom/fingerprintjs/android/fingerprint/g;->c:Lcom/fingerprintjs/android/fingerprint/f;

    .line 7
    :cond_1
    sget-object p0, Lkotlin/q;->a:Lkotlin/q;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0

    .line 9
    :cond_2
    :goto_0
    sget-object p0, Lcom/fingerprintjs/android/fingerprint/g;->c:Lcom/fingerprintjs/android/fingerprint/f;

    invoke-static {p0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    return-object p0
.end method

.method private final x(Landroid/content/Context;Lcom/fingerprintjs/android/fingerprint/c;)Lcom/fingerprintjs/android/fingerprint/f;
    .locals 8

    .line 1
    sput-object p2, Lcom/fingerprintjs/android/fingerprint/g;->b:Lcom/fingerprintjs/android/fingerprint/c;

    .line 2
    invoke-virtual {p2}, Lcom/fingerprintjs/android/fingerprint/c;->a()Lcom/fingerprintjs/android/fingerprint/j/b/a;

    move-result-object v0

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/g;->d:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 3
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/h;

    .line 4
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->m(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;

    move-result-object v2

    .line 5
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->s(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;

    move-result-object v3

    .line 6
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->f(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;

    move-result-object v4

    .line 7
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->o(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;

    move-result-object v5

    .line 8
    invoke-direct {p0, p1}, Lcom/fingerprintjs/android/fingerprint/g;->i(Landroid/content/Context;)Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;

    move-result-object v6

    move-object v1, v0

    move-object v7, p2

    .line 9
    invoke-direct/range {v1 .. v7}, Lcom/fingerprintjs/android/fingerprint/h;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/j/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/f/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/i/b;Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;Lcom/fingerprintjs/android/fingerprint/c;)V

    return-object v0
.end method
