.class public abstract synthetic Lq3/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a()Landroidx/webkit/ProfileStore;
    .locals 1

    .prologue
    sget-object v0, Lr3/x;->c0:Lr3/a$d;

    invoke-virtual {v0}, Lr3/a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {}, Lr3/p;->a()Landroidx/webkit/ProfileStore;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-static {}, Lr3/x;->a()Ljava/lang/UnsupportedOperationException;

    move-result-object v0

    throw v0
.end method
