.class public final Lokhttp3/k0/m/d$g;
.super Lokhttp3/k0/f/a;
.source "TaskQueue.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lokhttp3/k0/m/d;->x()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic e:Lokhttp3/k0/m/d;

.field final synthetic f:Lokhttp3/k0/m/h;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;ZLokhttp3/k0/m/d;Lokhttp3/k0/m/h;Lf2/i;Lkotlin/u/d/x;Lkotlin/u/d/v;Lkotlin/u/d/x;Lkotlin/u/d/x;Lkotlin/u/d/x;Lkotlin/u/d/x;)V
    .locals 0

    iput-object p5, p0, Lokhttp3/k0/m/d$g;->e:Lokhttp3/k0/m/d;

    iput-object p6, p0, Lokhttp3/k0/m/d$g;->f:Lokhttp3/k0/m/h;

    .line 1
    invoke-direct {p0, p3, p4}, Lokhttp3/k0/f/a;-><init>(Ljava/lang/String;Z)V

    return-void
.end method


# virtual methods
.method public f()J
    .locals 2

    .line 1
    iget-object v0, p0, Lokhttp3/k0/m/d$g;->e:Lokhttp3/k0/m/d;

    invoke-virtual {v0}, Lokhttp3/k0/m/d;->m()V

    const-wide/16 v0, -0x1

    return-wide v0
.end method
