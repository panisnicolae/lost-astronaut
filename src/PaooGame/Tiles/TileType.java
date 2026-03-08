package PaooGame.Tiles;

import PaooGame.Graphics.Assets;

import java.awt.image.BufferedImage;

public enum TileType {
    grass(false, Assets.grass),
    soil(false,Assets.soil),
    water(true, Assets.water),
    treeTop(true, Assets.treeTop),
    treeBottom(true, Assets.treeBottom),
    mountain(true,Assets.mountain),
    bush(true,Assets.bushS),
    layTree(true,Assets.layTree),
    mushrooms(false, Assets.mushrooms),
    mushroom(false, Assets.mushroom),
    stone(true, Assets.stone),
    soilGrass0(false,Assets.soilGrass0),
    soilGrass1(false,Assets.soilGrass1),
    soilGrass2(false,Assets.soilGrass2),
    soilGrass3(false,Assets.soilGrass3),
    soilGrass4(false,Assets.soilGrass4),
    soilGrass5(false,Assets.soilGrass5),
    soilGrass6(false,Assets.soilGrass6),
    soilGrass7(false,Assets.soilGrass7),
    soilGrass8(false,Assets.soilGrass8),
    soilGrass9(false,Assets.soilGrass9),
    soilGrass10(false,Assets.soilGrass10),
    soilGrass11(false,Assets.soilGrass11),

    /// pestera
    caveFloor(false, Assets.caveFloor),
    caveLeftWall(true,Assets.caveLeftWall),
    cornerRightTop1(true,Assets.cornerRightTop1),
    cornerRightTop2(true,Assets.cornerRightTop2),
    cornerRightTop3(true,Assets.cornerRightTop3),
    caveTopWall1(true,Assets.caveTopWall1),
    caveTopWall2(true,Assets.caveTopWall2),
    caveTopWall3(true,Assets.caveTopWall3),
    cornerRightBottom(true,Assets.cornerRightBottom),
    caveBottomWall(true,Assets.caveBottomWall),
    cornerLeftBottom(true,Assets.cornerLeftBottom),
    caveRightWall(true,Assets.caveRightWall),
    cornerLeftTop1(true,Assets.cornerLeftTop1),
    cornerLeftTop2(true,Assets.cornerLeftTop2),
    cornerLeftTop3(true,Assets.cornerLeftTop3),
    lava(false,Assets.lava),
    lavaEdge1(false,true,Assets.lavaEdge1),
    lavaEdge2(false,true,Assets.lavaEdge2),
    lavaEdge3(false,true,Assets.lavaEdge3),
    lavaEdge4(false,true,Assets.lavaEdge4),
    lavaEdge5(false,true,Assets.lavaEdge5),
    lavaEdge6(false,true,Assets.lavaEdge6),
    lavaEdge7(false,true,Assets.lavaEdge7),
    lavaEdge8(false,true,Assets.lavaEdge8),
    lavaCorner1(false,true,Assets.lavaCorner1),
    lavaCorner2(false,true,Assets.lavaCorner2),
    lavaCorner3(false,true,Assets.lavaCorner3),
    lavaCorner4(false,true,Assets.lavaCorner4),
    leftWall1(true,Assets.leftWall1),
    leftWall2(true,Assets.leftWall2),
    leftWall3(true,Assets.leftWall3),
    rightWall1(true,Assets.rightWall1),
    rightWall2(true,Assets.rightWall2),
    rightWall3(true,Assets.rightWall3),
    topWall1(true,Assets.topWall1),
    topWall2(true,Assets.topWall2),
    caveRock(false,Assets.caveRock),
    caveTop(true,false,Assets.caveTop),

    /// plaja
    nisipWall1(false,Assets.nisipWall1),
    nisipWall2(false,Assets.nisipWall2),
    nisipWall3(false,Assets.nisipWall3),
    piatraCapat(true,Assets.piatraCapat),
    albastru(false,Assets.albastru),
    apa(false,Assets.apa),
    galben(false,Assets.galben),
    rozov(false,Assets.rozov),
    cocos(false,Assets.cocos),
    doubleCocos(false,Assets.doubleCocos),

    pod00(false,Assets.pod00),
    pod01(false,Assets.pod01),
    pod02(false,Assets.pod02),
    pod03(false,Assets.pod03),
    pod10(false,Assets.pod10),
    pod11(false,Assets.pod11),
    pod12(false,Assets.pod12),
    pod13(false,Assets.pod13),
    pod20(false,Assets.pod20),
    pod21(false,Assets.pod21),
    pod22(false,Assets.pod22),
    pod23(false,Assets.pod23),
    pod04(false,Assets.pod04),
    pod14(false,Assets.pod14),
    pod24(false,Assets.pod24),

    palima00(false, Assets.palima00),
    palima01(false, Assets.palima01),
    palima02(false, Assets.palima02),
    palima03(false, Assets.palima03),
    palima04(false, Assets.palima04),

    palima10(false, Assets.palima10),
    palima11(false, Assets.palima11),
    palima12(false, Assets.palima12),
    palima13(false, Assets.palima13),
    palima14(false, Assets.palima14),

    palima20(false, Assets.palima20),
    palima21(false, Assets.palima21),
    palima22(false, Assets.palima22),
    palima23(false, Assets.palima23),
    palima24(false, Assets.palima24),

    palima30(false, Assets.palima30),
    palima31(false, Assets.palima31),
    palima32(false, Assets.palima32),
    palima33(false, Assets.palima33),
    palima34(false, Assets.palima34),

    gaura00(false,true, Assets.gaura00),
    gaura01(false,true, Assets.gaura01),
    gaura02(false,true, Assets.gaura02),
    gaura03(false,true, Assets.gaura03),

    gaura10(false,true, Assets.gaura10),
    gaura11(false,true, Assets.gaura11),
    gaura13(false,true, Assets.gaura13),

    gaura20(false,true, Assets.gaura20),
    gaura21(false,true, Assets.gaura21),
    gaura22(false,true, Assets.gaura22),
    gaura23(false,true, Assets.gaura23),

    piesa1(false,false,Assets.piesa1),
    piesa2(false,false,Assets.piesa2),
    piesa3(false,false,Assets.piesa3);




    public final boolean solid;
    public final boolean dangerous;
    private final BufferedImage image;


    TileType(boolean solid, BufferedImage image) {
        this(solid, false, image);
    }

    TileType(boolean solid, boolean dangerous, BufferedImage image) {
        this.solid = solid;
        this.dangerous = dangerous;
        this.image = image;
    }

    public BufferedImage getImage() {
        return image;
    }
}
