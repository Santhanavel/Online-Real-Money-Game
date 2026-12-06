.class public final synthetic Landroidx/room/h;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lu/a/a/c/a;


# static fields
.field public static final synthetic a:Landroidx/room/h;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/room/h;

    invoke-direct {v0}, Landroidx/room/h;-><init>()V

    sput-object v0, Landroidx/room/h;->a:Landroidx/room/h;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lu/g/a/b;

    invoke-interface {p1}, Lu/g/a/b;->getAttachedDbs()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
