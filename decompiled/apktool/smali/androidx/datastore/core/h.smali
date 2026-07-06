.class public final Landroidx/datastore/core/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroidx/datastore/core/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/datastore/core/h;

    invoke-direct {v0}, Landroidx/datastore/core/h;-><init>()V

    sput-object v0, Landroidx/datastore/core/h;->a:Landroidx/datastore/core/h;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic c(Landroidx/datastore/core/h;Landroidx/datastore/core/s;Lm0/b;Ljava/util/List;Lkotlinx/coroutines/n0;Ll7/a;ILjava/lang/Object;)Landroidx/datastore/core/g;
    .locals 7

    .prologue
    and-int/lit8 p7, p6, 0x2

    const/4 v0, 0x0

    if-eqz p7, :cond_0

    move-object v3, v0

    goto :goto_0

    :cond_0
    move-object v3, p2

    :goto_0
    and-int/lit8 p2, p6, 0x4

    if-eqz p2, :cond_1

    invoke-static {}, La7/r;->j()Ljava/util/List;

    move-result-object p3

    :cond_1
    move-object v4, p3

    and-int/lit8 p2, p6, 0x8

    if-eqz p2, :cond_2

    invoke-static {}, Lkotlinx/coroutines/a1;->b()Lkotlinx/coroutines/j0;

    move-result-object p2

    const/4 p3, 0x1

    invoke-static {v0, p3, v0}, Lkotlinx/coroutines/p2;->b(Lkotlinx/coroutines/w1;ILjava/lang/Object;)Lkotlinx/coroutines/a0;

    move-result-object p3

    invoke-virtual {p2, p3}, Lkotlin/coroutines/a;->plus(Lkotlin/coroutines/d;)Lkotlin/coroutines/d;

    move-result-object p2

    invoke-static {p2}, Lkotlinx/coroutines/o0;->a(Lkotlin/coroutines/d;)Lkotlinx/coroutines/n0;

    move-result-object p4

    :cond_2
    move-object v5, p4

    move-object v1, p0

    move-object v2, p1

    move-object v6, p5

    invoke-virtual/range {v1 .. v6}, Landroidx/datastore/core/h;->a(Landroidx/datastore/core/s;Lm0/b;Ljava/util/List;Lkotlinx/coroutines/n0;Ll7/a;)Landroidx/datastore/core/g;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/datastore/core/s;Lm0/b;Ljava/util/List;Lkotlinx/coroutines/n0;Ll7/a;)Landroidx/datastore/core/g;
    .locals 7

    const-string v0, "serializer"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "migrations"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "produceFile"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroidx/datastore/core/FileStorage;

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v3, 0x0

    move-object v1, v0

    move-object v2, p1

    move-object v4, p5

    invoke-direct/range {v1 .. v6}, Landroidx/datastore/core/FileStorage;-><init>(Landroidx/datastore/core/s;Ll7/l;Ll7/a;ILkotlin/jvm/internal/i;)V

    invoke-virtual {p0, v0, p2, p3, p4}, Landroidx/datastore/core/h;->b(Landroidx/datastore/core/u;Lm0/b;Ljava/util/List;Lkotlinx/coroutines/n0;)Landroidx/datastore/core/g;

    move-result-object p1

    return-object p1
.end method

.method public final b(Landroidx/datastore/core/u;Lm0/b;Ljava/util/List;Lkotlinx/coroutines/n0;)Landroidx/datastore/core/g;
    .locals 1

    .prologue
    const-string v0, "storage"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "migrations"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "scope"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p2, Lm0/a;

    invoke-direct {p2}, Lm0/a;-><init>()V

    :goto_0
    sget-object v0, Landroidx/datastore/core/DataMigrationInitializer;->a:Landroidx/datastore/core/DataMigrationInitializer$Companion;

    invoke-virtual {v0, p3}, Landroidx/datastore/core/DataMigrationInitializer$Companion;->b(Ljava/util/List;)Ll7/p;

    move-result-object p3

    invoke-static {p3}, La7/r;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    new-instance v0, Landroidx/datastore/core/DataStoreImpl;

    invoke-direct {v0, p1, p3, p2, p4}, Landroidx/datastore/core/DataStoreImpl;-><init>(Landroidx/datastore/core/u;Ljava/util/List;Landroidx/datastore/core/d;Lkotlinx/coroutines/n0;)V

    return-object v0
.end method
