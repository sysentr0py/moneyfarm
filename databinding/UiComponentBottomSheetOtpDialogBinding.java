package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.HeaderSimple;

/* loaded from: classes9.dex */
public final class UiComponentBottomSheetOtpDialogBinding implements ViewBinding {
    public final TextView copiedOtpHint;
    public final HeaderSimple header;
    public final TextView otpHeader;
    public final TextView otpValue;
    public final FrameLayout overlayContainer;
    private final RelativeLayout rootView;
    public final TextView timeLeft;
    public final ProgressBar timeLeftProgress;
    public final Toolbar toolbar;

    private UiComponentBottomSheetOtpDialogBinding(RelativeLayout relativeLayout, TextView textView, HeaderSimple headerSimple, TextView textView2, TextView textView3, FrameLayout frameLayout, TextView textView4, ProgressBar progressBar, Toolbar toolbar) {
        this.rootView = relativeLayout;
        this.copiedOtpHint = textView;
        this.header = headerSimple;
        this.otpHeader = textView2;
        this.otpValue = textView3;
        this.overlayContainer = frameLayout;
        this.timeLeft = textView4;
        this.timeLeftProgress = progressBar;
        this.toolbar = toolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static UiComponentBottomSheetOtpDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static UiComponentBottomSheetOtpDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.ui_component_bottom_sheet_otp_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static UiComponentBottomSheetOtpDialogBinding bind(View view) {
        int i = R.id.copiedOtpHint;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.header;
            HeaderSimple headerSimple = (HeaderSimple) ViewBindings.findChildViewById(view, i);
            if (headerSimple != null) {
                i = R.id.otpHeader;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.otpValue;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.overlayContainer;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.timeLeft;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.timeLeftProgress;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(view, i);
                                if (progressBar != null) {
                                    i = R.id.toolbar;
                                    Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                                    if (toolbar != null) {
                                        return new UiComponentBottomSheetOtpDialogBinding((RelativeLayout) view, textView, headerSimple, textView2, textView3, frameLayout, textView4, progressBar, toolbar);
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
