.class public final Landroidx/core/e/f;
.super Ljava/lang/Object;
.source "TextDirectionHeuristicsCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/e/f$f;,
        Landroidx/core/e/f$a;,
        Landroidx/core/e/f$b;,
        Landroidx/core/e/f$c;,
        Landroidx/core/e/f$e;,
        Landroidx/core/e/f$d;
    }
.end annotation


# static fields
.field public static final a:Landroidx/core/e/e;

.field public static final b:Landroidx/core/e/e;

.field public static final c:Landroidx/core/e/e;

.field public static final d:Landroidx/core/e/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Landroidx/core/e/f$e;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/core/e/f$e;-><init>(Landroidx/core/e/f$c;Z)V

    sput-object v0, Landroidx/core/e/f;->a:Landroidx/core/e/e;

    .line 2
    new-instance v0, Landroidx/core/e/f$e;

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Landroidx/core/e/f$e;-><init>(Landroidx/core/e/f$c;Z)V

    sput-object v0, Landroidx/core/e/f;->b:Landroidx/core/e/e;

    .line 3
    new-instance v0, Landroidx/core/e/f$e;

    sget-object v1, Landroidx/core/e/f$b;->a:Landroidx/core/e/f$b;

    invoke-direct {v0, v1, v2}, Landroidx/core/e/f$e;-><init>(Landroidx/core/e/f$c;Z)V

    sput-object v0, Landroidx/core/e/f;->c:Landroidx/core/e/e;

    .line 4
    new-instance v0, Landroidx/core/e/f$e;

    sget-object v1, Landroidx/core/e/f$b;->a:Landroidx/core/e/f$b;

    invoke-direct {v0, v1, v3}, Landroidx/core/e/f$e;-><init>(Landroidx/core/e/f$c;Z)V

    sput-object v0, Landroidx/core/e/f;->d:Landroidx/core/e/e;

    .line 5
    sget-object v0, Landroidx/core/e/f$a;->b:Landroidx/core/e/f$a;

    .line 6
    sget-object v0, Landroidx/core/e/f$f;->b:Landroidx/core/e/f$f;

    return-void
.end method

.method static a(I)I
    .locals 1

    const/4 v0, 0x1

    if-eqz p0, :cond_1

    if-eq p0, v0, :cond_0

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    return v0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    return v0
.end method

.method static b(I)I
    .locals 2

    const/4 v0, 0x1

    if-eqz p0, :cond_1

    if-eq p0, v0, :cond_0

    const/4 v1, 0x2

    if-eq p0, v1, :cond_0

    packed-switch p0, :pswitch_data_0

    return v1

    :cond_0
    :pswitch_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :pswitch_1
    return v0

    nop

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
