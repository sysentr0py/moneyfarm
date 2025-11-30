package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.ContentCard;

/* loaded from: classes9.dex */
public final class ScreenLifeInsuranceAddFundsBinding implements ViewBinding {
    public final ScreenLifeInsuranceContactUsSectionBinding contactUs;
    public final LinearLayout container;
    public final ContentCard contentCardDetails;
    public final ButtonSimple cta;
    public final TextView description;
    public final NotificationView errorNotification;
    public final NotificationView expirationNotification;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;
    public final TextView title;

    private ScreenLifeInsuranceAddFundsBinding(NestedScrollView nestedScrollView, ScreenLifeInsuranceContactUsSectionBinding screenLifeInsuranceContactUsSectionBinding, LinearLayout linearLayout, ContentCard contentCard, ButtonSimple buttonSimple, TextView textView, NotificationView notificationView, NotificationView notificationView2, NestedScrollView nestedScrollView2, TextView textView2) {
        this.rootView = nestedScrollView;
        this.contactUs = screenLifeInsuranceContactUsSectionBinding;
        this.container = linearLayout;
        this.contentCardDetails = contentCard;
        this.cta = buttonSimple;
        this.description = textView;
        this.errorNotification = notificationView;
        this.expirationNotification = notificationView2;
        this.scrollView = nestedScrollView2;
        this.title = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsuranceAddFundsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsuranceAddFundsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_add_funds, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsuranceAddFundsBinding bind(View view) {
        int i = R.id.contactUs;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            ScreenLifeInsuranceContactUsSectionBinding bind = ScreenLifeInsuranceContactUsSectionBinding.bind(findChildViewById);
            i = R.id.container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.contentCardDetails;
                ContentCard contentCard = (ContentCard) ViewBindings.findChildViewById(view, i);
                if (contentCard != null) {
                    i = R.id.cta;
                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                    if (buttonSimple != null) {
                        i = R.id.description;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.errorNotification;
                            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                            if (notificationView != null) {
                                i = R.id.expirationNotification;
                                NotificationView notificationView2 = (NotificationView) ViewBindings.findChildViewById(view, i);
                                if (notificationView2 != null) {
                                    NestedScrollView nestedScrollView = (NestedScrollView) view;
                                    i = R.id.title;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView2 != null) {
                                        return new ScreenLifeInsuranceAddFundsBinding(nestedScrollView, bind, linearLayout, contentCard, buttonSimple, textView, notificationView, notificationView2, nestedScrollView, textView2);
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
