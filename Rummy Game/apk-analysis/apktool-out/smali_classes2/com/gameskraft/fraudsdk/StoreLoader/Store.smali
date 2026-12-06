.class public final Lcom/gameskraft/fraudsdk/StoreLoader/Store;
.super Landroid/content/ContextWrapper;
.source "Store.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/fraudsdk/StoreLoader/Store$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/gameskraft/fraudsdk/StoreLoader/Store$Companion;


# instance fields
.field private context:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/gameskraft/fraudsdk/StoreLoader/Store$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/StoreLoader/Store$Companion;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/gameskraft/fraudsdk/StoreLoader/Store;->Companion:Lcom/gameskraft/fraudsdk/StoreLoader/Store$Companion;

    const-string v0, "fraudsdk"

    .line 1
    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/StoreLoader/Store;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/StoreLoader/Store;->context:Landroid/content/Context;

    return-object v0
.end method

.method public final getPackgeManager()Landroid/content/pm/PackageManager;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    return-object v0
.end method

.method public final getPackgeName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getPackageName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final setContext(Landroid/content/Context;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/StoreLoader/Store;->context:Landroid/content/Context;

    return-void
.end method

.method public final native startAPKvalidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
.end method

.method public final native startSDKvalidation(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
.end method
