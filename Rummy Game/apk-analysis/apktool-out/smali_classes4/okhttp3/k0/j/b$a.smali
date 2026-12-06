.class public final Lokhttp3/k0/j/b$a;
.super Ljava/lang/Object;
.source "AndroidPlatform.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/k0/j/b;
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

    .line 2
    invoke-direct {p0}, Lokhttp3/k0/j/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lokhttp3/k0/j/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lokhttp3/k0/j/b$a;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lokhttp3/k0/j/b;

    invoke-direct {v0}, Lokhttp3/k0/j/b;-><init>()V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final b()Z
    .locals 1

    .line 1
    invoke-static {}, Lokhttp3/k0/j/b;->q()Z

    move-result v0

    return v0
.end method
