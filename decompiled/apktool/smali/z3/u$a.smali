.class Lz3/u$a;
.super Lf3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz3/u;-><init>(Landroidx/room/RoomDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Lz3/u;


# direct methods
.method constructor <init>(Lz3/u;Landroidx/room/RoomDatabase;)V
    .locals 0

    iput-object p1, p0, Lz3/u$a;->d:Lz3/u;

    invoke-direct {p0, p2}, Lf3/a;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)"

    return-object v0
.end method

.method public bridge synthetic g(Lj3/f;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Lz3/s;

    invoke-virtual {p0, p1, p2}, Lz3/u$a;->i(Lj3/f;Lz3/s;)V

    return-void
.end method

.method public i(Lj3/f;Lz3/s;)V
    .locals 2

    .prologue
    iget-object v0, p2, Lz3/s;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    invoke-interface {p1, v1}, Lj3/d;->T(I)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v1, v0}, Lj3/d;->F(ILjava/lang/String;)V

    :goto_0
    iget-object p2, p2, Lz3/s;->b:Ljava/lang/String;

    const/4 v0, 0x2

    if-nez p2, :cond_1

    invoke-interface {p1, v0}, Lj3/d;->T(I)V

    goto :goto_1

    :cond_1
    invoke-interface {p1, v0, p2}, Lj3/d;->F(ILjava/lang/String;)V

    :goto_1
    return-void
.end method
