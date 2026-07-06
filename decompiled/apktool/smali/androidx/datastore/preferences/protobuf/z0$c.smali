.class Landroidx/datastore/preferences/protobuf/z0$c;
.super Landroidx/datastore/preferences/protobuf/z0$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/preferences/protobuf/z0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field final synthetic c:Landroidx/datastore/preferences/protobuf/z0;


# direct methods
.method private constructor <init>(Landroidx/datastore/preferences/protobuf/z0;)V
    .locals 1

    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/z0$c;->c:Landroidx/datastore/preferences/protobuf/z0;

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/datastore/preferences/protobuf/z0$f;-><init>(Landroidx/datastore/preferences/protobuf/z0;Landroidx/datastore/preferences/protobuf/z0$a;)V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/datastore/preferences/protobuf/z0;Landroidx/datastore/preferences/protobuf/z0$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/datastore/preferences/protobuf/z0$c;-><init>(Landroidx/datastore/preferences/protobuf/z0;)V

    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 3

    new-instance v0, Landroidx/datastore/preferences/protobuf/z0$b;

    iget-object v1, p0, Landroidx/datastore/preferences/protobuf/z0$c;->c:Landroidx/datastore/preferences/protobuf/z0;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/datastore/preferences/protobuf/z0$b;-><init>(Landroidx/datastore/preferences/protobuf/z0;Landroidx/datastore/preferences/protobuf/z0$a;)V

    return-object v0
.end method
