package com.shawn.vacationscheduler;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import android.content.Intent;
import android.widget.Button;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.widget.LinearLayout;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button viewVacationsButton;
    private Button viewVacationReportButton;
    private Button viewExcursionReportButton;
    private ViewPager2 heroViewPager;
    private LinearLayout heroIndicatorLayout;

    private final Handler heroHandler =
            new Handler(Looper.getMainLooper());

    private final Runnable heroRunnable = new Runnable() {
        @Override
        public void run() {

            int nextItem = heroViewPager.getCurrentItem() + 1;

            if (nextItem >= 3) {
                nextItem = 0;
            }

            heroViewPager.setCurrentItem(nextItem, true);

            heroHandler.postDelayed(this, 5000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        viewVacationsButton = findViewById(R.id.viewVacationsButton);
        viewVacationReportButton = findViewById(R.id.viewVacationReportButton);
        viewExcursionReportButton = findViewById(R.id.viewExcursionReportButton);

        heroViewPager = findViewById(R.id.heroViewPager);

        heroIndicatorLayout = findViewById(R.id.heroIndicatorLayout);

        int[] heroImages = {
                R.drawable.hero_santorini,
                R.drawable.hero_beach,
                R.drawable.hero_machu_picchu
        };

        HeroCarouselAdapter heroCarouselAdapter =
                new HeroCarouselAdapter(heroImages);

        heroViewPager.setAdapter(heroCarouselAdapter);

        setupHeroIndicators(heroImages.length);

        heroViewPager.registerOnPageChangeCallback(
                new ViewPager2.OnPageChangeCallback() {
                    @Override
                    public void onPageSelected(int position) {
                        super.onPageSelected(position);
                        updateHeroIndicators(position);
                    }
                }
        );

        viewVacationsButton.setOnClickListener(v -> {
            Intent intent =
                    new Intent(MainActivity.this, VacationListActivity.class);
            startActivity(intent);
        });

        viewVacationReportButton.setOnClickListener(v -> {
            Intent intent =
                    new Intent(MainActivity.this, VacationReportActivity.class);
            startActivity(intent);
        });

        viewExcursionReportButton.setOnClickListener(v -> {
            Intent intent =
                    new Intent(MainActivity.this, ExcursionReportActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        heroHandler.removeCallbacks(heroRunnable);
        heroHandler.postDelayed(heroRunnable, 5000);
    }

    @Override
    protected void onPause() {
        super.onPause();

        heroHandler.removeCallbacks(heroRunnable);
    }

    private void setupHeroIndicators(int count) {

        for (int i = 0; i < count; i++) {

            View indicator = new View(this);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(10, 10);

            params.setMargins(6, 0, 6, 0);
            indicator.setLayoutParams(params);

            heroIndicatorLayout.addView(indicator);
        }

        updateHeroIndicators(0);
    }

    private void updateHeroIndicators(int selectedPosition) {

        for (int i = 0; i < heroIndicatorLayout.getChildCount(); i++) {

            View indicator = heroIndicatorLayout.getChildAt(i);

            GradientDrawable dot = new GradientDrawable();
            dot.setShape(GradientDrawable.OVAL);

            if (i == selectedPosition) {
                dot.setColor(Color.parseColor("#2878E3"));
            } else {
                dot.setColor(Color.parseColor("#D0D5DD"));
            }

            indicator.setBackground(dot);
        }
    }
}