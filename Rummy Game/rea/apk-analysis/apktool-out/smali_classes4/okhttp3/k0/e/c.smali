.class public final Lokhttp3/k0/e/c;
.super Ljava/lang/Object;
.source "CacheStrategy.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokhttp3/k0/e/c$b;,
        Lokhttp3/k0/e/c$a;
    }
.end annotation


# static fields
.field public static final c:Lokhttp3/k0/e/c$a;


# instance fields
.field private final a:Lokhttp3/d0;

.field private final b:Lokhttp3/f0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lokhttp3/k0/e/c$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lokhttp3/k0/e/c$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lokhttp3/k0/e/c;->c:Lokhttp3/k0/e/c$a;

    return-void
.end method

.method public constructor <init>(Lokhttp3/d0;Lokhttp3/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lokhttp3/k0/e/c;->a:Lokhttp3/d0;

    iput-object p2, p0, Lokhttp3/k0/e/c;->b:Lokhttp3/f0;

    return-void
.end method


# virtual methods
.method public final a()Lokhttp3/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/c;->b:Lokhttp3/f0;

    return-object v0
.end method

.method public final b()Lokhttp3/d0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/e/c;->a:Lokhttp3/d0;

    return-object v0
.end method
