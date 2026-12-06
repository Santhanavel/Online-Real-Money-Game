.class public interface abstract Lokhttp3/c;
.super Ljava/lang/Object;
.source "Authenticator.kt"


# static fields
.field public static final a:Lokhttp3/c;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lokhttp3/b;

    invoke-direct {v0}, Lokhttp3/b;-><init>()V

    sput-object v0, Lokhttp3/c;->a:Lokhttp3/c;

    .line 2
    new-instance v0, Lokhttp3/k0/d/b;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v1}, Lokhttp3/k0/d/b;-><init>(Lokhttp3/t;ILkotlin/u/d/g;)V

    return-void
.end method


# virtual methods
.method public abstract a(Lokhttp3/h0;Lokhttp3/f0;)Lokhttp3/d0;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
