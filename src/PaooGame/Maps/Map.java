package PaooGame.Maps;
import PaooGame.RefLinks;
import PaooGame.Tiles.Tile;

import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Map {
    private RefLinks refLink;
    private int width;
    private int height;
    public int [][][] tiles;
    public static final int NUM_LAYERS = 2;

    public Map(RefLinks refLink)
    {
        this.refLink = refLink;
    }
    public int getTileWidth()
    {
        return Tile.TILE_WIDTH;
    }
    public int getTileHeight()
    {
        return Tile.TILE_HEIGHT;
    }
    public int getWidth() {return width;}

    public int getHeight() {return height;}

    public int[][][] getTiles() {
        return tiles;
    }

    public void Update()
    {

    }

    public void Draw(Graphics g)
    {
        if (tiles == null) {
            System.err.println("Error: Tiles array is uninitialized.");
            return;
        }


        int xStart = Math.max(0, (int)(refLink.GetGame().GetCamera().getXOffset() / Tile.TILE_WIDTH));
        int xEnd = Math.min(width, (int)((refLink.GetGame().GetCamera().getXOffset() + refLink.GetWidth()) / Tile.TILE_WIDTH) + 1);
        int yStart = Math.max(0, (int)(refLink.GetGame().GetCamera().getYOffset() / Tile.TILE_HEIGHT));
        int yEnd = Math.min(height, (int)((refLink.GetGame().GetCamera().getYOffset() + refLink.GetHeight()) / Tile.TILE_HEIGHT) + 1);

        for (int y = yStart; y < yEnd; y++) {
            for (int x = xStart; x < xEnd; x++) {
                for (int layer = 0; layer < NUM_LAYERS; layer++) {

                    int tileId = tiles[layer][y][x];
                    if (tileId == -1) continue;
                    Tile tile = Tile.tiles[tileId];
                    if (tile != null) {
                        tile.Draw(g,
                                (int)(x * Tile.TILE_WIDTH - refLink.GetGame().GetCamera().getXOffset()),
                                (int)(y * Tile.TILE_HEIGHT - refLink.GetGame().GetCamera().getYOffset()));
                    }
                }
            }
        }
    }

    public Tile GetTile(int x, int y)
    {
        if(x<0 || y<0 || x>=width || y>=height)
            return Tile.grassTile;
        Tile t = Tile.tiles[tiles[0][y][x]];
        if(t == null)
        {
            return Tile.grassTile;
        }
        return t;
    }

    public boolean IsSolidTileAt(int x, int y) {
        if (x < 0 || y < 0 || x >= width || y >= height)
            return false; // ← modificare importantă! returnăm false, nu true

        for (int layer = 0; layer < NUM_LAYERS; layer++) {
            int tileId = tiles[layer][y][x];
            if (tileId < 0 || tileId >= Tile.tiles.length) continue;

            Tile tile = Tile.tiles[tileId];
            if (tile != null && tile.IsSolid()) {
                return true;
            }
        }
        return false;
    }

    public void LoadMap(String path)
    {
        try {

            InputStream is = getClass().getResourceAsStream(path);
            if (is == null) {
                throw new IllegalArgumentException("Map file not found: /maps/pestera.txt");
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            List<List<String[]>> layerData = new ArrayList<>();
            for (int i = 0; i < NUM_LAYERS; i++) layerData.add(new ArrayList<>());

            int currentLayer = -1;
            String line;
            width = 0;

            while ((line = br.readLine()) != null) {
                if (line.startsWith("#LAYER")) {
                    currentLayer = Integer.parseInt(line.split("\\s+")[1]);
                    continue;
                }
                if (line.trim().isEmpty() || currentLayer == -1) continue;

                String[] numbers = line.trim().split("\\s+");
                if (width == 0) width = numbers.length;
                if (numbers.length != width) {
                    throw new RuntimeException("Inconsistent row width at layer " + currentLayer + ": expected " + width + ", got " + numbers.length);
                }

                layerData.get(currentLayer).add(numbers);
            }

            br.close();

            height = layerData.get(0).size();
            tiles = new int[NUM_LAYERS][height][width];

            for (int layer = 0; layer < NUM_LAYERS; layer++) {
                List<String[]> rows = layerData.get(layer);
                for (int y = 0; y < rows.size(); y++) {
                    String[] numbers = rows.get(y);
                    for (int x = 0; x < width; x++) {
                        tiles[layer][y][x] = Integer.parseInt(numbers[x]);
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
