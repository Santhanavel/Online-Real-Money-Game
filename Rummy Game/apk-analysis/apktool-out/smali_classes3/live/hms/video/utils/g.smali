.class public final Llive/hms/video/utils/g;
.super Ljava/lang/Object;
.source "ExtensionUtils.kt"


# direct methods
.method public static final a(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {v0}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "GsonUtils.gson.toJson(this)"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final b(Ljava/lang/Object;)Lcom/google/gson/JsonObject;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Lcom/google/gson/JsonObject;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/h;->a:Llive/hms/video/utils/h;

    invoke-virtual {v0}, Llive/hms/video/utils/h;->a()Lcom/google/gson/Gson;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/google/gson/Gson;->toJsonTree(Ljava/lang/Object;)Lcom/google/gson/JsonElement;

    move-result-object p0

    invoke-virtual {p0}, Lcom/google/gson/JsonElement;->getAsJsonObject()Lcom/google/gson/JsonObject;

    move-result-object p0

    const-string v0, "GsonUtils.gson.toJsonTree(this).asJsonObject"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method
