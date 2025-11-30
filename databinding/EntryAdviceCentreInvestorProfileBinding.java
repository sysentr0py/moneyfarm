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
import com.moneyfarm.ui.HeaderSection;

/* loaded from: classes9.dex */
public final class EntryAdviceCentreInvestorProfileBinding implements ViewBinding {
    public final ImageView investProfileRiskIcon;
    public final HeaderSection investProfileTitle;
    public final TextView investorProfileRiskLabel;
    public final TextView investorProfileRiskText;
    public final TextView investorProfileSuitableText;
    public final TextView investorProfileSuitableTitle;
    private final LinearLayout rootView;
    public final ButtonSimple startMiFidRedo;

    private EntryAdviceCentreInvestorProfileBinding(LinearLayout linearLayout, ImageView imageView, HeaderSection headerSection, TextView textView, TextView textView2, TextView textView3, TextView textView4, ButtonSimple buttonSimple) {
        this.rootView = linearLayout;
        this.investProfileRiskIcon = imageView;
        this.investProfileTitle = headerSection;
        this.investorProfileRiskLabel = textView;
        this.investorProfileRiskText = textView2;
        this.investorProfileSuitableText = textView3;
        this.investorProfileSuitableTitle = textView4;
        this.startMiFidRedo = buttonSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryAdviceCentreInvestorProfileBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryAdviceCentreInvestorProfileBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_advice_centre_investor_profile, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryAdviceCentreInvestorProfileBinding bind(View view) {
        int i = R.id.investProfileRiskIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.investProfileTitle;
            HeaderSection headerSection = (HeaderSection) ViewBindings.findChildViewById(view, i);
            if (headerSection != null) {
                i = R.id.investorProfileRiskLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.investorProfileRiskText;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.investorProfileSuitableText;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.investorProfileSuitableTitle;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.startMiFidRedo;
                                ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                if (buttonSimple != null) {
                                    return new EntryAdviceCentreInvestorProfileBinding((LinearLayout) view, imageView, headerSection, textView, textView2, textView3, textView4, buttonSimple);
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
