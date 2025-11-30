package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FullScreenErrorState;

/* loaded from: classes9.dex */
public final class ScreenThematicsRecapStepBinding implements ViewBinding {
    public final ButtonSimple confirm;
    public final LinearLayout confirmContainer;
    public final FullScreenErrorState errorState;
    public final LinearLayout errorStateContainer;
    public final RecyclerView recyclerView;
    private final ConstraintLayout rootView;

    private ScreenThematicsRecapStepBinding(ConstraintLayout constraintLayout, ButtonSimple buttonSimple, LinearLayout linearLayout, FullScreenErrorState fullScreenErrorState, LinearLayout linearLayout2, RecyclerView recyclerView) {
        this.rootView = constraintLayout;
        this.confirm = buttonSimple;
        this.confirmContainer = linearLayout;
        this.errorState = fullScreenErrorState;
        this.errorStateContainer = linearLayout2;
        this.recyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsRecapStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsRecapStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_recap_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsRecapStepBinding bind(View view) {
        int i = R.id.confirm;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.confirmContainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.errorState;
                FullScreenErrorState fullScreenErrorState = (FullScreenErrorState) ViewBindings.findChildViewById(view, i);
                if (fullScreenErrorState != null) {
                    i = R.id.errorStateContainer;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.recyclerView;
                        RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                        if (recyclerView != null) {
                            return new ScreenThematicsRecapStepBinding((ConstraintLayout) view, buttonSimple, linearLayout, fullScreenErrorState, linearLayout2, recyclerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
