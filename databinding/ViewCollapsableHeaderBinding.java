package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.HeaderSection;

/* loaded from: classes9.dex */
public final class ViewCollapsableHeaderBinding implements ViewBinding {
    public final HeaderSection previewCollapsableHeader;
    public final LinkSimple previewCollapsableHeaderCTA;
    private final LinearLayout rootView;

    private ViewCollapsableHeaderBinding(LinearLayout linearLayout, HeaderSection headerSection, LinkSimple linkSimple) {
        this.rootView = linearLayout;
        this.previewCollapsableHeader = headerSection;
        this.previewCollapsableHeaderCTA = linkSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewCollapsableHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewCollapsableHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.view_collapsable_header, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCollapsableHeaderBinding bind(View view) {
        int i = R.id.previewCollapsableHeader;
        HeaderSection headerSection = (HeaderSection) ViewBindings.findChildViewById(view, i);
        if (headerSection != null) {
            i = R.id.previewCollapsableHeaderCTA;
            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple != null) {
                return new ViewCollapsableHeaderBinding((LinearLayout) view, headerSection, linkSimple);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
