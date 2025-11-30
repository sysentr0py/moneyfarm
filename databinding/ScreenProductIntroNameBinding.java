package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimpleMarkdown;

/* loaded from: classes9.dex */
public final class ScreenProductIntroNameBinding implements ViewBinding {
    public final LinearLayout productIntroContainer;
    public final ButtonSimple productIntroNameCta;
    public final HeaderSimpleMarkdown productIntroNameHeader;
    public final CellFormItemInputText productIntroNameInput;
    private final LinearLayout rootView;

    private ScreenProductIntroNameBinding(LinearLayout linearLayout, LinearLayout linearLayout2, ButtonSimple buttonSimple, HeaderSimpleMarkdown headerSimpleMarkdown, CellFormItemInputText cellFormItemInputText) {
        this.rootView = linearLayout;
        this.productIntroContainer = linearLayout2;
        this.productIntroNameCta = buttonSimple;
        this.productIntroNameHeader = headerSimpleMarkdown;
        this.productIntroNameInput = cellFormItemInputText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenProductIntroNameBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenProductIntroNameBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_product_intro_name, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenProductIntroNameBinding bind(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.product_intro_name_cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.product_intro_name_header;
            HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
            if (headerSimpleMarkdown != null) {
                i = R.id.product_intro_name_input;
                CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
                if (cellFormItemInputText != null) {
                    return new ScreenProductIntroNameBinding(linearLayout, linearLayout, buttonSimple, headerSimpleMarkdown, cellFormItemInputText);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
