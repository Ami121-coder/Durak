.class Lz3/f$a;
.super Lf3/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz3/f;-><init>(Landroidx/room/RoomDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Lz3/f;


# direct methods
.method constructor <init>(Lz3/f;Landroidx/room/RoomDatabase;)V
    .locals 0

    iput-object p1, p0, Lz3/f$a;->d:Lz3/f;

    invoke-direct {p0, p2}, Lf3/a;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"

    return-object v0
.end method

.method public bridge synthetic g(Lj3/f;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, Lz3/d;

    invoke-virtual {p0, p1, p2}, Lz3/f$a;->i(Lj3/f;Lz3/d;)V

    return-void
.end method

.method public i(Lj3/f;Lz3/d;)V
    .locals 3

    .prologue
    iget-object v0, p2, Lz3/d;->a:Ljava/lang/String;

    const/4 v1, 0x1

    if-nez v0, :cond_0

    invoke-interface {p1, v1}, Lj3/d;->T(I)V

    goto :goto_0

    :cond_0
    invoke-interface {p1, v1, v0}, Lj3/d;->F(ILjava/lang/String;)V

    :goto_0
    iget-object p2, p2, Lz3/d;->b:Ljava/lang/Long;

    const/4 v0, 0x2

    if-nez p2, :cond_1

    invoke-interface {p1, v0}, Lj3/d;->T(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-interface {p1, v0, v1, v2}, Lj3/d;->M(IJ)V

    :goto_1
    return-void
.end method
