package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.FullScreenErrorState;
import com.moneyfarm.ui.HeaderSimpleMarkdown;
import com.moneyfarm.ui.StickyCTAs;

/* loaded from: classes9.dex */
public final class ScreenThematicsThemesStepBinding implements ViewBinding {
    public final ConstraintLayout constraintLayout;
    public final FullScreenErrorState errorState;
    public final HeaderSimpleMarkdown header;
    private final ConstraintLayout rootView;
    public final RecyclerView rvThemes;
    public final ThemeSelectorSkeletonBinding skeleton;
    public final StickyCTAs stickyCTAs;

    private ScreenThematicsThemesStepBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, FullScreenErrorState fullScreenErrorState, HeaderSimpleMarkdown headerSimpleMarkdown, RecyclerView recyclerView, ThemeSelectorSkeletonBinding themeSelectorSkeletonBinding, StickyCTAs stickyCTAs) {
        this.rootView = constraintLayout;
        this.constraintLayout = constraintLayout2;
        this.errorState = fullScreenErrorState;
        this.header = headerSimpleMarkdown;
        this.rvThemes = recyclerView;
        this.skeleton = themeSelectorSkeletonBinding;
        this.stickyCTAs = stickyCTAs;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenThematicsThemesStepBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenThematicsThemesStepBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_thematics_themes_step, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenThematicsThemesStepBinding bind(View view) {
        View findChildViewById;
        int i = R.id.constraintLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.errorState;
            FullScreenErrorState fullScreenErrorState = (FullScreenErrorState) ViewBindings.findChildViewById(view, i);
            if (fullScreenErrorState != null) {
                i = R.id.header;
                HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
                if (headerSimpleMarkdown != null) {
                    i = R.id.rvThemes;
                    RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                    if (recyclerView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton))) != null) {
                        ThemeSelectorSkeletonBinding bind = ThemeSelectorSkeletonBinding.bind(findChildViewById);
                        i = R.id.stickyCTAs;
                        StickyCTAs stickyCTAs = (StickyCTAs) ViewBindings.findChildViewById(view, i);
                        if (stickyCTAs != null) {
                            return new ScreenThematicsThemesStepBinding((ConstraintLayout) view, constraintLayout, fullScreenErrorState, headerSimpleMarkdown, recyclerView, bind, stickyCTAs);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
