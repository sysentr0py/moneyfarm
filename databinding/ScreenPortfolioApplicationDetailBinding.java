package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ui.ButtonSimple;

/* loaded from: classes9.dex */
public final class ScreenPortfolioApplicationDetailBinding implements ViewBinding {
    public final CardView portfolioApplicationCard;
    public final ButtonSimple portfolioApplicationCta;
    public final ImageView portfolioApplicationIllustration;
    public final NotificationView portfolioApplicationNotification;
    public final TextView portfolioApplicationText;
    public final TextView portfolioApplicationTitle;
    private final ConstraintLayout rootView;
    public final Toolbar toolbar;

    private ScreenPortfolioApplicationDetailBinding(ConstraintLayout constraintLayout, CardView cardView, ButtonSimple buttonSimple, ImageView imageView, NotificationView notificationView, TextView textView, TextView textView2, Toolbar toolbar) {
        this.rootView = constraintLayout;
        this.portfolioApplicationCard = cardView;
        this.portfolioApplicationCta = buttonSimple;
        this.portfolioApplicationIllustration = imageView;
        this.portfolioApplicationNotification = notificationView;
        this.portfolioApplicationText = textView;
        this.portfolioApplicationTitle = textView2;
        this.toolbar = toolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioApplicationDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioApplicationDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_application_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioApplicationDetailBinding bind(View view) {
        int i = R.id.portfolio_application_card;
        CardView cardView = (CardView) ViewBindings.findChildViewById(view, i);
        if (cardView != null) {
            i = R.id.portfolio_application_cta;
            ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple != null) {
                i = R.id.portfolio_application_illustration;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.portfolio_application_notification;
                    NotificationView notificationView = (NotificationView) ViewBindings.findChildViewById(view, i);
                    if (notificationView != null) {
                        i = R.id.portfolio_application_text;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.portfolio_application_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.toolbar;
                                Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                                if (toolbar != null) {
                                    return new ScreenPortfolioApplicationDetailBinding((ConstraintLayout) view, cardView, buttonSimple, imageView, notificationView, textView, textView2, toolbar);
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
