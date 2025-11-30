package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.moneyfarm.R;
import com.moneyfarm.ui.StoryCardsSlider;

/* loaded from: classes9.dex */
public final class EntryLifeInsuranceProposalStoriesBinding implements ViewBinding {
    private final StoryCardsSlider rootView;
    public final StoryCardsSlider storySlider;

    private EntryLifeInsuranceProposalStoriesBinding(StoryCardsSlider storyCardsSlider, StoryCardsSlider storyCardsSlider2) {
        this.rootView = storyCardsSlider;
        this.storySlider = storyCardsSlider2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public StoryCardsSlider getRoot() {
        return this.rootView;
    }

    public static EntryLifeInsuranceProposalStoriesBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static EntryLifeInsuranceProposalStoriesBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.entry_life_insurance_proposal_stories, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static EntryLifeInsuranceProposalStoriesBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        StoryCardsSlider storyCardsSlider = (StoryCardsSlider) view;
        return new EntryLifeInsuranceProposalStoriesBinding(storyCardsSlider, storyCardsSlider);
    }
}
