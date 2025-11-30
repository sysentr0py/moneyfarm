package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenThemeVariantsSettingsBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final TextView themeVariantsSettingsTitle;
    public final ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantDark;
    public final ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantLight;
    public final ScreenThemeVariantsSettingsItemBinding themeVariantsSettingsVariantSystem;

    private ScreenThemeVariantsSettingsBinding(LinearLayout linearLayout, TextView textView, ScreenThemeVariantsSettingsItemBinding screenThemeVariantsSettingsItemBinding, ScreenThemeVariantsSettingsItemBinding screenThemeVariantsSettingsItemBinding2, ScreenThemeVariantsSettingsItemBinding screenThemeVariantsSettingsItemBinding3) {
        this.rootView = linearLayout;
        this.themeVariantsSettingsTitle = textView;
        this.themeVariantsSettingsVariantDark = screenThemeVariantsSettingsItemBinding;
        this.themeVariantsSettingsVariantLight = screenThemeVariantsSettingsItemBinding2;
        this.themeVariantsSettingsVariantSystem = screenThemeVariantsSettingsItemBinding3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThemeVariantsSettingsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThemeVariantsSettingsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_theme_variants_settings, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThemeVariantsSettingsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.themeVariantsSettingsTitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.themeVariantsSettingsVariantDark))) != null) {
            ScreenThemeVariantsSettingsItemBinding bind = ScreenThemeVariantsSettingsItemBinding.bind(findChildViewById);
            i = R.id.themeVariantsSettingsVariantLight;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                ScreenThemeVariantsSettingsItemBinding bind2 = ScreenThemeVariantsSettingsItemBinding.bind(findChildViewById2);
                i = R.id.themeVariantsSettingsVariantSystem;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    return new ScreenThemeVariantsSettingsBinding((LinearLayout) view, textView, bind, bind2, ScreenThemeVariantsSettingsItemBinding.bind(findChildViewById3));
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
