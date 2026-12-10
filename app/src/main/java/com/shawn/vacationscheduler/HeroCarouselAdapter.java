package com.shawn.vacationscheduler;

import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class HeroCarouselAdapter
        extends RecyclerView.Adapter<HeroCarouselAdapter.HeroViewHolder> {

    private final int[] heroImages;

    public HeroCarouselAdapter(int[] heroImages) {
        this.heroImages = heroImages;
    }

    @NonNull
    @Override
    public HeroViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        ImageView imageView = new ImageView(parent.getContext());

        imageView.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));

        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        return new HeroViewHolder(imageView);
    }

    @Override
    public void onBindViewHolder(
            @NonNull HeroViewHolder holder,
            int position) {

        holder.imageView.setImageResource(heroImages[position]);
    }

    @Override
    public int getItemCount() {
        return heroImages.length;
    }

    static class HeroViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;

        public HeroViewHolder(@NonNull ImageView imageView) {
            super(imageView);
            this.imageView = imageView;
        }
    }
}