.class public final Llive/hms/video/signal/d/c/a$d$a;
.super Ljava/lang/Object;
.source "HMSParams.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/signal/d/c/a$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/signal/d/c/a$d$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/b/a;)Llive/hms/video/signal/d/c/a$d;
    .locals 5

    const-string v0, "src"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Llive/hms/video/signal/d/c/a$d;

    invoke-virtual {p1}, Llive/hms/video/b/a;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/b/a;->c()Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/b/a;->d()J

    move-result-wide v3

    invoke-direct {v0, v1, v2, v3, v4}, Llive/hms/video/signal/d/c/a$d;-><init>(Ljava/lang/String;Ljava/util/HashMap;J)V

    return-object v0
.end method
