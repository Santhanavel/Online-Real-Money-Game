.class public final synthetic Landroidx/room/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lu/a/a/c/a;


# static fields
.field public static final synthetic a:Landroidx/room/a;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/room/a;

    invoke-direct {v0}, Landroidx/room/a;-><init>()V

    sput-object v0, Landroidx/room/a;->a:Landroidx/room/a;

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

    check-cast p1, Lu/g/a/f;

    invoke-interface {p1}, Lu/g/a/f;->executeUpdateDelete()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
