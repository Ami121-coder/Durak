.class public Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;
.super Lcom/badlogic/gdx/maps/MapLayer;
.source "SourceFile"


# instance fields
.field private region:Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

.field private repeatX:Z

.field private repeatY:Z

.field private supportsTransparency:Z

.field private x:F

.field private y:F


# direct methods
.method public constructor <init>(Lcom/badlogic/gdx/graphics/g2d/TextureRegion;FFZZ)V
    .locals 0

    invoke-direct {p0}, Lcom/badlogic/gdx/maps/MapLayer;-><init>()V

    iput-object p1, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->region:Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

    iput p2, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->x:F

    iput p3, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->y:F

    iput-boolean p4, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->repeatX:Z

    iput-boolean p5, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->repeatY:Z

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->checkTransparencySupport(Lcom/badlogic/gdx/graphics/g2d/TextureRegion;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->supportsTransparency:Z

    return-void
.end method

.method private checkTransparencySupport(Lcom/badlogic/gdx/graphics/g2d/TextureRegion;)Z
    .locals 0

    .prologue
    invoke-virtual {p1}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object p1

    invoke-virtual {p1}, Lcom/badlogic/gdx/graphics/Texture;->getTextureData()Lcom/badlogic/gdx/graphics/TextureData;

    move-result-object p1

    invoke-interface {p1}, Lcom/badlogic/gdx/graphics/TextureData;->getFormat()Lcom/badlogic/gdx/graphics/Pixmap$Format;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->formatHasAlpha(Lcom/badlogic/gdx/graphics/Pixmap$Format;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private formatHasAlpha(Lcom/badlogic/gdx/graphics/Pixmap$Format;)Z
    .locals 2

    .prologue
    sget-object v0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer$1;->$SwitchMap$com$badlogic$gdx$graphics$Pixmap$Format:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v0, p1

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    const/4 v1, 0x2

    if-eq p1, v1, :cond_0

    const/4 v1, 0x3

    if-eq p1, v1, :cond_0

    const/4 v1, 0x4

    if-eq p1, v1, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    return v0
.end method


# virtual methods
.method public getTextureRegion()Lcom/badlogic/gdx/graphics/g2d/TextureRegion;
    .locals 1

    iget-object v0, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->region:Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

    return-object v0
.end method

.method public getX()F
    .locals 1

    iget v0, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->x:F

    return v0
.end method

.method public getY()F
    .locals 1

    iget v0, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->y:F

    return v0
.end method

.method public isRepeatX()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->repeatX:Z

    return v0
.end method

.method public isRepeatY()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->repeatY:Z

    return v0
.end method

.method public setRepeatX(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->repeatX:Z

    return-void
.end method

.method public setRepeatY(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->repeatY:Z

    return-void
.end method

.method public setTextureRegion(Lcom/badlogic/gdx/graphics/g2d/TextureRegion;)V
    .locals 0

    iput-object p1, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->region:Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

    return-void
.end method

.method public setX(F)V
    .locals 0

    iput p1, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->x:F

    return-void
.end method

.method public setY(F)V
    .locals 0

    iput p1, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->y:F

    return-void
.end method

.method public supportsTransparency()Z
    .locals 1

    iget-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->supportsTransparency:Z

    return v0
.end method
