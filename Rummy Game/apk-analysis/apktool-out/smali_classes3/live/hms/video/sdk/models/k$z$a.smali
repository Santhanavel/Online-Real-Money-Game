.class public final Llive/hms/video/sdk/models/k$z$a;
.super Ljava/lang/Object;
.source "HMSNotifications.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/sdk/models/k$z;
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

    invoke-direct {p0}, Llive/hms/video/sdk/models/k$z$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/media/tracks/i;)Llive/hms/video/sdk/models/k$z;
    .locals 8

    const-string v0, "track"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Llive/hms/video/sdk/models/k$z;

    .line 2
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v2

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v4, "ROOT"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v1, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v3, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v4

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v5

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v6

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->d()Llive/hms/video/d/a/b;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/d/a/b;->a()Ljava/lang/String;

    move-result-object v7

    move-object v1, v0

    .line 8
    invoke-direct/range {v1 .. v7}, Llive/hms/video/sdk/models/k$z;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method
