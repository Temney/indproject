package com.example.indproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import com.example.indproject.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int PRICE_SIZE_SMALL = 390;
    private static final int PRICE_SIZE_MEDIUM = 540;
    private static final int PRICE_SIZE_LARGE = 690;

    private static final int PRICE_CRUST_TRADITIONAL = 0;
    private static final int PRICE_CRUST_THIN = 0;
    private static final int PRICE_CRUST_CHEESE = 110;

    private static final int PRICE_PEPPERONI = 90;
    private static final int PRICE_CHEESE = 80;
    private static final int PRICE_MUSHROOMS = 70;
    private static final int PRICE_OLIVES = 60;
    private static final int PRICE_BACON = 95;
    private static final int PRICE_JALAPENO = 65;

    private static final float ALPHA_INACTIVE = 0.35f;
    private static final float ALPHA_ACTIVE = 1.0f;

    private ActivityMainBinding _binding = null;

    private int selectedSizePrice = PRICE_SIZE_MEDIUM;
    private String selectedSizeLabel;

    private int selectedCrustPrice = PRICE_CRUST_TRADITIONAL;
    private String selectedCrustLabel;

    private boolean isPepperoniSelected = false;
    private boolean isCheeseSelected = false;
    private boolean isMushroomsSelected = false;
    private boolean isOlivesSelected = false;
    private boolean isBaconSelected = false;
    private boolean isJalapenoSelected = false;

    private ActivityMainBinding getBinding() {
        if (_binding == null) {
            throw new IllegalStateException("Binding for ActivityMainBinding must not be null");
        }
        return _binding;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        _binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(getBinding().getRoot());

        selectedSizeLabel = getString(R.string.size_medium);
        selectedCrustLabel = getString(R.string.crust_traditional);

        applyWindowInsets();
        setupListeners();
        resetToDefaults();
    }

    private void applyWindowInsets() {
        ActivityMainBinding binding = getBinding();
        WindowInsetsControllerCompat controller =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        if (controller != null) {
            controller.setAppearanceLightStatusBars(false);
        }

        final int bottomBarInitialPadding = binding.layoutBottomBar.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (view, windowInsets) -> {
            Insets systemBars = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());

            ViewGroup.LayoutParams statusParams = binding.viewStatusBar.getLayoutParams();
            statusParams.height = systemBars.top;
            binding.viewStatusBar.setLayoutParams(statusParams);

            binding.layoutBottomBar.setPadding(
                    binding.layoutBottomBar.getPaddingLeft(),
                    binding.layoutBottomBar.getPaddingTop(),
                    binding.layoutBottomBar.getPaddingRight(),
                    bottomBarInitialPadding + systemBars.bottom
            );

            return windowInsets;
        });
    }

    private void setupListeners() {
        ActivityMainBinding binding = getBinding();

        binding.btnCloseApp.setOnClickListener(view -> finishAffinity());

        binding.btnAuthorInfo.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, AuthorActivity.class);
            startActivity(intent);
        });

        binding.layoutSizeSmall.setOnClickListener(view -> selectSize(
                PRICE_SIZE_SMALL,
                getString(R.string.size_small),
                binding.layoutSizeSmall,
                binding.tvSizeBadgeSmall,
                binding.tvSizeLabelSmall,
                binding.tvSizePriceSmall
        ));

        binding.layoutSizeMedium.setOnClickListener(view -> selectSize(
                PRICE_SIZE_MEDIUM,
                getString(R.string.size_medium),
                binding.layoutSizeMedium,
                binding.tvSizeBadgeMedium,
                binding.tvSizeLabelMedium,
                binding.tvSizePriceMedium
        ));

        binding.layoutSizeLarge.setOnClickListener(view -> selectSize(
                PRICE_SIZE_LARGE,
                getString(R.string.size_large),
                binding.layoutSizeLarge,
                binding.tvSizeBadgeLarge,
                binding.tvSizeLabelLarge,
                binding.tvSizePriceLarge
        ));

        binding.layoutCrustTraditional.setOnClickListener(view -> selectCrust(
                PRICE_CRUST_TRADITIONAL,
                getString(R.string.crust_traditional),
                binding.layoutCrustTraditional,
                binding.tvCrustTraditional,
                binding.tvCrustTraditionalPrice
        ));

        binding.layoutCrustThin.setOnClickListener(view -> selectCrust(
                PRICE_CRUST_THIN,
                getString(R.string.crust_thin),
                binding.layoutCrustThin,
                binding.tvCrustThin,
                binding.tvCrustThinPrice
        ));

        binding.layoutCrustCheese.setOnClickListener(view -> selectCrust(
                PRICE_CRUST_CHEESE,
                getString(R.string.crust_cheese),
                binding.layoutCrustCheese,
                binding.tvCrustCheese,
                binding.tvCrustCheesePrice
        ));

        binding.layoutToppingPepperoni.setOnClickListener(view -> {
            isPepperoniSelected = !isPepperoniSelected;
            updateToppingState(
                    isPepperoniSelected,
                    binding.layoutToppingPepperoni,
                    binding.ivToppingPepperoni,
                    binding.tvToppingPepperoni,
                    binding.tvToppingPepperoniPrice
            );
            updateTotalPrice();
        });

        binding.layoutToppingCheese.setOnClickListener(view -> {
            isCheeseSelected = !isCheeseSelected;
            updateToppingState(
                    isCheeseSelected,
                    binding.layoutToppingCheese,
                    binding.ivToppingCheese,
                    binding.tvToppingCheese,
                    binding.tvToppingCheesePrice
            );
            updateTotalPrice();
        });

        binding.layoutToppingMushrooms.setOnClickListener(view -> {
            isMushroomsSelected = !isMushroomsSelected;
            updateToppingState(
                    isMushroomsSelected,
                    binding.layoutToppingMushrooms,
                    binding.ivToppingMushrooms,
                    binding.tvToppingMushrooms,
                    binding.tvToppingMushroomsPrice
            );
            updateTotalPrice();
        });

        binding.layoutToppingOlives.setOnClickListener(view -> {
            isOlivesSelected = !isOlivesSelected;
            updateToppingState(
                    isOlivesSelected,
                    binding.layoutToppingOlives,
                    binding.ivToppingOlives,
                    binding.tvToppingOlives,
                    binding.tvToppingOlivesPrice
            );
            updateTotalPrice();
        });

        binding.layoutToppingBacon.setOnClickListener(view -> {
            isBaconSelected = !isBaconSelected;
            updateToppingState(
                    isBaconSelected,
                    binding.layoutToppingBacon,
                    binding.ivToppingBacon,
                    binding.tvToppingBacon,
                    binding.tvToppingBaconPrice
            );
            updateTotalPrice();
        });

        binding.layoutToppingJalapeno.setOnClickListener(view -> {
            isJalapenoSelected = !isJalapenoSelected;
            updateToppingState(
                    isJalapenoSelected,
                    binding.layoutToppingJalapeno,
                    binding.ivToppingJalapeno,
                    binding.tvToppingJalapeno,
                    binding.tvToppingJalapenoPrice
            );
            updateTotalPrice();
        });

        binding.btnOrder.setOnClickListener(view -> showOrderConfirmation());

        binding.btnNewOrder.setOnClickListener(view -> resetToDefaults());
    }

    private void selectSize(
            int price,
            String label,
            LinearLayout activeContainer,
            TextView activeBadge,
            TextView activeLabel,
            TextView activePrice
    ) {
        ActivityMainBinding binding = getBinding();
        selectedSizePrice = price;
        selectedSizeLabel = label;

        markSizeNeutral(binding.layoutSizeSmall, binding.tvSizeBadgeSmall, binding.tvSizeLabelSmall, binding.tvSizePriceSmall);
        markSizeNeutral(binding.layoutSizeMedium, binding.tvSizeBadgeMedium, binding.tvSizeLabelMedium, binding.tvSizePriceMedium);
        markSizeNeutral(binding.layoutSizeLarge, binding.tvSizeBadgeLarge, binding.tvSizeLabelLarge, binding.tvSizePriceLarge);

        activeContainer.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_containers_selected));
        activeBadge.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_badge_selected));
        activeBadge.setTextColor(ContextCompat.getColor(this, R.color.white));
        activeLabel.setTextColor(ContextCompat.getColor(this, R.color.pizzaPrimaryDark));
        activePrice.setTextColor(ContextCompat.getColor(this, R.color.pizzaPrimary));

        hideOrderConfirmationIfVisible();
        updateTotalPrice();
    }

    private void markSizeNeutral(
            LinearLayout container,
            TextView badge,
            TextView label,
            TextView price
    ) {
        container.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_containers));
        badge.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_badge));
        badge.setTextColor(ContextCompat.getColor(this, R.color.textSecondary));
        label.setTextColor(ContextCompat.getColor(this, R.color.textPrimary));
        price.setTextColor(ContextCompat.getColor(this, R.color.textSecondary));
    }

    private void selectCrust(
            int price,
            String label,
            LinearLayout activeContainer,
            TextView activeTitle,
            TextView activePrice
    ) {
        ActivityMainBinding binding = getBinding();
        selectedCrustPrice = price;
        selectedCrustLabel = label;

        markCrustNeutral(binding.layoutCrustTraditional, binding.tvCrustTraditional, binding.tvCrustTraditionalPrice);
        markCrustNeutral(binding.layoutCrustThin, binding.tvCrustThin, binding.tvCrustThinPrice);
        markCrustNeutral(binding.layoutCrustCheese, binding.tvCrustCheese, binding.tvCrustCheesePrice);

        activeContainer.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_containers_selected));
        activeTitle.setTextColor(ContextCompat.getColor(this, R.color.pizzaPrimaryDark));
        activePrice.setTextColor(ContextCompat.getColor(this, R.color.pizzaPrimary));

        hideOrderConfirmationIfVisible();
        updateTotalPrice();
    }

    private void markCrustNeutral(
            LinearLayout container,
            TextView title,
            TextView price
    ) {
        container.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_containers));
        title.setTextColor(ContextCompat.getColor(this, R.color.textPrimary));
        price.setTextColor(ContextCompat.getColor(this, R.color.textSecondary));
    }

    private void updateToppingState(
            boolean isSelected,
            LinearLayout container,
            ImageView iconView,
            TextView titleView,
            TextView priceView
    ) {
        if (isSelected) {
            container.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_containers_selected));
            iconView.setAlpha(ALPHA_ACTIVE);
            titleView.setTextColor(ContextCompat.getColor(this, R.color.pizzaPrimaryDark));
            priceView.setTextColor(ContextCompat.getColor(this, R.color.pizzaPrimary));
        } else {
            container.setBackground(ContextCompat.getDrawable(this, R.drawable.shape_rounded_containers));
            iconView.setAlpha(ALPHA_INACTIVE);
            titleView.setTextColor(ContextCompat.getColor(this, R.color.textPrimary));
            priceView.setTextColor(ContextCompat.getColor(this, R.color.textSecondary));
        }
        hideOrderConfirmationIfVisible();
    }

    private int calculateTotalPrice() {
        int total = selectedSizePrice + selectedCrustPrice;
        if (isPepperoniSelected) total += PRICE_PEPPERONI;
        if (isCheeseSelected) total += PRICE_CHEESE;
        if (isMushroomsSelected) total += PRICE_MUSHROOMS;
        if (isOlivesSelected) total += PRICE_OLIVES;
        if (isBaconSelected) total += PRICE_BACON;
        if (isJalapenoSelected) total += PRICE_JALAPENO;
        return total;
    }

    private void updateTotalPrice() {
        ActivityMainBinding binding = getBinding();
        int totalPrice = calculateTotalPrice();

        List<String> activeToppings = new ArrayList<>();
        if (isPepperoniSelected) activeToppings.add(getString(R.string.topping_pepperoni));
        if (isCheeseSelected) activeToppings.add(getString(R.string.topping_cheese));
        if (isMushroomsSelected) activeToppings.add(getString(R.string.topping_mushrooms));
        if (isOlivesSelected) activeToppings.add(getString(R.string.topping_olives));
        if (isBaconSelected) activeToppings.add(getString(R.string.topping_bacon));
        if (isJalapenoSelected) activeToppings.add(getString(R.string.topping_jalapeno));

        String toppingsSummary = activeToppings.isEmpty()
                ? getString(R.string.summary_no_toppings)
                : String.join(", ", activeToppings);

        binding.tvOrderSummary.setText(
                getString(R.string.order_summary_format, selectedSizeLabel, selectedCrustLabel, toppingsSummary)
        );
        binding.tvTotalPrice.setText(getString(R.string.price_format, totalPrice));
    }

    private void showOrderConfirmation() {
        ActivityMainBinding binding = getBinding();
        int totalPrice = calculateTotalPrice();

        binding.btnOrder.setVisibility(View.GONE);
        binding.tvOrderResultMessage.setText(getString(R.string.order_confirmed_format, totalPrice));
        binding.layoutOrderResult.setVisibility(View.VISIBLE);
    }

    private void hideOrderConfirmationIfVisible() {
        ActivityMainBinding binding = getBinding();
        if (binding.layoutOrderResult.getVisibility() == View.VISIBLE) {
            binding.layoutOrderResult.setVisibility(View.GONE);
            binding.btnOrder.setVisibility(View.VISIBLE);
        }
    }

    private void resetToDefaults() {
        ActivityMainBinding binding = getBinding();

        isPepperoniSelected = false;
        isCheeseSelected = false;
        isMushroomsSelected = false;
        isOlivesSelected = false;
        isBaconSelected = false;
        isJalapenoSelected = false;

        updateToppingState(false, binding.layoutToppingPepperoni, binding.ivToppingPepperoni, binding.tvToppingPepperoni, binding.tvToppingPepperoniPrice);
        updateToppingState(false, binding.layoutToppingCheese, binding.ivToppingCheese, binding.tvToppingCheese, binding.tvToppingCheesePrice);
        updateToppingState(false, binding.layoutToppingMushrooms, binding.ivToppingMushrooms, binding.tvToppingMushrooms, binding.tvToppingMushroomsPrice);
        updateToppingState(false, binding.layoutToppingOlives, binding.ivToppingOlives, binding.tvToppingOlives, binding.tvToppingOlivesPrice);
        updateToppingState(false, binding.layoutToppingBacon, binding.ivToppingBacon, binding.tvToppingBacon, binding.tvToppingBaconPrice);
        updateToppingState(false, binding.layoutToppingJalapeno, binding.ivToppingJalapeno, binding.tvToppingJalapeno, binding.tvToppingJalapenoPrice);

        selectSize(
                PRICE_SIZE_MEDIUM,
                getString(R.string.size_medium),
                binding.layoutSizeMedium,
                binding.tvSizeBadgeMedium,
                binding.tvSizeLabelMedium,
                binding.tvSizePriceMedium
        );

        selectCrust(
                PRICE_CRUST_TRADITIONAL,
                getString(R.string.crust_traditional),
                binding.layoutCrustTraditional,
                binding.tvCrustTraditional,
                binding.tvCrustTraditionalPrice
        );

        binding.layoutOrderResult.setVisibility(View.GONE);
        binding.btnOrder.setVisibility(View.VISIBLE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        _binding = null;
    }
}