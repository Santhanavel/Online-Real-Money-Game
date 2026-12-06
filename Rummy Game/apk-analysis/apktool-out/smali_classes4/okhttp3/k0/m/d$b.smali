.class public final Lokhttp3/k0/m/d$b;
.super Ljava/lang/Object;
.source "RealWebSocket.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/k0/m/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:I

.field private final b:Lf2/i;


# direct methods
.method public constructor <init>(ILf2/i;)V
    .locals 1

    const-string v0, "data"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lokhttp3/k0/m/d$b;->a:I

    iput-object p2, p0, Lokhttp3/k0/m/d$b;->b:Lf2/i;

    return-void
.end method


# virtual methods
.method public final a()Lf2/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d$b;->b:Lf2/i;

    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/k0/m/d$b;->a:I

    return v0
.end method
