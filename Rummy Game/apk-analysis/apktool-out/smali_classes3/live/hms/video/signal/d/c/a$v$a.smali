.class public final Llive/hms/video/signal/d/c/a$v$a;
.super Ljava/lang/Object;
.source "HMSParams.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/signal/d/c/a$v;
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

    invoke-direct {p0}, Llive/hms/video/signal/d/c/a$v$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/connection/models/c;)Llive/hms/video/signal/d/c/a$v;
    .locals 2

    const-string v0, "src"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Llive/hms/video/signal/d/c/a$v;

    invoke-virtual {p1}, Llive/hms/video/connection/models/c;->b()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/connection/models/HMSConnectionRole;->getValue()I

    move-result v1

    invoke-virtual {p1}, Llive/hms/video/connection/models/c;->a()Llive/hms/video/connection/models/b;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Llive/hms/video/signal/d/c/a$v;-><init>(ILlive/hms/video/connection/models/b;)V

    return-object v0
.end method
