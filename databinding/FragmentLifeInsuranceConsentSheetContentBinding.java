package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;

/* loaded from: classes9.dex */
public final class FragmentLifeInsuranceConsentSheetContentBinding implements ViewBinding {
    public final FragmentLifeInsuranceConsentItemBinding digitalSellingConsent;
    public final FragmentLifeInsuranceConsentItemBinding documentationTransmissionConsent;
    public final TextView footerLabel;
    public final NotificationView notification;
    private final LinearLayout rootView;
    public final TextView title;

    private FragmentLifeInsuranceConsentSheetContentBinding(LinearLayout linearLayout, FragmentLifeInsuranceConsentItemBinding fragmentLifeInsuranceConsentItemBinding, FragmentLifeInsuranceConsentItemBinding fragmentLifeInsuranceConsentItemBinding2, TextView textView, NotificationView notificationView, TextView textView2) {
        this.rootView = linearLayout;
        this.digitalSellingConsent = fragmentLifeInsuranceConsentItemBinding;
        this.documentationTransmissionConsent = fragmentLifeInsuranceConsentItemBinding2;
        this.footerLabel = textView;
        this.notification = notificationView;
        this.title = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLifeInsuranceConsentSheetContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FragmentLifeInsuranceConsentSheetContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.fragment_life_insurance_consent_sheet_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLifeInsuranceConsentSheetContentBinding bind(View view) {
        int i = R.id.digitalSellingConsent;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            FragmentLifeInsuranceConsentItemBinding bind = FragmentLifeInsuranceConsentItemBinding.bind(findChildViewById);
            i = R.id.documentation_transmission_consent;
            View findChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (findChildViewById2 != null) {
                FragmentLifeInsuranceConsentItemBinding bind2 = FragmentLifeInsuranceConsentItemBinding.bind(findChildViewById2);
                i = R.id.footerLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.notification;
                    NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                    if (notificationView != null) {
                        i = R.id.title;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView2 != null) {
                            return new FragmentLifeInsuranceConsentSheetContentBinding((LinearLayout) view, bind, bind2, textView, notificationView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
