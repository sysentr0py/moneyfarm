package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.components.NotificationView;

/* loaded from: classes9.dex */
public final class EntryFundingDetailsCardBinding implements ViewBinding {
    public final TextView fundingDetailsCardCaption;
    public final LinkSimple fundingDetailsCardCta;
    public final TextView fundingDetailsCardHeading;
    public final TextView fundingDetailsCardNote;
    public final TextView fundingDetailsCardStatus;
    public final TextView fundingDetailsCardStatusDivider;
    public final MarkdownView fundingDetailsCardText;
    public final TextView fundingDetailsCardTitle;
    public final NotificationView fundingDetailsCardWarning;
    private final CardView rootView;

    private EntryFundingDetailsCardBinding(CardView cardView, TextView textView, LinkSimple linkSimple, TextView textView2, TextView textView3, TextView textView4, TextView textView5, MarkdownView markdownView, TextView textView6, NotificationView notificationView) {
        this.rootView = cardView;
        this.fundingDetailsCardCaption = textView;
        this.fundingDetailsCardCta = linkSimple;
        this.fundingDetailsCardHeading = textView2;
        this.fundingDetailsCardNote = textView3;
        this.fundingDetailsCardStatus = textView4;
        this.fundingDetailsCardStatusDivider = textView5;
        this.fundingDetailsCardText = markdownView;
        this.fundingDetailsCardTitle = textView6;
        this.fundingDetailsCardWarning = notificationView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryFundingDetailsCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryFundingDetailsCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_funding_details_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryFundingDetailsCardBinding bind(View view) {
        int i = R.id.fundingDetailsCardCaption;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.fundingDetailsCardCta;
            LinkSimple linkSimple = (LinkSimple) ViewBindings.findChildViewById(view, i);
            if (linkSimple != null) {
                i = R.id.fundingDetailsCardHeading;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.fundingDetailsCardNote;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.fundingDetailsCardStatus;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.fundingDetailsCardStatusDivider;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                i = R.id.fundingDetailsCardText;
                                MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                                if (markdownView != null) {
                                    i = R.id.fundingDetailsCardTitle;
                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView6 != null) {
                                        i = R.id.fundingDetailsCardWarning;
                                        NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                                        if (notificationView != null) {
                                            return new EntryFundingDetailsCardBinding((CardView) view, textView, linkSimple, textView2, textView3, textView4, textView5, markdownView, textView6, notificationView);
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
