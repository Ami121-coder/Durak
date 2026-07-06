.class Lj1/a$a;
.super Lj1/e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj1/a;->z()Lj1/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic g:Lj1/a;


# direct methods
.method constructor <init>(Lj1/a;)V
    .locals 0

    iput-object p1, p0, Lj1/a$a;->g:Lj1/a;

    invoke-direct {p0}, Lj1/e;-><init>()V

    return-void
.end method


# virtual methods
.method public o()V
    .locals 1

    iget-object v0, p0, Lj1/a$a;->g:Lj1/a;

    invoke-static {v0, p0}, Lj1/a;->y(Lj1/a;Ld1/h;)V

    return-void
.end method
