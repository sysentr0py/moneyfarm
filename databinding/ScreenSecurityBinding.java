package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.CellSelectionDetailedCardSlice;

/* loaded from: classes9.dex */
public final class ScreenSecurityBinding implements ViewBinding {
    public final CellSelectionDetailedCardSlice fingerprint;
    public final CellSelectionDetailedCardSlice mfaOption1;
    public final CellSelectionDetailedCardSlice mfaOption2;
    public final LinearLayout mfaOptions;
    public final CellSelectionDetailedCardSlice passcode;
    public final CellSelectionDetailedCardSlice passcodeChange;
    public final CellSelectionDetailedCardSlice passcodeRequire;
    public final CellSelectionDetailedCardSlice privateMode;
    public final CellSelectionDetailedCardSlice resetPassword;
    private final LinearLayout rootView;

    private ScreenSecurityBinding(LinearLayout linearLayout, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice3, LinearLayout linearLayout2, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice4, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice5, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice6, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice7, CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice8) {
        this.rootView = linearLayout;
        this.fingerprint = cellSelectionDetailedCardSlice;
        this.mfaOption1 = cellSelectionDetailedCardSlice2;
        this.mfaOption2 = cellSelectionDetailedCardSlice3;
        this.mfaOptions = linearLayout2;
        this.passcode = cellSelectionDetailedCardSlice4;
        this.passcodeChange = cellSelectionDetailedCardSlice5;
        this.passcodeRequire = cellSelectionDetailedCardSlice6;
        this.privateMode = cellSelectionDetailedCardSlice7;
        this.resetPassword = cellSelectionDetailedCardSlice8;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenSecurityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenSecurityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_security, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenSecurityBinding bind(View view) {
        int i = R.id.fingerprint;
        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
        if (cellSelectionDetailedCardSlice != null) {
            i = R.id.mfaOption1;
            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice2 = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
            if (cellSelectionDetailedCardSlice2 != null) {
                i = R.id.mfaOption2;
                CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice3 = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
                if (cellSelectionDetailedCardSlice3 != null) {
                    i = R.id.mfaOptions;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.passcode;
                        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice4 = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
                        if (cellSelectionDetailedCardSlice4 != null) {
                            i = R.id.passcodeChange;
                            CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice5 = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
                            if (cellSelectionDetailedCardSlice5 != null) {
                                i = R.id.passcodeRequire;
                                CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice6 = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
                                if (cellSelectionDetailedCardSlice6 != null) {
                                    i = R.id.privateMode;
                                    CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice7 = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
                                    if (cellSelectionDetailedCardSlice7 != null) {
                                        i = R.id.resetPassword;
                                        CellSelectionDetailedCardSlice cellSelectionDetailedCardSlice8 = (CellSelectionDetailedCardSlice) ViewBindings.findChildViewById(view, i);
                                        if (cellSelectionDetailedCardSlice8 != null) {
                                            return new ScreenSecurityBinding((LinearLayout) view, cellSelectionDetailedCardSlice, cellSelectionDetailedCardSlice2, cellSelectionDetailedCardSlice3, linearLayout, cellSelectionDetailedCardSlice4, cellSelectionDetailedCardSlice5, cellSelectionDetailedCardSlice6, cellSelectionDetailedCardSlice7, cellSelectionDetailedCardSlice8);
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
