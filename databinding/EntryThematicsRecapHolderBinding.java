package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class EntryThematicsRecapHolderBinding implements ViewBinding {
    private final LinearLayout rootView;
    public final HeaderSimple thematicsRecapHolderTitle;
    public final FrameLayout thematicsRecapHolderWrapper;

    private EntryThematicsRecapHolderBinding(LinearLayout linearLayout, HeaderSimple headerSimple, FrameLayout frameLayout) {
        this.rootView = linearLayout;
        this.thematicsRecapHolderTitle = headerSimple;
        this.thematicsRecapHolderWrapper = frameLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryThematicsRecapHolderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryThematicsRecapHolderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_thematics_recap_holder, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryThematicsRecapHolderBinding bind(View view) {
        int i = R.id.thematicsRecapHolderTitle;
        HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
        if (headerSimple != null) {
            i = R.id.thematicsRecapHolderWrapper;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                return new EntryThematicsRecapHolderBinding((LinearLayout) view, headerSimple, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
