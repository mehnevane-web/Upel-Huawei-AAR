package com.upel.huawei_iap;

import android.app.Activity;

import androidx.annotation.NonNull;

import org.godotengine.godot.Godot;
import org.godotengine.godot.plugin.GodotPlugin;
import org.godotengine.godot.plugin.SignalInfo;
import org.godotengine.godot.plugin.UsedByGodot;

import java.util.HashSet;
import java.util.Set;

/**
 * Godot Android Plugin v2 entry point.
 *
 * Huawei IAP callbacks and server-side order verification will be wired
 * step by step once the AAR build passes cleanly.
 */
public final class HuaweiIAPPlugin extends GodotPlugin {
    private static final String TAG = "UPEL_HuaweiIAP";

    public HuaweiIAPPlugin(Godot godot) {
        super(godot);
    }

    @NonNull
    @Override
    public String getPluginName() {
        return "HuaweiIAP";
    }

    @NonNull
    @Override
    public Set<SignalInfo> getPluginSignals() {
        Set<SignalInfo> signals = new HashSet<>();
        signals.add(new SignalInfo("initialized", Boolean.class));
        signals.add(new SignalInfo("products_loaded", String.class));
        signals.add(new SignalInfo("purchase_updated", String.class));
        signals.add(new SignalInfo("purchase_cancelled"));
        signals.add(new SignalInfo("error", Integer.class, String.class));
        return signals;
    }

    @UsedByGodot
    public void initialize() {
        Activity activity = getActivity();
        if (activity == null) {
            emitSignal("error", -1, "Android Activity is unavailable");
            return;
        }
        emitSignal("error", -2,
            "Bridge loaded. Complete Huawei IAP environment readiness and callback wiring before production.");
        emitSignal("initialized", false);
    }

    @UsedByGodot
    public void queryProducts(String productIdsCsv, int productType) {
        emitSignal("error", -3,
            "Product query adapter is not yet wired to the selected Huawei IAP API version.");
    }

    @UsedByGodot
    public void purchase(String productId, int productType) {
        if (productId == null || productId.trim().isEmpty()) {
            emitSignal("error", -4, "productId is empty");
            return;
        }
        emitSignal("error", -5,
            "Purchase adapter is not yet wired. Do not grant items until server-side verification succeeds.");
    }

    @UsedByGodot
    public void restorePurchases(int productType) {
        emitSignal("error", -6,
            "Restore adapter is not yet wired to Huawei owned-purchases API.");
    }

    @UsedByGodot
    public void consumePurchase(String purchaseToken) {
        emitSignal("error", -7,
            "Consume adapter is not yet wired. Consume only after verified delivery.");
    }
}
