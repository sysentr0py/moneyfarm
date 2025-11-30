package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;

/* loaded from: classes9.dex */
public final class UiComponentTradeDetailsInfoCtaBinding implements ViewBinding {
    private final LinkSimple rootView;

    private UiComponentTradeDetailsInfoCtaBinding(LinkSimple linkSimple) {
        this.rootView = linkSimple;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinkSimple getRoot() {
        return this.rootView;
    }

    public static UiComponentTradeDetailsInfoCtaBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentTradeDetailsInfoCtaBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_trade_details_info_cta, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentTradeDetailsInfoCtaBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new UiComponentTradeDetailsInfoCtaBinding((LinkSimple) view);
    }
}
