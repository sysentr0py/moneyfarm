package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenManageAccountBinding implements ViewBinding {
    public final LinkSimple manageAccountCTADelete;
    public final ButtonSimple manageAccountCTAEdit;
    public final LinearLayout manageAccountEntries;
    public final TextView manageAccountHeader;
    private final LinearLayout rootView;

    private ScreenManageAccountBinding(LinearLayout linearLayout, LinkSimple linkSimple, ButtonSimple buttonSimple, LinearLayout linearLayout2, TextView textView) {
        this.rootView = linearLayout;
        this.manageAccountCTADelete = linkSimple;
        this.manageAccountCTAEdit = buttonSimple;
        this.manageAccountEntries = linearLayout2;
        this.manageAccountHeader = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenManageAccountBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenManageAccountBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_manage_account, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenManageAccountBinding bind(View view) {
        int i = R.id.manageAccountCTADelete;
        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
        if (linkSimple != null) {
            i = R.id.manageAccountCTAEdit;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.manageAccountEntries;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.manageAccountHeader;
                    TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView != null) {
                        return new ScreenManageAccountBinding((LinearLayout) view, linkSimple, buttonSimple, linearLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
