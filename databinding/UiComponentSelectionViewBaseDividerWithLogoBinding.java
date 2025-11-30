package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.ChevronView;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.PrivateTextView;
import com.moneyfarm.ui.CustomLogoImageView;
import com.moneyfarm.ui.TagView;

/* loaded from: classes9.dex */
public final class UiComponentSelectionViewBaseDividerWithLogoBinding implements ViewBinding {
    public final TagView badge;
    public final ChipGroup badgesGroup;
    public final View bottomDivider;
    public final FrameLayout contentWrapper;
    public final LinkSimple cta;
    public final TextView footerLabel;
    public final ImageView icon;
    public final CustomLogoImageView logoView;
    public final LinearLayout mainContainer;
    private final RelativeLayout rootView;
    public final RelativeLayout selectionViewBG;
    public final ChevronView state;
    public final SwitchMaterial switcher;
    public final CardView tapFeedback;
    public final PrivateTextView valueLabel;

    private UiComponentSelectionViewBaseDividerWithLogoBinding(RelativeLayout relativeLayout, TagView tagView, ChipGroup chipGroup, View view, FrameLayout frameLayout, LinkSimple linkSimple, TextView textView, ImageView imageView, CustomLogoImageView customLogoImageView, LinearLayout linearLayout, RelativeLayout relativeLayout2, ChevronView chevronView, SwitchMaterial switchMaterial, CardView cardView, PrivateTextView privateTextView) {
        this.rootView = relativeLayout;
        this.badge = tagView;
        this.badgesGroup = chipGroup;
        this.bottomDivider = view;
        this.contentWrapper = frameLayout;
        this.cta = linkSimple;
        this.footerLabel = textView;
        this.icon = imageView;
        this.logoView = customLogoImageView;
        this.mainContainer = linearLayout;
        this.selectionViewBG = relativeLayout2;
        this.state = chevronView;
        this.switcher = switchMaterial;
        this.tapFeedback = cardView;
        this.valueLabel = privateTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentSelectionViewBaseDividerWithLogoBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentSelectionViewBaseDividerWithLogoBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_selection_view_base_divider_with_logo, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentSelectionViewBaseDividerWithLogoBinding bind(View view) {
        View findChildViewById;
        int i = R.id.badge;
        TagView tagView = (TagView) ViewBindings.findChildViewById(view, i);
        if (tagView != null) {
            i = R.id.badgesGroup;
            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
            if (chipGroup != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.bottomDivider))) != null) {
                i = R.id.contentWrapper;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.cta;
                    LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                    if (linkSimple != null) {
                        i = R.id.footerLabel;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.icon;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.logoView;
                                CustomLogoImageView customLogoImageView = (CustomLogoImageView) ViewBindings.findChildViewById(view, i);
                                if (customLogoImageView != null) {
                                    i = R.id.mainContainer;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        RelativeLayout relativeLayout = (RelativeLayout) view;
                                        i = R.id.state;
                                        ChevronView chevronView = (ChevronView) ViewBindings.findChildViewById(view, i);
                                        if (chevronView != null) {
                                            i = R.id.switcher;
                                            SwitchMaterial switchMaterial = (SwitchMaterial) ViewBindings.findChildViewById(view, i);
                                            if (switchMaterial != null) {
                                                i = R.id.tapFeedback;
                                                CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
                                                if (cardView != null) {
                                                    i = R.id.valueLabel;
                                                    PrivateTextView privateTextView = (PrivateTextView) ViewBindings.findChildViewById(view, i);
                                                    if (privateTextView != null) {
                                                        return new UiComponentSelectionViewBaseDividerWithLogoBinding(relativeLayout, tagView, chipGroup, findChildViewById, frameLayout, linkSimple, textView, imageView, customLogoImageView, linearLayout, relativeLayout, chevronView, switchMaterial, cardView, privateTextView);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
