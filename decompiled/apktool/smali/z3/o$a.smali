.class Lz3/o$a;
.super Lf3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz3/o;-><init>(Landroidx/room/RoomDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Lz3/o;


# direct methods
.method constructor <init>(Lz3/o;Landroidx/room/RoomDatabase;)V
    .locals 0

    iput-object p1, p0, Lz3/o$a;->d:Lz3/o;

    invoke-direct {p0, p2}, Lf3/a;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)"

    return-object v0
.end method

.method public bridge synthetic g(Lj3/f;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Lz3/m;

    invoke-virtual {p0, p1, p2}, Lz3/o$a;->i(Lj3/f;Lz3/m;)V

    return-void
.end method

.method public i(Lj3/f;Lz3/m;)V
    .locals 2

    .prologue
    iget-object v0, p2, Lz3/m;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    invoke-interface {p1, v1}, Lj3/d;->T(I)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v1, v0}, Lj3/d;->F(ILjava/lang/String;)V

    :goto_0
    iget-object p2, p2, Lz3/m;->b:Landroidx/work/d;

    invoke-static {p2}, Landroidx/work/d;->k(Landroidx/work/d;)[B

    move-result-object p2

    const/4 v0, 0x2

    if-nez p2, :cond_1

    invoke-interface {p1, v0}, Lj3/d;->T(I)V

    goto :goto_1

    :cond_1
    invoke-interface {p1, v0, p2}, Lj3/d;->N(I[B)V

    :goto_1
    return-void
.end method
