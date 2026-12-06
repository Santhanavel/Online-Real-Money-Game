.class public final Llive/hms/video/signal/d/c/a$b;
.super Ljava/lang/Object;
.source "HMSParams.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/signal/d/c/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/signal/d/c/a$b$a;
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

    invoke-direct {p0}, Llive/hms/video/signal/d/c/a$b;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/signal/HMSSignalMethod;Lcom/google/gson/JsonObject;)Llive/hms/video/signal/d/c/a;
    .locals 1

    const-string v0, "method"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/signal/d/c/a$b$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_4

    const/4 v0, 0x2

    if-eq p1, v0, :cond_3

    const/4 v0, 0x3

    if-eq p1, v0, :cond_2

    const/4 v0, 0x4

    if-eq p1, v0, :cond_1

    const/4 v0, 0x5

    if-eq p1, v0, :cond_0

    const-class p1, Llive/hms/video/signal/d/c/a$w;

    goto :goto_0

    :cond_0
    const-class p1, Llive/hms/video/signal/d/c/a$j;

    goto :goto_0

    :cond_1
    const-class p1, Llive/hms/video/signal/d/c/a$v;

    goto :goto_0

    :cond_2
    const-class p1, Llive/hms/video/signal/d/c/a$i;

    goto :goto_0

    :cond_3
    const-class p1, Llive/hms/video/signal/d/c/a$g;

    goto :goto_0

    :cond_4
    const-class p1, Llive/hms/video/signal/d/c/a$a;

    .line 2
    :goto_0
    sget-object v0, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {v0}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object v0

    invoke-virtual {v0, p2, p1}, Lcom/google/gson/Gson;->fromJson(Lcom/google/gson/JsonElement;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    const-string p2, "GsonUtils.gson.fromJson(params, cls)"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Llive/hms/video/signal/d/c/a;

    return-object p1
.end method
