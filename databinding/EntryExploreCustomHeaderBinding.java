package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class EntryExploreCustomHeaderBinding implements ViewBinding {
    public final ButtonSimple exploreCustomHeaderCtaPrimary;
    public final ButtonSimple exploreCustomHeaderCtaSecondary;
    public final TextView exploreCustomHeaderCtaSeparator;
    public final ImageView exploreCustomHeaderJourneyIllustration;
    public final TextView exploreCustomHeaderJourneySubtitle;
    public final TextView exploreCustomHeaderJourneyTitle;
    public final TextView exploreCustomHeaderSubtitle;
    public final TextView exploreCustomHeaderTitle;
    private final LinearLayout rootView;

    private EntryExploreCustomHeaderBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = linearLayout;
        this.exploreCustomHeaderCtaPrimary = buttonSimple;
        this.exploreCustomHeaderCtaSecondary = buttonSimple2;
        this.exploreCustomHeaderCtaSeparator = textView;
        this.exploreCustomHeaderJourneyIllustration = imageView;
        this.exploreCustomHeaderJourneySubtitle = textView2;
        this.exploreCustomHeaderJourneyTitle = textView3;
        this.exploreCustomHeaderSubtitle = textView4;
        this.exploreCustomHeaderTitle = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryExploreCustomHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryExploreCustomHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_explore_custom_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryExploreCustomHeaderBinding bind(View view) {
        int i = R.id.exploreCustomHeaderCtaPrimary;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.exploreCustomHeaderCtaSecondary;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                i = R.id.exploreCustomHeaderCtaSeparator;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.exploreCustomHeaderJourneyIllustration;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.exploreCustomHeaderJourneySubtitle;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            i = R.id.exploreCustomHeaderJourneyTitle;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.exploreCustomHeaderSubtitle;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    i = R.id.exploreCustomHeaderTitle;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView5 != null) {
                                        return new EntryExploreCustomHeaderBinding((LinearLayout) view, buttonSimple, buttonSimple2, textView, imageView, textView2, textView3, textView4, textView5);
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
