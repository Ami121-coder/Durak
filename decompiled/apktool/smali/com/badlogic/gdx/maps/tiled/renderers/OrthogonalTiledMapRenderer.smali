.class public Lcom/badlogic/gdx/maps/tiled/renderers/OrthogonalTiledMapRenderer;
.super Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;F)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;F)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;FLcom/badlogic/gdx/graphics/g2d/Batch;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;FLcom/badlogic/gdx/graphics/g2d/Batch;)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;Lcom/badlogic/gdx/graphics/g2d/Batch;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;Lcom/badlogic/gdx/graphics/g2d/Batch;)V

    return-void
.end method


# virtual methods
.method public renderTileLayer(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;)V
    .locals 31

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-interface {v2}, Lcom/badlogic/gdx/graphics/g2d/Batch;->getColor()Lcom/badlogic/gdx/graphics/Color;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->getTileLayerColor(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;Lcom/badlogic/gdx/graphics/Color;)F

    move-result v2

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getWidth()I

    move-result v3

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getHeight()I

    move-result v4

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileWidth()I

    move-result v5

    int-to-float v5, v5

    iget v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v5, v6

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileHeight()I

    move-result v6

    int-to-float v6, v6

    iget v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v6, v7

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getRenderOffsetX()F

    move-result v7

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v7, v8

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v8, v8, Lcom/badlogic/gdx/math/Rectangle;->x:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxX()F

    move-result v9

    const/high16 v10, 0x3f800000    # 1.0f

    sub-float/2addr v9, v10

    mul-float/2addr v8, v9

    sub-float/2addr v7, v8

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getRenderOffsetY()F

    move-result v8

    neg-float v8, v8

    iget v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v8, v9

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v9, v9, Lcom/badlogic/gdx/math/Rectangle;->y:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxY()F

    move-result v11

    sub-float/2addr v11, v10

    mul-float/2addr v9, v11

    sub-float/2addr v8, v9

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v9, v9, Lcom/badlogic/gdx/math/Rectangle;->x:F

    sub-float/2addr v9, v7

    div-float/2addr v9, v5

    float-to-int v9, v9

    const/4 v10, 0x0

    invoke-static {v10, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    iget-object v11, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v12, v11, Lcom/badlogic/gdx/math/Rectangle;->x:F

    iget v11, v11, Lcom/badlogic/gdx/math/Rectangle;->width:F

    add-float/2addr v12, v11

    add-float/2addr v12, v5

    sub-float/2addr v12, v7

    div-float/2addr v12, v5

    float-to-int v11, v12

    invoke-static {v3, v11}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget-object v11, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v11, v11, Lcom/badlogic/gdx/math/Rectangle;->y:F

    sub-float/2addr v11, v8

    div-float/2addr v11, v6

    float-to-int v11, v11

    invoke-static {v10, v11}, Ljava/lang/Math;->max(II)I

    move-result v11

    iget-object v12, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v13, v12, Lcom/badlogic/gdx/math/Rectangle;->y:F

    iget v12, v12, Lcom/badlogic/gdx/math/Rectangle;->height:F

    add-float/2addr v13, v12

    add-float/2addr v13, v6

    sub-float/2addr v13, v8

    div-float/2addr v13, v6

    float-to-int v12, v13

    invoke-static {v4, v12}, Ljava/lang/Math;->min(II)I

    move-result v4

    int-to-float v12, v4

    mul-float/2addr v12, v6

    add-float/2addr v12, v8

    int-to-float v8, v9

    mul-float/2addr v8, v5

    add-float/2addr v8, v7

    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->vertices:[F

    :goto_0
    if-lt v4, v11, :cond_9

    move v14, v8

    move v13, v9

    :goto_1
    if-ge v13, v3, :cond_8

    invoke-virtual {v1, v13, v4}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getCell(II)Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;

    move-result-object v15

    if-nez v15, :cond_0

    add-float/2addr v14, v5

    move/from16 v16, v3

    move/from16 v22, v8

    move/from16 v26, v9

    move v9, v10

    goto/16 :goto_4

    :cond_0
    invoke-virtual {v15}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getTile()Lcom/badlogic/gdx/maps/tiled/TiledMapTile;

    move-result-object v16

    if-eqz v16, :cond_7

    invoke-virtual {v15}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getFlipHorizontally()Z

    move-result v17

    invoke-virtual {v15}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getFlipVertically()Z

    move-result v18

    invoke-virtual {v15}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getRotation()I

    move-result v15

    invoke-interface/range {v16 .. v16}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getTextureRegion()Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

    move-result-object v19

    invoke-interface/range {v16 .. v16}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getOffsetX()F

    move-result v20

    iget v10, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float v20, v20, v10

    add-float v20, v14, v20

    invoke-interface/range {v16 .. v16}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getOffsetY()F

    move-result v10

    iget v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v10, v1

    add-float/2addr v10, v12

    invoke-virtual/range {v19 .. v19}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionWidth()I

    move-result v1

    int-to-float v1, v1

    move/from16 v16, v3

    iget v3, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v1, v3

    add-float v1, v20, v1

    invoke-virtual/range {v19 .. v19}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionHeight()I

    move-result v3

    int-to-float v3, v3

    move/from16 v22, v8

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v3, v8

    add-float/2addr v3, v10

    invoke-virtual/range {v19 .. v19}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU()F

    move-result v8

    invoke-virtual/range {v19 .. v19}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV2()F

    move-result v23

    invoke-virtual/range {v19 .. v19}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU2()F

    move-result v24

    invoke-virtual/range {v19 .. v19}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV()F

    move-result v25

    const/16 v21, 0x0

    aput v20, v7, v21

    move/from16 v26, v9

    const/4 v9, 0x1

    aput v10, v7, v9

    const/4 v9, 0x2

    aput v2, v7, v9

    const/4 v9, 0x3

    aput v8, v7, v9

    const/16 v27, 0x4

    aput v23, v7, v27

    const/16 v28, 0x5

    aput v20, v7, v28

    const/16 v20, 0x6

    aput v3, v7, v20

    const/16 v20, 0x7

    aput v2, v7, v20

    const/16 v20, 0x8

    aput v8, v7, v20

    const/16 v28, 0x9

    aput v25, v7, v28

    const/16 v29, 0xa

    aput v1, v7, v29

    const/16 v29, 0xb

    aput v3, v7, v29

    const/16 v3, 0xc

    aput v2, v7, v3

    const/16 v3, 0xd

    aput v24, v7, v3

    const/16 v29, 0xe

    aput v25, v7, v29

    const/16 v30, 0xf

    aput v1, v7, v30

    const/16 v1, 0x10

    aput v10, v7, v1

    const/16 v1, 0x11

    aput v2, v7, v1

    const/16 v1, 0x12

    aput v24, v7, v1

    const/16 v10, 0x13

    aput v23, v7, v10

    if-eqz v17, :cond_1

    aput v24, v7, v9

    aput v8, v7, v3

    aput v24, v7, v20

    aput v8, v7, v1

    :cond_1
    if-eqz v18, :cond_2

    aput v25, v7, v27

    aput v23, v7, v29

    aput v23, v7, v28

    aput v25, v7, v10

    :cond_2
    if-eqz v15, :cond_6

    const/4 v8, 0x1

    if-eq v15, v8, :cond_5

    const/4 v8, 0x2

    if-eq v15, v8, :cond_4

    if-eq v15, v9, :cond_3

    goto :goto_2

    :cond_3
    aget v8, v7, v27

    aget v15, v7, v10

    aput v15, v7, v27

    aget v15, v7, v29

    aput v15, v7, v10

    aget v10, v7, v28

    aput v10, v7, v29

    aput v8, v7, v28

    aget v8, v7, v9

    aget v10, v7, v1

    aput v10, v7, v9

    aget v9, v7, v3

    aput v9, v7, v1

    aget v1, v7, v20

    aput v1, v7, v3

    aput v8, v7, v20

    goto :goto_2

    :cond_4
    aget v8, v7, v9

    aget v15, v7, v3

    aput v15, v7, v9

    aput v8, v7, v3

    aget v3, v7, v20

    aget v8, v7, v1

    aput v8, v7, v20

    aput v3, v7, v1

    aget v1, v7, v27

    aget v3, v7, v29

    aput v3, v7, v27

    aput v1, v7, v29

    aget v1, v7, v28

    aget v3, v7, v10

    aput v3, v7, v28

    aput v1, v7, v10

    goto :goto_2

    :cond_5
    aget v8, v7, v27

    aget v15, v7, v28

    aput v15, v7, v27

    aget v15, v7, v29

    aput v15, v7, v28

    aget v15, v7, v10

    aput v15, v7, v29

    aput v8, v7, v10

    aget v8, v7, v9

    aget v10, v7, v20

    aput v10, v7, v9

    aget v9, v7, v3

    aput v9, v7, v20

    aget v9, v7, v1

    aput v9, v7, v3

    aput v8, v7, v1

    :cond_6
    :goto_2
    iget-object v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-virtual/range {v19 .. v19}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object v3

    const/16 v8, 0x14

    const/4 v9, 0x0

    invoke-interface {v1, v3, v7, v9, v8}, Lcom/badlogic/gdx/graphics/g2d/Batch;->draw(Lcom/badlogic/gdx/graphics/Texture;[FII)V

    goto :goto_3

    :cond_7
    move/from16 v16, v3

    move/from16 v22, v8

    move/from16 v26, v9

    move v9, v10

    :goto_3
    add-float/2addr v14, v5

    :goto_4
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v1, p1

    move v10, v9

    move/from16 v3, v16

    move/from16 v8, v22

    move/from16 v9, v26

    goto/16 :goto_1

    :cond_8
    move/from16 v16, v3

    move/from16 v22, v8

    move/from16 v26, v9

    move v9, v10

    sub-float/2addr v12, v6

    add-int/lit8 v4, v4, -0x1

    move-object/from16 v1, p1

    move/from16 v9, v26

    goto/16 :goto_0

    :cond_9
    return-void
.end method
