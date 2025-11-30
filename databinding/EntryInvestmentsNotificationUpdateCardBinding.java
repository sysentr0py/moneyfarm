package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderIcon;

/* loaded from: classes9.dex */
public final class EntryInvestmentsNotificationUpdateCardBinding implements ViewBinding {
    public final ButtonSimple confirmCta;
    public final HeaderIcon header;
    private final CardView rootView;

    private EntryInvestmentsNotificationUpdateCardBinding(CardView cardView, ButtonSimple buttonSimple, HeaderIcon headerIcon) {
        this.rootView = cardView;
        this.confirmCta = buttonSimple;
        this.header = headerIcon;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static EntryInvestmentsNotificationUpdateCardBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryInvestmentsNotificationUpdateCardBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_investments_notification_update_card, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryInvestmentsNotificationUpdateCardBinding bind(View view) {
        int i = R.id.confirmCta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.header;
            HeaderIcon headerIcon = (HeaderIcon) ViewBindings.findChildViewById(view, i);
            if (headerIcon != null) {
                return new EntryInvestmentsNotificationUpdateCardBinding((CardView) view, buttonSimple, headerIcon);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
