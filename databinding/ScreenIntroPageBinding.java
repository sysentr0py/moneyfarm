package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.TrustPilotView;

/* loaded from: classes9.dex */
public final class ScreenIntroPageBinding implements ViewBinding {
    public final TextView description;
    public final LinkSimple moreContentCta;
    private final LinearLayout rootView;
    public final TextView title;
    public final TrustPilotView trustPilot;

    private ScreenIntroPageBinding(LinearLayout linearLayout, TextView textView, LinkSimple linkSimple, TextView textView2, TrustPilotView trustPilotView) {
        this.rootView = linearLayout;
        this.description = textView;
        this.moreContentCta = linkSimple;
        this.title = textView2;
        this.trustPilot = trustPilotView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenIntroPageBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenIntroPageBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_intro_page, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenIntroPageBinding bind(View view) {
        int i = R.id.description;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.moreContentCta;
            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple != null) {
                i = R.id.title;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.trustPilot;
                    TrustPilotView trustPilotView = (TrustPilotView) ViewBindings.findChildViewById(view, i);
                    if (trustPilotView != null) {
                        return new ScreenIntroPageBinding((LinearLayout) view, textView, linkSimple, textView2, trustPilotView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
