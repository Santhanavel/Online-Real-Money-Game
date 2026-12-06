.class public final Llive/hms/video/utils/p;
.super Ljava/lang/Object;
.source "LogUtils.kt"


# static fields
.field public static final a:Llive/hms/video/utils/p;

.field private static final b:[Ljava/lang/String;

.field private static final c:Ljava/text/SimpleDateFormat;

.field private static final d:Ljava/text/SimpleDateFormat;

.field private static e:Ljava/io/File;

.field private static f:Ljava/io/FileWriter;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Llive/hms/video/utils/p;

    invoke-direct {v0}, Llive/hms/video/utils/p;-><init>()V

    sput-object v0, Llive/hms/video/utils/p;->a:Llive/hms/video/utils/p;

    const/16 v0, 0x9

    new-array v0, v0, [Ljava/lang/String;

    .line 1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "Android SDK: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    const-string v2, "Release: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    sget-object v1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const-string v2, "Brand: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 4
    sget-object v1, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    const-string v2, "Device: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    .line 5
    sget-object v1, Landroid/os/Build;->ID:Ljava/lang/String;

    const-string v2, "Id: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 6
    sget-object v1, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    const-string v2, "Hardware: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 7
    sget-object v1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v2, "Manufacturer: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x6

    aput-object v1, v0, v2

    .line 8
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v2, "Model: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x7

    aput-object v1, v0, v2

    .line 9
    sget-object v1, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    const-string v2, "Product: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x8

    aput-object v1, v0, v2

    .line 10
    sput-object v0, Llive/hms/video/utils/p;->b:[Ljava/lang/String;

    .line 11
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string v2, "yyyy.MM.dd-HH:mm:ss.SSS"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sput-object v0, Llive/hms/video/utils/p;->c:Ljava/text/SimpleDateFormat;

    .line 12
    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string v2, "HH:mm:ss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    sput-object v0, Llive/hms/video/utils/p;->d:Ljava/text/SimpleDateFormat;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a()Ljava/text/SimpleDateFormat;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/utils/p;->d:Ljava/text/SimpleDateFormat;

    return-object v0
.end method

.method public static final synthetic b(Llive/hms/video/utils/p;Landroid/content/Context;Ljava/io/File;)Ljava/io/FileWriter;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/utils/p;->g(Landroid/content/Context;Ljava/io/File;)Ljava/io/FileWriter;

    move-result-object p0

    return-object p0
.end method

.method private static final d(Ljava/io/File;Ljava/io/File;)I
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->lastModified()J

    move-result-wide v0

    invoke-virtual {p0}, Ljava/io/File;->lastModified()J

    move-result-wide p0

    invoke-static {v0, v1, p0, p1}, Lkotlin/u/d/l;->h(JJ)I

    move-result p0

    return p0
.end method

.method private final g(Landroid/content/Context;Ljava/io/File;)Ljava/io/FileWriter;
    .locals 1

    if-nez p2, :cond_0

    const-string p2, "logs"

    const-string v0, "session_log"

    .line 1
    invoke-direct {p0, p1, p2, v0}, Llive/hms/video/utils/p;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;

    move-result-object p2

    :cond_0
    sput-object p2, Llive/hms/video/utils/p;->e:Ljava/io/File;

    .line 2
    new-instance p1, Ljava/io/FileWriter;

    sget-object p2, Llive/hms/video/utils/p;->e:Ljava/io/File;

    invoke-direct {p1, p2}, Ljava/io/FileWriter;-><init>(Ljava/io/File;)V

    .line 3
    sput-object p1, Llive/hms/video/utils/p;->f:Ljava/io/FileWriter;

    return-object p1
.end method

.method public static synthetic h(Ljava/io/File;Ljava/io/File;)I
    .locals 0

    invoke-static {p0, p1}, Llive/hms/video/utils/p;->d(Ljava/io/File;Ljava/io/File;)I

    move-result p0

    return p0
.end method

.method private final i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;
    .locals 4

    .line 1
    new-instance v0, Ljava/io/File;

    invoke-virtual {p1, p2}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    const-string p2, ""

    invoke-direct {v0, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 2
    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Llive/hms/video/utils/p;->c:Ljava/text/SimpleDateFormat;

    invoke-virtual {v1, p1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x2d

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v2

    invoke-virtual {p2, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 3
    new-instance p2, Ljava/io/File;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ".log"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, v0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    return-object p2
.end method


# virtual methods
.method public final c(Landroid/content/Context;)V
    .locals 9

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "max_dir_size"

    const-wide/32 v2, 0xf4240

    .line 2
    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0

    .line 3
    new-instance v2, Ljava/io/File;

    const-string v3, "logs"

    invoke-virtual {p1, v3}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    const-string v3, ""

    invoke-direct {v2, p1, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 4
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    move-result p1

    if-eqz p1, :cond_2

    const-wide/16 v3, 0x0

    .line 5
    invoke-virtual {v2}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    sget-object v2, Llive/hms/video/utils/c;->a:Llive/hms/video/utils/c;

    invoke-static {p1, v2}, Ljava/util/Arrays;->sort([Ljava/lang/Object;Ljava/util/Comparator;)V

    const/4 v2, 0x0

    .line 7
    array-length v5, p1

    :cond_1
    :goto_0
    if-ge v2, v5, :cond_2

    aget-object v6, p1, v2

    add-int/lit8 v2, v2, 0x1

    .line 8
    invoke-virtual {v6}, Ljava/io/File;->length()J

    move-result-wide v7

    add-long/2addr v3, v7

    cmp-long v7, v3, v0

    if-lez v7, :cond_1

    .line 9
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method

.method public final e()V
    .locals 2

    .line 1
    sget-object v0, Llive/hms/video/utils/p;->f:Ljava/io/FileWriter;

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    invoke-virtual {v1}, Llive/hms/video/utils/HMSLogger;->k()V

    .line 3
    invoke-virtual {v0}, Ljava/io/FileWriter;->close()V

    .line 4
    sget-object v0, Llive/hms/video/utils/p;->a:Llive/hms/video/utils/p;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Llive/hms/video/utils/p;->j(Ljava/io/File;)V

    .line 5
    sget-object v0, Llive/hms/video/utils/p;->a:Llive/hms/video/utils/p;

    invoke-virtual {v0, v1}, Llive/hms/video/utils/p;->k(Ljava/io/FileWriter;)V

    :goto_0
    return-void
.end method

.method public final f()Ljava/io/File;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/utils/p;->e:Ljava/io/File;

    return-object v0
.end method

.method public final j(Ljava/io/File;)V
    .locals 0

    .line 1
    sput-object p1, Llive/hms/video/utils/p;->e:Ljava/io/File;

    return-void
.end method

.method public final k(Ljava/io/FileWriter;)V
    .locals 0

    .line 1
    sput-object p1, Llive/hms/video/utils/p;->f:Ljava/io/FileWriter;

    return-void
.end method

.method public final l(Landroid/content/Context;)Ljava/lang/String;
    .locals 12

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/utils/p;->e()V

    .line 2
    new-instance v0, Lkotlin/u/d/x;

    invoke-direct {v0}, Lkotlin/u/d/x;-><init>()V

    const/4 v1, 0x0

    invoke-direct {p0, p1, v1}, Llive/hms/video/utils/p;->g(Landroid/content/Context;Ljava/io/File;)Ljava/io/FileWriter;

    move-result-object v2

    iput-object v2, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 3
    check-cast v2, Ljava/io/FileWriter;

    sget-object v3, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    invoke-virtual {v3}, Llive/hms/video/utils/l;->f()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Android Agent: "

    invoke-static {v4, v3}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/FileWriter;->write(Ljava/lang/String;)V

    .line 4
    iget-object v2, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    check-cast v2, Ljava/io/FileWriter;

    sget-object v3, Llive/hms/video/utils/p;->b:[Ljava/lang/String;

    const-string v4, "\n"

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x3e

    const/4 v11, 0x0

    invoke-static/range {v3 .. v11}, Lkotlin/collections/f;->B([Ljava/lang/Object;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/u/c/l;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "Device Info: "

    invoke-static {v4, v3}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/io/FileWriter;->write(Ljava/lang/String;)V

    .line 5
    sget-object v2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v3, Llive/hms/video/utils/p$a;

    invoke-direct {v3, v0, p1}, Llive/hms/video/utils/p$a;-><init>(Lkotlin/u/d/x;Landroid/content/Context;)V

    invoke-virtual {v2, v3}, Llive/hms/video/utils/HMSLogger;->f(Llive/hms/video/utils/HMSLogger$a;)V

    .line 6
    sget-object p1, Llive/hms/video/utils/p;->e:Ljava/io/File;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    :goto_0
    return-object v1
.end method
