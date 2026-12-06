.class public abstract Lokhttp3/k0/m/d$c;
.super Ljava/lang/Object;
.source "RealWebSocket.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/k0/m/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "c"
.end annotation


# instance fields
.field private final a:Z

.field private final b:Lf2/h;

.field private final c:Lf2/g;


# direct methods
.method public constructor <init>(ZLf2/h;Lf2/g;)V
    .locals 1

    const-string v0, "source"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sink"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lokhttp3/k0/m/d$c;->a:Z

    iput-object p2, p0, Lokhttp3/k0/m/d$c;->b:Lf2/h;

    iput-object p3, p0, Lokhttp3/k0/m/d$c;->c:Lf2/g;

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lokhttp3/k0/m/d$c;->a:Z

    return v0
.end method

.method public final b()Lf2/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d$c;->c:Lf2/g;

    return-object v0
.end method

.method public final c()Lf2/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d$c;->b:Lf2/h;

    return-object v0
.end method
