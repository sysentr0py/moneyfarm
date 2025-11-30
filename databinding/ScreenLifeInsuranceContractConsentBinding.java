package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.flexbox.FlexboxLayout;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.AttachmentsList;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;

/* loaded from: classes9.dex */
public final class ScreenLifeInsuranceContractConsentBinding implements ViewBinding {
    public final CellFormItemSelectionDetailed biometricsCheckbox;
    public final TextView biometricsText;
    public final TextView biometricsTitle;
    public final FlexboxLayout brokerageMandateActionsContainer;
    public final LinkSimple brokerageMandateInfo;
    public final TextView brokerageMandateTitle;
    public final WebView brokerageMandateWebview;
    public final FrameLayout brokerageMandateWebviewContainer;
    public final LinearLayout container;
    public final ButtonSimple cta;
    public final ButtonSimple downloadBrokerageMandate;
    public final NotificationView notification;
    private final NestedScrollView rootView;
    public final NestedScrollView scrollView;
    public final AttachmentsList termsAndConditionsAttachments;
    public final CellFormItemSelectionDetailed termsAndConditionsCheckbox;
    public final TextView termsAndConditionsText;
    public final TextView termsAndConditionsTitle;

    private ScreenLifeInsuranceContractConsentBinding(NestedScrollView nestedScrollView, CellFormItemSelectionDetailed cellFormItemSelectionDetailed, TextView textView, TextView textView2, FlexboxLayout flexboxLayout, LinkSimple linkSimple, TextView textView3, WebView webView, FrameLayout frameLayout, LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, NotificationView notificationView, NestedScrollView nestedScrollView2, AttachmentsList attachmentsList, CellFormItemSelectionDetailed cellFormItemSelectionDetailed2, TextView textView4, TextView textView5) {
        this.rootView = nestedScrollView;
        this.biometricsCheckbox = cellFormItemSelectionDetailed;
        this.biometricsText = textView;
        this.biometricsTitle = textView2;
        this.brokerageMandateActionsContainer = flexboxLayout;
        this.brokerageMandateInfo = linkSimple;
        this.brokerageMandateTitle = textView3;
        this.brokerageMandateWebview = webView;
        this.brokerageMandateWebviewContainer = frameLayout;
        this.container = linearLayout;
        this.cta = buttonSimple;
        this.downloadBrokerageMandate = buttonSimple2;
        this.notification = notificationView;
        this.scrollView = nestedScrollView2;
        this.termsAndConditionsAttachments = attachmentsList;
        this.termsAndConditionsCheckbox = cellFormItemSelectionDetailed2;
        this.termsAndConditionsText = textView4;
        this.termsAndConditionsTitle = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenLifeInsuranceContractConsentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenLifeInsuranceContractConsentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_life_insurance_contract_consent, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenLifeInsuranceContractConsentBinding bind(View view) {
        int i = R.id.biometricsCheckbox;
        CellFormItemSelectionDetailed cellFormItemSelectionDetailed = (CellFormItemSelectionDetailed) ViewBindings.findChildViewById(view, i);
        if (cellFormItemSelectionDetailed != null) {
            i = R.id.biometricsText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.biometricsTitle;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.brokerage_mandate_actions_container;
                    FlexboxLayout flexboxLayout = (FlexboxLayout) ViewBindings.findChildViewById(view, i);
                    if (flexboxLayout != null) {
                        i = R.id.brokerage_mandate_info;
                        LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
                        if (linkSimple != null) {
                            i = R.id.brokerage_mandate_title;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                i = R.id.brokerage_mandate_webview;
                                WebView webView = (WebView) ViewBindings.findChildViewById(view, i);
                                if (webView != null) {
                                    i = R.id.brokerage_mandate_webview_container;
                                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                    if (frameLayout != null) {
                                        i = R.id.container;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.cta;
                                            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                            if (buttonSimple != null) {
                                                i = R.id.download_brokerage_mandate;
                                                ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                                if (buttonSimple2 != null) {
                                                    i = R.id.notification;
                                                    NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                                                    if (notificationView != null) {
                                                        NestedScrollView nestedScrollView = (NestedScrollView) view;
                                                        i = R.id.termsAndConditionsAttachments;
                                                        AttachmentsList attachmentsList = (AttachmentsList) ViewBindings.findChildViewById(view, i);
                                                        if (attachmentsList != null) {
                                                            i = R.id.termsAndConditionsCheckbox;
                                                            CellFormItemSelectionDetailed cellFormItemSelectionDetailed2 = (CellFormItemSelectionDetailed) ViewBindings.findChildViewById(view, i);
                                                            if (cellFormItemSelectionDetailed2 != null) {
                                                                i = R.id.termsAndConditionsText;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView4 != null) {
                                                                    i = R.id.termsAndConditionsTitle;
                                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                    if (textView5 != null) {
                                                                        return new ScreenLifeInsuranceContractConsentBinding(nestedScrollView, cellFormItemSelectionDetailed, textView, textView2, flexboxLayout, linkSimple, textView3, webView, frameLayout, linearLayout, buttonSimple, buttonSimple2, notificationView, nestedScrollView, attachmentsList, cellFormItemSelectionDetailed2, textView4, textView5);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
