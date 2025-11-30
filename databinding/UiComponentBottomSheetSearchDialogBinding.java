package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.InputTextField;

/* loaded from: classes9.dex */
public final class UiComponentBottomSheetSearchDialogBinding implements ViewBinding {
    public final FrameLayout customViewContainer;
    public final RecyclerView recyclerView;
    public final LinearLayout root;
    private final RelativeLayout rootView;
    public final InputTextField searchField;

    private UiComponentBottomSheetSearchDialogBinding(RelativeLayout relativeLayout, FrameLayout frameLayout, RecyclerView recyclerView, LinearLayout linearLayout, InputTextField inputTextField) {
        this.rootView = relativeLayout;
        this.customViewContainer = frameLayout;
        this.recyclerView = recyclerView;
        this.root = linearLayout;
        this.searchField = inputTextField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentBottomSheetSearchDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentBottomSheetSearchDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_bottom_sheet_search_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentBottomSheetSearchDialogBinding bind(View view) {
        int i = R.id.customViewContainer;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
        if (frameLayout != null) {
            i = R.id.recyclerView;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
            if (recyclerView != null) {
                i = R.id.root;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.searchField;
                    InputTextField inputTextField = (InputTextField) ViewBindings.findChildViewById(view, i);
                    if (inputTextField != null) {
                        return new UiComponentBottomSheetSearchDialogBinding((RelativeLayout) view, frameLayout, recyclerView, linearLayout, inputTextField);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
