package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenActivitiesWithToolbarBinding implements ViewBinding {
    public final ScreenActivitiesBinding activities;
    private final LinearLayout rootView;

    private ScreenActivitiesWithToolbarBinding(LinearLayout linearLayout, ScreenActivitiesBinding screenActivitiesBinding) {
        this.rootView = linearLayout;
        this.activities = screenActivitiesBinding;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenActivitiesWithToolbarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenActivitiesWithToolbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_activities_with_toolbar, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenActivitiesWithToolbarBinding bind(View view) {
        int i = R.id.activities;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            return new ScreenActivitiesWithToolbarBinding((LinearLayout) view, ScreenActivitiesBinding.bind(findChildViewById));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
