package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.ScreenFormPageRecycler;

/* loaded from: classes9.dex */
public final class UiComponentScreenFormPageRecyclerActivityBinding implements ViewBinding {
    public final ButtonSimple btnConfirm;
    public final ScreenFormPageRecycler recyclerPage;
    public final LinearLayout recyclerPageContainer;
    private final LinearLayout rootView;

    private UiComponentScreenFormPageRecyclerActivityBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ScreenFormPageRecycler screenFormPageRecycler, LinearLayout linearLayout2) {
        this.rootView = linearLayout;
        this.btnConfirm = buttonSimple;
        this.recyclerPage = screenFormPageRecycler;
        this.recyclerPageContainer = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentScreenFormPageRecyclerActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentScreenFormPageRecyclerActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_screen_form_page_recycler_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentScreenFormPageRecyclerActivityBinding bind(View view) {
        int i = R.id.btnConfirm;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.recyclerPage;
            ScreenFormPageRecycler screenFormPageRecycler = (ScreenFormPageRecycler) ViewBindings.findChildViewById(view, i);
            if (screenFormPageRecycler != null) {
                LinearLayout linearLayout = (LinearLayout) view;
                return new UiComponentScreenFormPageRecyclerActivityBinding(linearLayout, buttonSimple, screenFormPageRecycler, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
