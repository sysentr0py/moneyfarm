package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FullScreenErrorState;
import com.moneyfarm.ui.HeroComponent;
import com.moneyfarm.ui.common.ContentCard;

/* loaded from: classes9.dex */
public final class ScreenJisaThirdPartyContributionsBinding implements ViewBinding {
    public final ButtonSimple bankTransferDetailsShareLink;
    public final ContentCard contentCardDetails;
    public final TextView detailsText;
    public final TextView detailsTitle;
    public final FullScreenErrorState errorState;
    public final HeroComponent jisaHeroComponent;
    private final ConstraintLayout rootView;
    public final JisaThirdPartyContributionsSkeletonBinding skeleton;
    public final Toolbar toolbar;

    private ScreenJisaThirdPartyContributionsBinding(ConstraintLayout constraintLayout, ButtonSimple buttonSimple, ContentCard contentCard, TextView textView, TextView textView2, FullScreenErrorState fullScreenErrorState, HeroComponent heroComponent, JisaThirdPartyContributionsSkeletonBinding jisaThirdPartyContributionsSkeletonBinding, Toolbar toolbar) {
        this.rootView = constraintLayout;
        this.bankTransferDetailsShareLink = buttonSimple;
        this.contentCardDetails = contentCard;
        this.detailsText = textView;
        this.detailsTitle = textView2;
        this.errorState = fullScreenErrorState;
        this.jisaHeroComponent = heroComponent;
        this.skeleton = jisaThirdPartyContributionsSkeletonBinding;
        this.toolbar = toolbar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ScreenJisaThirdPartyContributionsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenJisaThirdPartyContributionsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_jisa_third_party_contributions, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenJisaThirdPartyContributionsBinding bind(View view) {
        View findChildViewById;
        int i = R.id.bankTransferDetailsShareLink;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.contentCardDetails;
            ContentCard contentCard = (ContentCard) ViewBindings.findChildViewById(view, i);
            if (contentCard != null) {
                i = R.id.detailsText;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.detailsTitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.errorState;
                        FullScreenErrorState fullScreenErrorState = (FullScreenErrorState) ViewBindings.findChildViewById(view, i);
                        if (fullScreenErrorState != null) {
                            i = R.id.jisaHeroComponent;
                            HeroComponent heroComponent = (HeroComponent) ViewBindings.findChildViewById(view, i);
                            if (heroComponent != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.skeleton))) != null) {
                                JisaThirdPartyContributionsSkeletonBinding bind = JisaThirdPartyContributionsSkeletonBinding.bind(findChildViewById);
                                i = R.id.toolbar;
                                Toolbar toolbar = (Toolbar) ViewBindings.findChildViewById(view, i);
                                if (toolbar != null) {
                                    return new ScreenJisaThirdPartyContributionsBinding((ConstraintLayout) view, buttonSimple, contentCard, textView, textView2, fullScreenErrorState, heroComponent, bind, toolbar);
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
