package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.InfoMediumCard;
import io.supercharge.shimmerlayout.ShimmerLayout;

/* loaded from: classes9.dex */
public final class EntryGsProductSelectionCertificateBinding implements ViewBinding {
    public final InfoMediumCard certificateItem;
    public final CardView certificateSkeleton;
    public final ShimmerLayout certificateSkeletonWrapper;
    private final LinearLayout rootView;
    public final View skeleton1;
    public final View skeleton2;
    public final View skeleton3;
    public final View skeleton4;
    public final View skeleton5;
    public final View skeleton6;

    private EntryGsProductSelectionCertificateBinding(LinearLayout linearLayout, InfoMediumCard infoMediumCard, CardView cardView, ShimmerLayout shimmerLayout, View view, View view2, View view3, View view4, View view5, View view6) {
        this.rootView = linearLayout;
        this.certificateItem = infoMediumCard;
        this.certificateSkeleton = cardView;
        this.certificateSkeletonWrapper = shimmerLayout;
        this.skeleton1 = view;
        this.skeleton2 = view2;
        this.skeleton3 = view3;
        this.skeleton4 = view4;
        this.skeleton5 = view5;
        this.skeleton6 = view6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryGsProductSelectionCertificateBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryGsProductSelectionCertificateBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_gs_product_selection_certificate, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryGsProductSelectionCertificateBinding bind(View view) {
        View findChildViewById;
        View findChildViewById2;
        View findChildViewById3;
        View findChildViewById4;
        View findChildViewById5;
        View findChildViewById6;
        int i = R.id.certificate_item;
        InfoMediumCard infoMediumCard = (InfoMediumCard) ViewBindings.findChildViewById(view, i);
        if (infoMediumCard != null) {
            i = R.id.certificate_skeleton;
            CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
            if (cardView != null) {
                i = R.id.certificate_skeleton_wrapper;
                ShimmerLayout shimmerLayout = (ShimmerLayout) ViewBindings.findChildViewById(view, i);
                if (shimmerLayout != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton1))) != null && (findChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.skeleton2))) != null && (findChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.skeleton3))) != null && (findChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.skeleton4))) != null && (findChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.skeleton5))) != null && (findChildViewById6 = ViewBindings.findChildViewById(view, (i = R.id.skeleton6))) != null) {
                    return new EntryGsProductSelectionCertificateBinding((LinearLayout) view, infoMediumCard, cardView, shimmerLayout, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4, findChildViewById5, findChildViewById6);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
