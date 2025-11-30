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

/* loaded from: classes9.dex */
public final class ScreenAboutBinding implements ViewBinding {
    public final UiComponentFooterBinding aboutFooter;
    public final CellSelectionDetailed frameworkContract;
    public final CellSelectionDetailed licenses;
    public final CellSelectionDetailed privacyPolicy;
    private final LinearLayout rootView;
    public final ScrollView scrollContainer;
    public final CellSelectionDetailed termsOfService;

    private ScreenAboutBinding(LinearLayout linearLayout, UiComponentFooterBinding uiComponentFooterBinding, CellSelectionDetailed cellSelectionDetailed, CellSelectionDetailed cellSelectionDetailed2, CellSelectionDetailed cellSelectionDetailed3, ScrollView scrollView, CellSelectionDetailed cellSelectionDetailed4) {
        this.rootView = linearLayout;
        this.aboutFooter = uiComponentFooterBinding;
        this.frameworkContract = cellSelectionDetailed;
        this.licenses = cellSelectionDetailed2;
        this.privacyPolicy = cellSelectionDetailed3;
        this.scrollContainer = scrollView;
        this.termsOfService = cellSelectionDetailed4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenAboutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenAboutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_about, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenAboutBinding bind(View view) {
        int i = R.id.aboutFooter;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            UiComponentFooterBinding bind = UiComponentFooterBinding.bind(findChildViewById);
            i = R.id.frameworkContract;
            CellSelectionDetailed cellSelectionDetailed = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
            if (cellSelectionDetailed != null) {
                i = R.id.licenses;
                CellSelectionDetailed cellSelectionDetailed2 = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
                if (cellSelectionDetailed2 != null) {
                    i = R.id.privacyPolicy;
                    CellSelectionDetailed cellSelectionDetailed3 = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
                    if (cellSelectionDetailed3 != null) {
                        i = R.id.scrollContainer;
                        ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                        if (scrollView != null) {
                            i = R.id.termsOfService;
                            CellSelectionDetailed cellSelectionDetailed4 = (CellSelectionDetailed) ViewBindings.findChildViewById(view, i);
                            if (cellSelectionDetailed4 != null) {
                                return new ScreenAboutBinding((LinearLayout) view, bind, cellSelectionDetailed, cellSelectionDetailed2, cellSelectionDetailed3, scrollView, cellSelectionDetailed4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
