package com.miquelvv.rummikub.ui;

import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;

import com.miquelvv.rummikub.core.Stone;
import javafx.scene.effect.Light;
import javafx.scene.effect.Lighting;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.DataFormat;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.paint.Color;

/**
 * TileView is child class of ImageView that contains methods for highlighting
 * itself.
 */
class StoneView extends ImageView {

    public static double baseWidth = 60;
    public static double baseHeight = 86;
    private boolean selected;
    private Stone stone;

    public StoneView(Stone stone) {
        super();
        this.stone = stone;
        setImage(getImage(stone));
        selected = false;
        setEvents();
    }

    public void toggleSelection() {
        selected = !selected;
        if (selected) {
            highlightAsSelected();
        } else {
            unhighlight();
        }
    }

    private void setEvents() {
        this.setOnMouseClicked(e -> {
            this.toggleSelection();
        });

        this.setOnMouseEntered(e -> {
            this.setScaleX(1.1);
            this.setScaleY(1.1);
        });

        this.setOnMouseExited(e -> {
            this.setScaleX(1);
            this.setScaleY(1);
        });

        this.setOnDragDetected(e -> {
            Dragboard db = this.startDragAndDrop(TransferMode.MOVE);
            Map<DataFormat, Object> content = new HashMap<>();
            content.put(DataFormat.IMAGE, this.getImage());
            if (DataFormat.lookupMimeType("steen") == null) {
                new DataFormat("steen");
            }
            content.put(DataFormat.lookupMimeType("steen"), this.stone);
            db.setContent(content);
            e.consume();
        });

        this.setOnDragDone(e -> {
            if (e.getTransferMode() == TransferMode.MOVE) {
                StoneViewContainer parent = (StoneViewContainer) this.getParent();
                parent.removeStoneView(this);
            }
        });

        if (stone.isJoker()) {
            setJokerDragEvents();
        }
    }

    private void setJokerDragEvents() {
        this.setOnDragOver(e -> {
            if (e.getDragboard().hasImage() && (this.getParent() instanceof StoneCollectionView)) {
                e.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                this.setScaleX(1.1);
                this.setScaleY(1.1);
            }
            e.consume();
        });

        this.setOnDragExited(e -> {
            this.setScaleX(1);
            this.setScaleY(1);
        });

        this.setOnDragDropped(e -> {
            Dragboard db = e.getDragboard();
            boolean success = false;
            if (db.hasImage() && (this.getParent() instanceof StoneCollectionView)) {
                StoneView steen = new StoneView((Stone) db.getContent(DataFormat.lookupMimeType("steen")));
                StoneCollectionView parent = (StoneCollectionView) this.getParent();
                parent.swapSteenForJoker(this, steen);
                success = true;
            }
            e.setDropCompleted(success);

            e.consume();
        });
    }

    private Image getImage(Stone steen) {
        String imagePath = getImagePath(steen);
        try {
            return new Image((getClass().getResource(imagePath).toURI().toString()), baseWidth,
                    baseHeight, true, true);
        } catch (URISyntaxException e) {
            e.printStackTrace();
        }
        return null;
    }

    private String getImagePath(Stone steen) {
        // haal het pad naar de steen png op
        String fileName;
        if (steen == null) {
            fileName = "WIT";
        } else if (steen.getValue() != 25) {
            String steenKleur = steen.getColor().name();
            String steenWaarde = String.valueOf(steen.getValue());
            fileName = steenKleur + steenWaarde;
        } else {
            fileName = "JOKER";
        }

        return "/" + fileName + ".png";
    }

    /**
     * Highlights TileView with yellow color.
     */
    public void highlightAsSelected() {
        highlight(Color.YELLOW);
    }

    /**
     * Highlights TileView with red color.
     */
    public void highlightAsFalseSequence() {
        highlight(Color.RED);
    }

    /**
     * Sets effect on TileView.
     *
     * @param color to be set.
     */
    private void highlight(Color color) {
        Lighting lighting = new Lighting();
        lighting.setDiffuseConstant(1.0);
        lighting.setSpecularConstant(0.0);
        lighting.setSpecularExponent(0.0);
        lighting.setSurfaceScale(0.0);
        lighting.setLight(new Light.Distant(45, 45, color));
        this.setEffect(lighting);
    }

    /**
     * Removes effect from TileView.
     */
    void unhighlight() {
        this.setEffect(null);
    }

    public Stone getStone() {
        return this.stone;
    }
}
