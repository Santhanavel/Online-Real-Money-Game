.class public final Lokhttp3/k0/m/d$a;
.super Ljava/lang/Object;
.source "RealWebSocket.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/k0/m/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:I

.field private final b:Lf2/i;

.field private final c:J


# direct methods
.method public constructor <init>(ILf2/i;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lokhttp3/k0/m/d$a;->a:I

    iput-object p2, p0, Lokhttp3/k0/m/d$a;->b:Lf2/i;

    iput-wide p3, p0, Lokhttp3/k0/m/d$a;->c:J

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lokhttp3/k0/m/d$a;->c:J

    return-wide v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lokhttp3/k0/m/d$a;->a:I

    return v0
.end method

.method public final c()Lf2/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d$a;->b:Lf2/i;

    return-object v0
.end method
