.class public final synthetic Llive/hms/video/utils/c;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/util/Comparator;


# static fields
.field public static final synthetic a:Llive/hms/video/utils/c;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/utils/c;

    invoke-direct {v0}, Llive/hms/video/utils/c;-><init>()V

    sput-object v0, Llive/hms/video/utils/c;->a:Llive/hms/video/utils/c;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Ljava/io/File;

    check-cast p2, Ljava/io/File;

    invoke-static {p1, p2}, Llive/hms/video/utils/p;->h(Ljava/io/File;Ljava/io/File;)I

    move-result p1

    return p1
.end method
