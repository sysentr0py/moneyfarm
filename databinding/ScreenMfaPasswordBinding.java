package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellFormItemInputSecure;
import com.moneyfarm.ui.HeaderSimpleMarkdown;

/* loaded from: classes9.dex */
public final class ScreenMfaPasswordBinding implements ViewBinding {
    public final CellFormItemInputSecure mfaPasswordField;
    public final HeaderSimpleMarkdown mfaPasswordHeader;
    private final LinearLayout rootView;

    private ScreenMfaPasswordBinding(LinearLayout linearLayout, CellFormItemInputSecure cellFormItemInputSecure, HeaderSimpleMarkdown headerSimpleMarkdown) {
        this.rootView = linearLayout;
        this.mfaPasswordField = cellFormItemInputSecure;
        this.mfaPasswordHeader = headerSimpleMarkdown;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenMfaPasswordBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenMfaPasswordBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_mfa_password, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenMfaPasswordBinding bind(View view) {
        int i = R.id.mfaPasswordField;
        CellFormItemInputSecure cellFormItemInputSecure = (CellFormItemInputSecure) ViewBindings.findChildViewById(view, i);
        if (cellFormItemInputSecure != null) {
            i = R.id.mfaPasswordHeader;
            HeaderSimpleMarkdown headerSimpleMarkdown = (HeaderSimpleMarkdown) ViewBindings.findChildViewById(view, i);
            if (headerSimpleMarkdown != null) {
                return new ScreenMfaPasswordBinding((LinearLayout) view, cellFormItemInputSecure, headerSimpleMarkdown);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
