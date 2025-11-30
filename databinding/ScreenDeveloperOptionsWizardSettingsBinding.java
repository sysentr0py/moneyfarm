package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.FormItemInputTextView;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.SelectionDetailedView;

/* loaded from: classes9.dex */
public final class ScreenDeveloperOptionsWizardSettingsBinding implements ViewBinding {
    private final ScrollView rootView;
    public final FormItemInputTextView wizardSettingsLocalCustomIpAddress;
    public final SelectionDetailedView wizardSettingsLocalCustomIpEnable;
    public final FormItemInputTextView wizardSettingsLocalCustomIpPort;
    public final HeaderSection wizardSettingsLocalHeader;

    private ScreenDeveloperOptionsWizardSettingsBinding(ScrollView scrollView, FormItemInputTextView formItemInputTextView, SelectionDetailedView selectionDetailedView, FormItemInputTextView formItemInputTextView2, HeaderSection headerSection) {
        this.rootView = scrollView;
        this.wizardSettingsLocalCustomIpAddress = formItemInputTextView;
        this.wizardSettingsLocalCustomIpEnable = selectionDetailedView;
        this.wizardSettingsLocalCustomIpPort = formItemInputTextView2;
        this.wizardSettingsLocalHeader = headerSection;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenDeveloperOptionsWizardSettingsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenDeveloperOptionsWizardSettingsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_developer_options_wizard_settings, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenDeveloperOptionsWizardSettingsBinding bind(View view) {
        int i = R.id.wizardSettingsLocalCustomIpAddress;
        FormItemInputTextView formItemInputTextView = (FormItemInputTextView) ViewBindings.findChildViewById(view, i);
        if (formItemInputTextView != null) {
            i = R.id.wizardSettingsLocalCustomIpEnable;
            SelectionDetailedView selectionDetailedView = (SelectionDetailedView) ViewBindings.findChildViewById(view, i);
            if (selectionDetailedView != null) {
                i = R.id.wizardSettingsLocalCustomIpPort;
                FormItemInputTextView formItemInputTextView2 = (FormItemInputTextView) ViewBindings.findChildViewById(view, i);
                if (formItemInputTextView2 != null) {
                    i = R.id.wizardSettingsLocalHeader;
                    HeaderSection headerSection = (HeaderSection) ViewBindings.findChildViewById(view, i);
                    if (headerSection != null) {
                        return new ScreenDeveloperOptionsWizardSettingsBinding((ScrollView) view, formItemInputTextView, selectionDetailedView, formItemInputTextView2, headerSection);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
