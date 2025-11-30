package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;

/* loaded from: classes9.dex */
public final class ScreenPortfolioPreviewSippIllustrationContentBinding implements ViewBinding {
    public final TextView performanceDetailCardContentSippIllustrationSubtitle;
    public final TextView performanceDetailCardContentSippIllustrationTitle;
    private final LinearLayout rootView;
    public final EntryPortfolioPreviewSippIllustrationInfoBinding sippPotentialOutcomesAnnuityIncome;
    public final EntryPortfolioPreviewSippIllustrationInfoBinding sippPotentialOutcomesContribution;
    public final EntryPortfolioPreviewSippIllustrationInfoBinding sippPotentialOutcomesPensionWorth;
    public final EntryPortfolioPreviewSippIllustrationInfoBinding sippPotentialOutcomesTaxFree;

    private ScreenPortfolioPreviewSippIllustrationContentBinding(LinearLayout linearLayout, TextView textView, TextView textView2, EntryPortfolioPreviewSippIllustrationInfoBinding entryPortfolioPreviewSippIllustrationInfoBinding, EntryPortfolioPreviewSippIllustrationInfoBinding entryPortfolioPreviewSippIllustrationInfoBinding2, EntryPortfolioPreviewSippIllustrationInfoBinding entryPortfolioPreviewSippIllustrationInfoBinding3, EntryPortfolioPreviewSippIllustrationInfoBinding entryPortfolioPreviewSippIllustrationInfoBinding4) {
        this.rootView = linearLayout;
        this.performanceDetailCardContentSippIllustrationSubtitle = textView;
        this.performanceDetailCardContentSippIllustrationTitle = textView2;
        this.sippPotentialOutcomesAnnuityIncome = entryPortfolioPreviewSippIllustrationInfoBinding;
        this.sippPotentialOutcomesContribution = entryPortfolioPreviewSippIllustrationInfoBinding2;
        this.sippPotentialOutcomesPensionWorth = entryPortfolioPreviewSippIllustrationInfoBinding3;
        this.sippPotentialOutcomesTaxFree = entryPortfolioPreviewSippIllustrationInfoBinding4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ScreenPortfolioPreviewSippIllustrationContentBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenPortfolioPreviewSippIllustrationContentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_portfolio_preview_sipp_illustration_content, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenPortfolioPreviewSippIllustrationContentBinding bind(View view) {
        View findChildViewById;
        int i = R.id.performanceDetailCardContentSippIllustrationSubtitle;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.performanceDetailCardContentSippIllustrationTitle;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null && (findChildViewById = ViewBindings.findChildViewById(view, (i = R.id.sippPotentialOutcomesAnnuityIncome))) != null) {
                EntryPortfolioPreviewSippIllustrationInfoBinding bind = EntryPortfolioPreviewSippIllustrationInfoBinding.bind(findChildViewById);
                i = R.id.sippPotentialOutcomesContribution;
                View findChildViewById2 = ViewBindings.findChildViewById(view, i);
                if (findChildViewById2 != null) {
                    EntryPortfolioPreviewSippIllustrationInfoBinding bind2 = EntryPortfolioPreviewSippIllustrationInfoBinding.bind(findChildViewById2);
                    i = R.id.sippPotentialOutcomesPensionWorth;
                    View findChildViewById3 = ViewBindings.findChildViewById(view, i);
                    if (findChildViewById3 != null) {
                        EntryPortfolioPreviewSippIllustrationInfoBinding bind3 = EntryPortfolioPreviewSippIllustrationInfoBinding.bind(findChildViewById3);
                        i = R.id.sippPotentialOutcomesTaxFree;
                        View findChildViewById4 = ViewBindings.findChildViewById(view, i);
                        if (findChildViewById4 != null) {
                            return new ScreenPortfolioPreviewSippIllustrationContentBinding((LinearLayout) view, textView, textView2, bind, bind2, bind3, EntryPortfolioPreviewSippIllustrationInfoBinding.bind(findChildViewById4));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
