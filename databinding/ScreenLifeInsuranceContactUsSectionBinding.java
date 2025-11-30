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

/* loaded from: classes9.dex */
public final class ScreenLifeInsuranceContactUsSectionBinding implements ViewBinding {
    public final TextView caption;
    private final LinearLayout rootView;
    public final LinkSimple supportCta;

    private ScreenLifeInsuranceContactUsSectionBinding(LinearLayout linearLayout, TextView textView, LinkSimple linkSimple) {
        this.rootView = linearLayout;
        this.caption = textView;
        this.supportCta = linkSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsuranceContactUsSectionBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsuranceContactUsSectionBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_contact_us_section, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsuranceContactUsSectionBinding bind(View view) {
        int i = R.id.caption;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.supportCta;
            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple != null) {
                return new ScreenLifeInsuranceContactUsSectionBinding((LinearLayout) view, textView, linkSimple);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
