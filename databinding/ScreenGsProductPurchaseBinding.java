package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.FullScreenErrorState;
import com.moneyfarm.ui.segment.SegmentView;

/* loaded from: classes9.dex */
public final class ScreenGsProductPurchaseBinding implements ViewBinding {
    public final EntryGsProductPurchaseShimmerTextContainerBinding productPurchaseAvailable;
    public final NotificationView productPurchaseError;
    public final FullScreenErrorState productPurchaseErrorState;
    public final LinearLayout productPurchaseErrorStateContainer;
    public final CellFormItemInputAmount productPurchaseInputAmount;
    public final CellFormItemInputAmount productPurchaseInputQuantity;
    public final ComposeView productPurchaseInstrument;
    public final EntryGsProductPurchaseShimmerTextContainerBinding productPurchaseMultiple;
    public final ButtonSimple productPurchaseReviewCta;
    public final LinearLayout productPurchaseReviewCtaContainer;
    public final ScrollView productPurchaseScrollview;
    public final SegmentView productPurchaseSwitcher;
    public final EntryGsProductPurchaseShimmerTextContainerBinding productPurchaseTotal;
    private final ConstraintLayout rootView;

    private ScreenGsProductPurchaseBinding(ConstraintLayout constraintLayout, EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding, NotificationView notificationView, FullScreenErrorState fullScreenErrorState, LinearLayout linearLayout, CellFormItemInputAmount cellFormItemInputAmount, CellFormItemInputAmount cellFormItemInputAmount2, ComposeView composeView, EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding2, ButtonSimple buttonSimple, LinearLayout linearLayout2, ScrollView scrollView, SegmentView segmentView, EntryGsProductPurchaseShimmerTextContainerBinding entryGsProductPurchaseShimmerTextContainerBinding3) {
        this.rootView = constraintLayout;
        this.productPurchaseAvailable = entryGsProductPurchaseShimmerTextContainerBinding;
        this.productPurchaseError = notificationView;
        this.productPurchaseErrorState = fullScreenErrorState;
        this.productPurchaseErrorStateContainer = linearLayout;
        this.productPurchaseInputAmount = cellFormItemInputAmount;
        this.productPurchaseInputQuantity = cellFormItemInputAmount2;
        this.productPurchaseInstrument = composeView;
        this.productPurchaseMultiple = entryGsProductPurchaseShimmerTextContainerBinding2;
        this.productPurchaseReviewCta = buttonSimple;
        this.productPurchaseReviewCtaContainer = linearLayout2;
        this.productPurchaseScrollview = scrollView;
        this.productPurchaseSwitcher = segmentView;
        this.productPurchaseTotal = entryGsProductPurchaseShimmerTextContainerBinding3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenGsProductPurchaseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenGsProductPurchaseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_gs_product_purchase, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenGsProductPurchaseBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        int i = R.id.product_purchase_available;
        View findChildViewById3 = ViewBindings.findChildViewById(view, i);
        if (findChildViewById3 != null) {
            EntryGsProductPurchaseShimmerTextContainerBinding bind = EntryGsProductPurchaseShimmerTextContainerBinding.bind(findChildViewById3);
            i = R.id.product_purchase_error;
            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
            if (notificationView != null) {
                i = R.id.product_purchase_error_state;
                FullScreenErrorState fullScreenErrorState = (FullScreenErrorState) ViewBindings.findChildViewById(view, i);
                if (fullScreenErrorState != null) {
                    i = R.id.product_purchase_error_state_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.product_purchase_input_amount;
                        CellFormItemInputAmount cellFormItemInputAmount = (CellFormItemInputAmount) ViewBindings.findChildViewById(view, i);
                        if (cellFormItemInputAmount != null) {
                            i = R.id.product_purchase_input_quantity;
                            CellFormItemInputAmount cellFormItemInputAmount2 = (CellFormItemInputAmount) ViewBindings.findChildViewById(view, i);
                            if (cellFormItemInputAmount2 != null) {
                                i = R.id.product_purchase_instrument;
                                ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                                if (composeView != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.product_purchase_multiple))) != null) {
                                    EntryGsProductPurchaseShimmerTextContainerBinding bind2 = EntryGsProductPurchaseShimmerTextContainerBinding.bind(findChildViewById);
                                    i = R.id.product_purchase_review_cta;
                                    ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                                    if (buttonSimple != null) {
                                        i = R.id.product_purchase_review_cta_container;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.product_purchase_scrollview;
                                            ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                            if (scrollView != null) {
                                                i = R.id.product_purchase_switcher;
                                                SegmentView segmentView = (SegmentView) ViewBindings.findChildViewById(view, i);
                                                if (segmentView != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.product_purchase_total))) != null) {
                                                    return new ScreenGsProductPurchaseBinding((ConstraintLayout) view, bind, notificationView, fullScreenErrorState, linearLayout, cellFormItemInputAmount, cellFormItemInputAmount2, composeView, bind2, buttonSimple, linearLayout2, scrollView, segmentView, EntryGsProductPurchaseShimmerTextContainerBinding.bind(findChildViewById2));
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
