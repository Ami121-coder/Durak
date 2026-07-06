.class Lz3/i$a;
.super Lf3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz3/i;-><init>(Landroidx/room/RoomDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Lz3/i;


# direct methods
.method constructor <init>(Lz3/i;Landroidx/room/RoomDatabase;)V
    .locals 0

    iput-object p1, p0, Lz3/i$a;->d:Lz3/i;

    invoke-direct {p0, p2}, Lf3/a;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)"

    return-object v0
.end method

.method public bridge synthetic g(Lj3/f;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Lz3/g;

    invoke-virtual {p0, p1, p2}, Lz3/i$a;->i(Lj3/f;Lz3/g;)V

    return-void
.end method

.method public i(Lj3/f;Lz3/g;)V
    .locals 2

    .prologue
    iget-object v0, p2, Lz3/g;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    invoke-interface {p1, v1}, Lj3/d;->T(I)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v1, v0}, Lj3/d;->F(ILjava/lang/String;)V

    :goto_0
    iget p2, p2, Lz3/g;->b:I

    int-to-long v0, p2

    const/4 p2, 0x2

    invoke-interface {p1, p2, v0, v1}, Lj3/d;->M(IJ)V

    return-void
.end method
