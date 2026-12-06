.class public final Lokhttp3/k0/m/d$f;
.super Lokhttp3/k0/f/a;
.source "TaskQueue.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/k0/m/d;->s(Ljava/lang/String;Lokhttp3/k0/m/d$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic e:J

.field final synthetic f:Lokhttp3/k0/m/d;

.field final synthetic g:Lokhttp3/k0/m/d$c;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JLokhttp3/k0/m/d;Ljava/lang/String;Lokhttp3/k0/m/d$c;Lokhttp3/k0/m/e;)V
    .locals 0

    iput-wide p3, p0, Lokhttp3/k0/m/d$f;->e:J

    iput-object p5, p0, Lokhttp3/k0/m/d$f;->f:Lokhttp3/k0/m/d;

    iput-object p7, p0, Lokhttp3/k0/m/d$f;->g:Lokhttp3/k0/m/d$c;

    const/4 p1, 0x0

    const/4 p3, 0x2

    const/4 p4, 0x0

    .line 1
    invoke-direct {p0, p2, p1, p3, p4}, Lokhttp3/k0/f/a;-><init>(Ljava/lang/String;ZILkotlin/u/d/g;)V

    return-void
.end method


# virtual methods
.method public f()J
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d$f;->f:Lokhttp3/k0/m/d;

    invoke-virtual {v0}, Lokhttp3/k0/m/d;->y()V

    .line 2
    iget-wide v0, p0, Lokhttp3/k0/m/d$f;->e:J

    return-wide v0
.end method
