.class public final Lcom/amazon/apay/hardened/external/model/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/UUID;

.field public final b:Ljava/lang/String;

.field public final c:Landroid/content/Context;

.field public final d:Landroid/app/PendingIntent;

.field public final e:Landroid/app/PendingIntent;

.field public final f:Landroidx/browser/customtabs/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/browser/customtabs/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, Lu1/c;->f(Landroid/content/Context;)V

    const-string v0, "clientId"

    .line 3
    invoke-static {p2, v0}, Lu1/c;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    iput-object v0, p0, Lcom/amazon/apay/hardened/external/model/a;->a:Ljava/util/UUID;

    .line 5
    iput-object p1, p0, Lcom/amazon/apay/hardened/external/model/a;->c:Landroid/content/Context;

    .line 6
    iput-object p2, p0, Lcom/amazon/apay/hardened/external/model/a;->b:Ljava/lang/String;

    .line 7
    iput-object p3, p0, Lcom/amazon/apay/hardened/external/model/a;->d:Landroid/app/PendingIntent;

    .line 8
    iput-object p4, p0, Lcom/amazon/apay/hardened/external/model/a;->e:Landroid/app/PendingIntent;

    .line 9
    iput-object p5, p0, Lcom/amazon/apay/hardened/external/model/a;->f:Landroidx/browser/customtabs/a;

    return-void
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/browser/customtabs/a;)Lcom/amazon/apay/hardened/external/model/a;
    .locals 7

    .line 1
    new-instance v6, Lcom/amazon/apay/hardened/external/model/a;

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v5}, Lcom/amazon/apay/hardened/external/model/a;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/browser/customtabs/a;)V

    return-object v6
.end method

.method public static b(Landroid/content/Context;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/browser/customtabs/a;)Lcom/amazon/apay/hardened/external/model/a;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lcom/amazon/apay/hardened/external/model/a;->a(Landroid/content/Context;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/browser/customtabs/a;)Lcom/amazon/apay/hardened/external/model/a;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/Context;Ljava/lang/String;Landroidx/browser/customtabs/a;)Lcom/amazon/apay/hardened/external/model/a;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, p1, v0, v0, p2}, Lcom/amazon/apay/hardened/external/model/a;->a(Landroid/content/Context;Ljava/lang/String;Landroid/app/PendingIntent;Landroid/app/PendingIntent;Landroidx/browser/customtabs/a;)Lcom/amazon/apay/hardened/external/model/a;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public d()Landroid/app/PendingIntent;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/external/model/a;->e:Landroid/app/PendingIntent;

    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/external/model/a;->b:Ljava/lang/String;

    return-object v0
.end method

.method public f()Landroid/app/PendingIntent;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/external/model/a;->d:Landroid/app/PendingIntent;

    return-object v0
.end method

.method public g()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/external/model/a;->c:Landroid/content/Context;

    return-object v0
.end method

.method public h()Landroidx/browser/customtabs/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/external/model/a;->f:Landroidx/browser/customtabs/a;

    return-object v0
.end method

.method public i()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/amazon/apay/hardened/external/model/a;->a:Ljava/util/UUID;

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
