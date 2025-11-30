package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.CellFormItemInputText;

/* loaded from: classes9.dex */
public final class WizardPipBeneficiariesComponentEntryBinding implements ViewBinding {
    public final CellFormItemInputText pipBeneficiariesBirthDateField;
    public final TextView pipBeneficiariesBirthDateLabel;
    public final CellFormItemInputText pipBeneficiariesBirthPlaceField;
    public final TextView pipBeneficiariesBirthPlaceLabel;
    public final CellFormItemInputText pipBeneficiariesFirstNameField;
    public final TextView pipBeneficiariesFirstNameLabel;
    public final CellFormItemInputText pipBeneficiariesFiscalCodeField;
    public final TextView pipBeneficiariesFiscalCodeLabel;
    public final CellFormItemInputText pipBeneficiariesLastNameField;
    public final TextView pipBeneficiariesLastNameLabel;
    public final CellFormItemInputAmount pipBeneficiariesPercentageField;
    public final TextView pipBeneficiariesPercentageLabel;
    public final TextView pipBeneficiariesTitle;
    private final LinearLayout rootView;

    private WizardPipBeneficiariesComponentEntryBinding(LinearLayout linearLayout, CellFormItemInputText cellFormItemInputText, TextView textView, CellFormItemInputText cellFormItemInputText2, TextView textView2, CellFormItemInputText cellFormItemInputText3, TextView textView3, CellFormItemInputText cellFormItemInputText4, TextView textView4, CellFormItemInputText cellFormItemInputText5, TextView textView5, CellFormItemInputAmount cellFormItemInputAmount, TextView textView6, TextView textView7) {
        this.rootView = linearLayout;
        this.pipBeneficiariesBirthDateField = cellFormItemInputText;
        this.pipBeneficiariesBirthDateLabel = textView;
        this.pipBeneficiariesBirthPlaceField = cellFormItemInputText2;
        this.pipBeneficiariesBirthPlaceLabel = textView2;
        this.pipBeneficiariesFirstNameField = cellFormItemInputText3;
        this.pipBeneficiariesFirstNameLabel = textView3;
        this.pipBeneficiariesFiscalCodeField = cellFormItemInputText4;
        this.pipBeneficiariesFiscalCodeLabel = textView4;
        this.pipBeneficiariesLastNameField = cellFormItemInputText5;
        this.pipBeneficiariesLastNameLabel = textView5;
        this.pipBeneficiariesPercentageField = cellFormItemInputAmount;
        this.pipBeneficiariesPercentageLabel = textView6;
        this.pipBeneficiariesTitle = textView7;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WizardPipBeneficiariesComponentEntryBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WizardPipBeneficiariesComponentEntryBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wizard_pip_beneficiaries_component_entry, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WizardPipBeneficiariesComponentEntryBinding bind(View view) {
        int i = R.id.pipBeneficiariesBirthDateField;
        CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
        if (cellFormItemInputText != null) {
            i = R.id.pipBeneficiariesBirthDateLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.pipBeneficiariesBirthPlaceField;
                CellFormItemInputText cellFormItemInputText2 = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
                if (cellFormItemInputText2 != null) {
                    i = R.id.pipBeneficiariesBirthPlaceLabel;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.pipBeneficiariesFirstNameField;
                        CellFormItemInputText cellFormItemInputText3 = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
                        if (cellFormItemInputText3 != null) {
                            i = R.id.pipBeneficiariesFirstNameLabel;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.pipBeneficiariesFiscalCodeField;
                                CellFormItemInputText cellFormItemInputText4 = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
                                if (cellFormItemInputText4 != null) {
                                    i = R.id.pipBeneficiariesFiscalCodeLabel;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView4 != null) {
                                        i = R.id.pipBeneficiariesLastNameField;
                                        CellFormItemInputText cellFormItemInputText5 = (CellFormItemInputText) ViewBindings.findChildViewById(view, i);
                                        if (cellFormItemInputText5 != null) {
                                            i = R.id.pipBeneficiariesLastNameLabel;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView5 != null) {
                                                i = R.id.pipBeneficiariesPercentageField;
                                                CellFormItemInputAmount cellFormItemInputAmount = (CellFormItemInputAmount) ViewBindings.findChildViewById(view, i);
                                                if (cellFormItemInputAmount != null) {
                                                    i = R.id.pipBeneficiariesPercentageLabel;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.pipBeneficiariesTitle;
                                                        TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                        if (textView7 != null) {
                                                            return new WizardPipBeneficiariesComponentEntryBinding((LinearLayout) view, cellFormItemInputText, textView, cellFormItemInputText2, textView2, cellFormItemInputText3, textView3, cellFormItemInputText4, textView4, cellFormItemInputText5, textView5, cellFormItemInputAmount, textView6, textView7);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
