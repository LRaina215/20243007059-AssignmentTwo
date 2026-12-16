package com.example.assignmenttwo;

import android.widget.ImageView;

public class Mole {

    private final int index;
    private final ImageView imageView;
    private boolean isVisible;

    public Mole(int index, ImageView imageView) {
        this.index = index;
        this.imageView = imageView;
        setVisible(false);
    }

    public int getIndex() {
        return index;
    }

    public ImageView getImageView() {
        return imageView;
    }

    public boolean isVisible() {
        return isVisible;
    }

    // Keep the hole on screen when the mole disappears.
    public void setVisible(boolean visible) {
        isVisible = visible;
        if (visible) {
            imageView.setImageResource(R.drawable.img_with_mole);
        } else {
            imageView.setImageResource(R.drawable.img_without_mole);
        }
    }
}
