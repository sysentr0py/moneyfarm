package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ThemeSelectorSkeletonBinding implements ViewBinding {
    public final UiComponentSelectionOptionSkeletonBinding card1;
    public final UiComponentSelectionOptionSkeletonBinding card2;
    public final UiComponentSelectionOptionSkeletonBinding card3;
    public final UiComponentSelectionOptionSkeletonBinding card4;
    private final ConstraintLayout rootView;

    private ThemeSelectorSkeletonBinding(ConstraintLayout constraintLayout, UiComponentSelectionOptionSkeletonBinding uiComponentSelectionOptionSkeletonBinding, UiComponentSelectionOptionSkeletonBinding uiComponentSelectionOptionSkeletonBinding2, UiComponentSelectionOptionSkeletonBinding uiComponentSelectionOptionSkeletonBinding3, UiComponentSelectionOptionSkeletonBinding uiComponentSelectionOptionSkeletonBinding4) {
        this.rootView = constraintLayout;
        this.card1 = uiComponentSelectionOptionSkeletonBinding;
        this.card2 = uiComponentSelectionOptionSkeletonBinding2;
        this.card3 = uiComponentSelectionOptionSkeletonBinding3;
        this.card4 = uiComponentSelectionOptionSkeletonBinding4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ThemeSelectorSkeletonBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ThemeSelectorSkeletonBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.theme_selector_skeleton, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ThemeSelectorSkeletonBinding bind(View view) {
        int i = R.id.card1;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            UiComponentSelectionOptionSkeletonBinding bind = UiComponentSelectionOptionSkeletonBinding.bind(findChildViewById);
            i = R.id.card2;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                UiComponentSelectionOptionSkeletonBinding bind2 = UiComponentSelectionOptionSkeletonBinding.bind(findChildViewById2);
                i = R.id.card3;
                View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById3 != null) {
                    UiComponentSelectionOptionSkeletonBinding bind3 = UiComponentSelectionOptionSkeletonBinding.bind(findChildViewById3);
                    i = R.id.card4;
                    View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById4 != null) {
                        return new ThemeSelectorSkeletonBinding((ConstraintLayout) view, bind, bind2, bind3, UiComponentSelectionOptionSkeletonBinding.bind(findChildViewById4));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
