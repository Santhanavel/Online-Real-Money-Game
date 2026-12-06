.class public final Llive/hms/video/e/o$k0;
.super Ljava/lang/Object;
.source "SDKDelegate.kt"

# interfaces
.implements Llive/hms/video/b/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;-><init>(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/settings/c;Llive/hms/video/e/p;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/o$k0;->a:Llive/hms/video/e/o;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(JLjava/lang/String;JJZ)V
    .locals 11

    const-string v0, "trackId"

    move-object v4, p3

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p0

    .line 1
    iget-object v1, v0, Llive/hms/video/e/o$k0;->a:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v1

    invoke-interface {v1}, Llive/hms/video/f/b;->v()Llive/hms/video/b/c;

    move-result-object v10

    .line 2
    sget-object v1, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    move-wide v2, p1

    move-wide v5, p4

    move-wide/from16 v7, p6

    move/from16 v9, p8

    invoke-virtual/range {v1 .. v9}, Llive/hms/video/b/b;->m(JLjava/lang/String;JJZ)Llive/hms/video/b/a;

    move-result-object v1

    .line 3
    invoke-virtual {v10, v1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    return-void
.end method

.method public flush()V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o$k0;->a:Llive/hms/video/e/o;

    invoke-static {v0}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v0

    invoke-interface {v0}, Llive/hms/video/f/b;->v()Llive/hms/video/b/c;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/b/c;->d()V

    return-void
.end method
