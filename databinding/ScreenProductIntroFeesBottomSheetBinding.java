package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.InfoSmallCard;
import com.moneyfarm.ui.Table;

/* loaded from: classes9.dex */
public final class ScreenProductIntroFeesBottomSheetBinding implements ViewBinding {
    public final LinearLayout feesBottomSheetComparison;
    public final MarkdownView feesBottomSheetComparisonMarkdown;
    public final TextView feesBottomSheetComparisonSubtitle;
    public final TextView feesBottomSheetComparisonTitle;
    public final ButtonSimple feesBottomSheetCta;
    public final ComposeView feesBottomSheetCustomContent;
    public final FeatureList feesBottomSheetFeatures;
    public final TextView feesBottomSheetFeaturesTitle;
    public final TextView feesBottomSheetFooter;
    public final LinearLayout feesBottomSheetHeading;
    public final TextView feesBottomSheetHeadingSubtitle;
    public final TextView feesBottomSheetHeadingTitle;
    public final LinearLayout feesBottomSheetLinks;
    public final InfoSmallCard feesBottomSheetMgm;
    public final TextView feesBottomSheetSubtitle;
    public final Table feesBottomSheetTable;
    public final ComposeView feesBottomSheetTabsHolder;
    public final ChipGroup feesBottomSheetTags;
    public final TextView feesBottomSheetTitle;
    private final NestedScrollView rootView;

    private ScreenProductIntroFeesBottomSheetBinding(NestedScrollView nestedScrollView, LinearLayout linearLayout, MarkdownView markdownView, TextView textView, TextView textView2, ButtonSimple buttonSimple, ComposeView composeView, FeatureList featureList, TextView textView3, TextView textView4, LinearLayout linearLayout2, TextView textView5, TextView textView6, LinearLayout linearLayout3, InfoSmallCard infoSmallCard, TextView textView7, Table table, ComposeView composeView2, ChipGroup chipGroup, TextView textView8) {
        this.rootView = nestedScrollView;
        this.feesBottomSheetComparison = linearLayout;
        this.feesBottomSheetComparisonMarkdown = markdownView;
        this.feesBottomSheetComparisonSubtitle = textView;
        this.feesBottomSheetComparisonTitle = textView2;
        this.feesBottomSheetCta = buttonSimple;
        this.feesBottomSheetCustomContent = composeView;
        this.feesBottomSheetFeatures = featureList;
        this.feesBottomSheetFeaturesTitle = textView3;
        this.feesBottomSheetFooter = textView4;
        this.feesBottomSheetHeading = linearLayout2;
        this.feesBottomSheetHeadingSubtitle = textView5;
        this.feesBottomSheetHeadingTitle = textView6;
        this.feesBottomSheetLinks = linearLayout3;
        this.feesBottomSheetMgm = infoSmallCard;
        this.feesBottomSheetSubtitle = textView7;
        this.feesBottomSheetTable = table;
        this.feesBottomSheetTabsHolder = composeView2;
        this.feesBottomSheetTags = chipGroup;
        this.feesBottomSheetTitle = textView8;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenProductIntroFeesBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenProductIntroFeesBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_product_intro_fees_bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenProductIntroFeesBottomSheetBinding bind(View view) {
        int i = R.id.fees_bottom_sheet_comparison;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.fees_bottom_sheet_comparison_markdown;
            MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
            if (markdownView != null) {
                i = R.id.fees_bottom_sheet_comparison_subtitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.fees_bottom_sheet_comparison_title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.fees_bottom_sheet_cta;
                        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
                        if (buttonSimple != null) {
                            i = R.id.fees_bottom_sheet_custom_content;
                            ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                            if (composeView != null) {
                                i = R.id.fees_bottom_sheet_features;
                                FeatureList featureList = (FeatureList) ViewBindings.findChildViewById(view, i);
                                if (featureList != null) {
                                    i = R.id.fees_bottom_sheet_features_title;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.fees_bottom_sheet_footer;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            i = R.id.fees_bottom_sheet_heading;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.fees_bottom_sheet_heading_subtitle;
                                                TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView5 != null) {
                                                    i = R.id.fees_bottom_sheet_heading_title;
                                                    TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView6 != null) {
                                                        i = R.id.fees_bottom_sheet_links;
                                                        LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                        if (linearLayout3 != null) {
                                                            i = R.id.fees_bottom_sheet_mgm;
                                                            InfoSmallCard infoSmallCard = (InfoSmallCard) ViewBindings.findChildViewById(view, i);
                                                            if (infoSmallCard != null) {
                                                                i = R.id.fees_bottom_sheet_subtitle;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                if (textView7 != null) {
                                                                    i = R.id.fees_bottom_sheet_table;
                                                                    Table table = (Table) ViewBindings.findChildViewById(view, i);
                                                                    if (table != null) {
                                                                        i = R.id.fees_bottom_sheet_tabs_holder;
                                                                        ComposeView composeView2 = (ComposeView) ViewBindings.findChildViewById(view, i);
                                                                        if (composeView2 != null) {
                                                                            i = R.id.fees_bottom_sheet_tags;
                                                                            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
                                                                            if (chipGroup != null) {
                                                                                i = R.id.fees_bottom_sheet_title;
                                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(view, i);
                                                                                if (textView8 != null) {
                                                                                    return new ScreenProductIntroFeesBottomSheetBinding((NestedScrollView) view, linearLayout, markdownView, textView, textView2, buttonSimple, composeView, featureList, textView3, textView4, linearLayout2, textView5, textView6, linearLayout3, infoSmallCard, textView7, table, composeView2, chipGroup, textView8);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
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
