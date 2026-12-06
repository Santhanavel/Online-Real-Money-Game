.class public final Lokhttp3/g0$a$a;
.super Lokhttp3/g0;
.source "ResponseBody.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/g0$a;->b(Lf2/h;Lokhttp3/a0;J)Lokhttp3/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic b:Lf2/h;

.field final synthetic c:Lokhttp3/a0;

.field final synthetic d:J


# direct methods
.method constructor <init>(Lf2/h;Lokhttp3/a0;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lokhttp3/g0$a$a;->b:Lf2/h;

    iput-object p2, p0, Lokhttp3/g0$a$a;->c:Lokhttp3/a0;

    iput-wide p3, p0, Lokhttp3/g0$a$a;->d:J

    invoke-direct {p0}, Lokhttp3/g0;-><init>()V

    return-void
.end method


# virtual methods
.method public f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lokhttp3/g0$a$a;->d:J

    return-wide v0
.end method

.method public g()Lokhttp3/a0;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/g0$a$a;->c:Lokhttp3/a0;

    return-object v0
.end method

.method public m()Lf2/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lokhttp3/g0$a$a;->b:Lf2/h;

    return-object v0
.end method
