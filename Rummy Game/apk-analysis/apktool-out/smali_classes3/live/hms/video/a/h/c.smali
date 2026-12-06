.class public final Llive/hms/video/a/h/c;
.super Ljava/lang/Object;
.source "RemoteTrackFactory.kt"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private final a:Llive/hms/video/sdk/managers/local/muteonphonecall/a;


# direct methods
.method public constructor <init>(Llive/hms/video/sdk/managers/local/muteonphonecall/a;)V
    .locals 1

    const-string v0, "centralTrackStatus"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/a/h/c;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/h/c;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    invoke-virtual {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/a;->close()V

    return-void
.end method
