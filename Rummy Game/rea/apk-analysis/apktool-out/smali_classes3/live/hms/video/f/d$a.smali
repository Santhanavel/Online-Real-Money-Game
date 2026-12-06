.class public final Llive/hms/video/f/d$a;
.super Ljava/lang/Object;
.source "RetryScheduler.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/f/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/f/d$a$a;
    }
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

    invoke-direct {p0}, Llive/hms/video/f/d$a;-><init>()V

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/f/d$a;Llive/hms/video/transport/models/TransportFailureCategory;)J
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/f/d$a;->b(Llive/hms/video/transport/models/TransportFailureCategory;)J

    move-result-wide p0

    return-wide p0
.end method

.method private final b(Llive/hms/video/transport/models/TransportFailureCategory;)J
    .locals 5

    .line 1
    sget-object v0, Lkotlin/w/c;->a:Lkotlin/w/c$a;

    const/16 v1, 0x3e8

    invoke-virtual {v0, v1}, Lkotlin/w/c$a;->c(I)I

    move-result v0

    .line 2
    sget-object v1, Llive/hms/video/f/d$a$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_1

    const/4 v1, 0x2

    if-eq p1, v1, :cond_1

    const/4 v1, 0x3

    if-eq p1, v1, :cond_0

    const-wide/16 v0, 0x0

    goto :goto_0

    :cond_0
    const-wide/16 v1, 0x7d0

    int-to-long v3, v0

    add-long v0, v3, v1

    goto :goto_0

    :cond_1
    const-wide/16 v0, 0x3e8

    :goto_0
    return-wide v0
.end method
