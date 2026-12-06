.class public final Lc1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Z = false

.field public static b:Lc1/c;

.field public static c:Landroidx/work/t;


# direct methods
.method public static a(Ljava/lang/String;)V
    .locals 4

    const-string v0, "events"

    .line 1
    :try_start_0
    new-instance v1, Lorg/json/JSONArray;

    sget-object v2, Lc1/b;->b:Lc1/c;

    invoke-virtual {v2, v0}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-virtual {v1, p0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 3
    sget-object v2, Lc1/b;->b:Lc1/c;

    invoke-virtual {v1}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Lc1/c;->c(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p0, v2, v3

    const-string p0, "RecordManager:addEvent failed for event: %s"

    .line 4
    invoke-static {v1, p0, v2}, Ltimber/log/Timber;->e(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 5
    sget-object p0, Lc1/b;->b:Lc1/c;

    invoke-virtual {p0, v0}, Lc1/c;->d(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    sget-object v0, Lc1/b;->b:Lc1/c;

    invoke-virtual {v0, p0, p1}, Lc1/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lc1/b;->b:Lc1/c;

    invoke-virtual {v0, p0}, Lc1/c;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
