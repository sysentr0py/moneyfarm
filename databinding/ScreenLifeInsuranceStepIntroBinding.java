package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBreadcrumbIntro;

/* loaded from: classes9.dex */
public final class ScreenLifeInsuranceStepIntroBinding implements ViewBinding {
    public final ScreenLifeInsuranceContactUsSectionBinding contactUs;
    public final LinearLayout container;
    public final HeaderBreadcrumbIntro content;
    public final ButtonSimple cta;
    public final NotificationView notification;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;

    private ScreenLifeInsuranceStepIntroBinding(NestedScrollView nestedScrollView, ScreenLifeInsuranceContactUsSectionBinding screenLifeInsuranceContactUsSectionBinding, LinearLayout linearLayout, HeaderBreadcrumbIntro headerBreadcrumbIntro, ButtonSimple buttonSimple, NotificationView notificationView, NestedScrollView nestedScrollView2) {
        this.rootView = nestedScrollView;
        this.contactUs = screenLifeInsuranceContactUsSectionBinding;
        this.container = linearLayout;
        this.content = headerBreadcrumbIntro;
        this.cta = buttonSimple;
        this.notification = notificationView;
        this.scrollView = nestedScrollView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsuranceStepIntroBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsuranceStepIntroBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_step_intro, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsuranceStepIntroBinding bind(View view) {
        int i = R.id.contactUs;
        View findChildViewById = ViewBindings.findChildViewById(view, i);
        if (findChildViewById != null) {
            ScreenLifeInsuranceContactUsSectionBinding bind = ScreenLifeInsuranceContactUsSectionBinding.bind(findChildViewById);
            i = R.id.container;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.content;
                HeaderBreadcrumbIntro headerBreadcrumbIntro = (HeaderBreadcrumbIntro) ViewBindings.findChildViewById(view, i);
                if (headerBreadcrumbIntro != null) {
                    i = R.id.cta;
                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                    if (buttonSimple != null) {
                        i = R.id.notification;
                        NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                        if (notificationView != null) {
                            NestedScrollView nestedScrollView = (NestedScrollView) view;
                            return new ScreenLifeInsuranceStepIntroBinding(nestedScrollView, bind, linearLayout, headerBreadcrumbIntro, buttonSimple, notificationView, nestedScrollView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
