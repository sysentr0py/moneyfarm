package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.SelectionDetailedViewContent;

/* loaded from: classes9.dex */
public final class EntrySippTransferCardBinding implements ViewBinding {
    private final CardView rootView;
    public final SelectionDetailedViewContent sippTransferAddress;
    public final ImageView sippTransferDelete;
    public final TextView sippTransferProviderName;
    public final SelectionDetailedViewContent sippTransferReference;
    public final SelectionDetailedViewContent sippTransferTransferValue;
    public final NotificationView sippTransferWarning;

    private EntrySippTransferCardBinding(CardView cardView, SelectionDetailedViewContent selectionDetailedViewContent, ImageView imageView, TextView textView, SelectionDetailedViewContent selectionDetailedViewContent2, SelectionDetailedViewContent selectionDetailedViewContent3, NotificationView notificationView) {
        this.rootView = cardView;
        this.sippTransferAddress = selectionDetailedViewContent;
        this.sippTransferDelete = imageView;
        this.sippTransferProviderName = textView;
        this.sippTransferReference = selectionDetailedViewContent2;
        this.sippTransferTransferValue = selectionDetailedViewContent3;
        this.sippTransferWarning = notificationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntrySippTransferCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntrySippTransferCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_sipp_transfer_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntrySippTransferCardBinding bind(View view) {
        int i = R.id.sippTransferAddress;
        SelectionDetailedViewContent selectionDetailedViewContent = (SelectionDetailedViewContent) ViewBindings.findChildViewById(view, i);
        if (selectionDetailedViewContent != null) {
            i = R.id.sippTransferDelete;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.sippTransferProviderName;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.sippTransferReference;
                    SelectionDetailedViewContent selectionDetailedViewContent2 = (SelectionDetailedViewContent) ViewBindings.findChildViewById(view, i);
                    if (selectionDetailedViewContent2 != null) {
                        i = R.id.sippTransferTransferValue;
                        SelectionDetailedViewContent selectionDetailedViewContent3 = (SelectionDetailedViewContent) ViewBindings.findChildViewById(view, i);
                        if (selectionDetailedViewContent3 != null) {
                            i = R.id.sippTransferWarning;
                            NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                            if (notificationView != null) {
                                return new EntrySippTransferCardBinding((CardView) view, selectionDetailedViewContent, imageView, textView, selectionDetailedViewContent2, selectionDetailedViewContent3, notificationView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
