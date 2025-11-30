package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeroComponent;

/* loaded from: classes9.dex */
public final class ScreenInviteBinding implements ViewBinding {
    public final ButtonSimple inviteCTAShareLink;
    public final ButtonSimple inviteCTAShareQrCode;
    public final HeroComponent inviteHeroComponent;
    private final LinearLayout rootView;

    private ScreenInviteBinding(LinearLayout linearLayout, ButtonSimple buttonSimple, ButtonSimple buttonSimple2, HeroComponent heroComponent) {
        this.rootView = linearLayout;
        this.inviteCTAShareLink = buttonSimple;
        this.inviteCTAShareQrCode = buttonSimple2;
        this.inviteHeroComponent = heroComponent;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenInviteBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenInviteBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_invite, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenInviteBinding bind(View view) {
        int i = R.id.inviteCTAShareLink;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.inviteCTAShareQrCode;
            ButtonSimple buttonSimple2 = (ButtonSimple) ViewBindings.findChildViewById(view, i);
            if (buttonSimple2 != null) {
                i = R.id.inviteHeroComponent;
                HeroComponent heroComponent = (HeroComponent) ViewBindings.findChildViewById(view, i);
                if (heroComponent != null) {
                    return new ScreenInviteBinding((LinearLayout) view, buttonSimple, buttonSimple2, heroComponent);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
