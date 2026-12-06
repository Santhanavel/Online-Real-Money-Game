.class public final Lokhttp3/k0/m/b;
.super Ljava/lang/Object;
.source "MessageDeflater.kt"


# static fields
.field private static final a:Lf2/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Lf2/i;->e:Lf2/i$a;

    const-string v1, "000000ffff"

    invoke-virtual {v0, v1}, Lf2/i$a;->b(Ljava/lang/String;)Lf2/i;

    move-result-object v0

    sput-object v0, Lokhttp3/k0/m/b;->a:Lf2/i;

    return-void
.end method

.method public static final synthetic a()Lf2/i;
    .locals 1

    .line 1
    sget-object v0, Lokhttp3/k0/m/b;->a:Lf2/i;

    return-object v0
.end method
