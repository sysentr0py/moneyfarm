package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.moneyfarm.ui.InfoSmallCard;

/* loaded from: classes9.dex */
public final class EntryAdviceCentreContactUsBinding implements ViewBinding {
    public final InfoSmallCard contactUsCard;
    private final LinearLayout rootView;

    private EntryAdviceCentreContactUsBinding(LinearLayout linearLayout, InfoSmallCard infoSmallCard) {
        this.rootView = linearLayout;
        this.contactUsCard = infoSmallCard;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EntryAdviceCentreContactUsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryAdviceCentreContactUsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_advice_centre_contact_us, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryAdviceCentreContactUsBinding bind(View view) {
        int i = R.id.contactUsCard;
        InfoSmallCard infoSmallCard = (InfoSmallCard) ViewBindings.findChildViewById(view, i);
        if (infoSmallCard != null) {
            return new EntryAdviceCentreContactUsBinding((LinearLayout) view, infoSmallCard);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
