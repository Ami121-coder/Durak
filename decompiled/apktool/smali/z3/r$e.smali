.class Lz3/r$e;
.super Lf3/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz3/r;-><init>(Landroidx/room/RoomDatabase;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Lz3/r;


# direct methods
.method constructor <init>(Lz3/r;Landroidx/room/RoomDatabase;)V
    .locals 0

    iput-object p1, p0, Lz3/r$e;->d:Lz3/r;

    invoke-direct {p0, p2}, Lf3/d;-><init>(Landroidx/room/RoomDatabase;)V

    return-void
.end method


# virtual methods
.method public d()Ljava/lang/String;
    .locals 1

    const-string v0, "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?"

    return-object v0
.end method
