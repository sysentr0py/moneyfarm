package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class ScreenPlatformPickerBinding implements ViewBinding {
    public final HeaderSimple header;
    public final CellSelectionDetailed it;
    public final ScrollView platformPickerScrollContainer;
    public final LinearLayout platformPickerScrollContent;
    private final LinearLayout rootView;
    public final CellSelectionDetailed uk;

    private ScreenPlatformPickerBinding(LinearLayout linearLayout, HeaderSimple headerSimple, CellSelectionDetailed cellSelectionDetailed, ScrollView scrollView, LinearLayout linearLayout2, CellSelectionDetailed cellSelectionDetailed2) {
        this.rootView = linearLayout;
        this.header = headerSimple;
        this.it = cellSelectionDetailed;
        this.platformPickerScrollContainer = scrollView;
        this.platformPickerScrollContent = linearLayout2;
        this.uk = cellSelectionDetailed2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPlatformPickerBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPlatformPickerBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_platform_picker, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPlatformPickerBinding bind(View view) {
        int i = R.id.header;
        HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
        if (headerSimple != null) {
            i = R.id.it;
            CellSelectionDetailed cellSelectionDetailed = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
            if (cellSelectionDetailed != null) {
                i = R.id.platformPickerScrollContainer;
                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                if (scrollView != null) {
                    i = R.id.platformPickerScrollContent;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.uk;
                        CellSelectionDetailed cellSelectionDetailed2 = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
                        if (cellSelectionDetailed2 != null) {
                            return new ScreenPlatformPickerBinding((LinearLayout) view, headerSimple, cellSelectionDetailed, scrollView, linearLayout, cellSelectionDetailed2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
