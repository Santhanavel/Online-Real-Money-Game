.class public final synthetic Landroidx/room/i;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lu/a/a/c/a;


# static fields
.field public static final synthetic a:Landroidx/room/i;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/room/i;

    invoke-direct {v0}, Landroidx/room/i;-><init>()V

    sput-object v0, Landroidx/room/i;->a:Landroidx/room/i;

    return-void
.end method

.method private synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lu/g/a/f;

    invoke-interface {p1}, Lu/g/a/f;->executeInsert()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method
