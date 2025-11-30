package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FeatureList;

/* loaded from: classes9.dex */
public final class ScreenProductIntroPerformanceBottomSheetBinding implements ViewBinding {
    public final ButtonSimple performanceBottomSheetCta;
    public final FeatureList performanceBottomSheetMaximizedReturnsList;
    public final TextView performanceBottomSheetMaximizedReturnsListTitle;
    public final TextView performanceBottomSheetMaximizedReturnsSubtitle;
    public final TextView performanceBottomSheetMaximizedReturnsTitle;
    public final ChipGroup performanceBottomSheetTags;
    public final TextView performanceBottomSheetTrackRecordCaption;
    public final MarkdownView performanceBottomSheetTrackRecordMarkdown;
    public final LinearLayout performanceBottomSheetTrackRecordSource;
    public final TextView performanceBottomSheetTrackRecordSubtitle;
    public final TextView performanceBottomSheetTrackRecordTitle;
    private final NestedScrollView rootView;

    private ScreenProductIntroPerformanceBottomSheetBinding(NestedScrollView nestedScrollView, ButtonSimple buttonSimple, FeatureList featureList, TextView textView, TextView textView2, TextView textView3, ChipGroup chipGroup, TextView textView4, MarkdownView markdownView, LinearLayout linearLayout, TextView textView5, TextView textView6) {
        this.rootView = nestedScrollView;
        this.performanceBottomSheetCta = buttonSimple;
        this.performanceBottomSheetMaximizedReturnsList = featureList;
        this.performanceBottomSheetMaximizedReturnsListTitle = textView;
        this.performanceBottomSheetMaximizedReturnsSubtitle = textView2;
        this.performanceBottomSheetMaximizedReturnsTitle = textView3;
        this.performanceBottomSheetTags = chipGroup;
        this.performanceBottomSheetTrackRecordCaption = textView4;
        this.performanceBottomSheetTrackRecordMarkdown = markdownView;
        this.performanceBottomSheetTrackRecordSource = linearLayout;
        this.performanceBottomSheetTrackRecordSubtitle = textView5;
        this.performanceBottomSheetTrackRecordTitle = textView6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ScreenProductIntroPerformanceBottomSheetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ScreenProductIntroPerformanceBottomSheetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.screen_product_intro_performance_bottom_sheet, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static ScreenProductIntroPerformanceBottomSheetBinding bind(View view) {
        int i = R.id.performance_bottom_sheet_cta;
        ButtonSimple buttonSimple = (ButtonSimple) ViewBindings.findChildViewById(view, i);
        if (buttonSimple != null) {
            i = R.id.performance_bottom_sheet_maximized_returns_list;
            FeatureList featureList = (FeatureList) ViewBindings.findChildViewById(view, i);
            if (featureList != null) {
                i = R.id.performance_bottom_sheet_maximized_returns_list_title;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.performance_bottom_sheet_maximized_returns_subtitle;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.performance_bottom_sheet_maximized_returns_title;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.performance_bottom_sheet_tags;
                            ChipGroup chipGroup = (ChipGroup) ViewBindings.findChildViewById(view, i);
                            if (chipGroup != null) {
                                i = R.id.performance_bottom_sheet_track_record_caption;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    i = R.id.performance_bottom_sheet_track_record_markdown;
                                    MarkdownView markdownView = (MarkdownView) ViewBindings.findChildViewById(view, i);
                                    if (markdownView != null) {
                                        i = R.id.performance_bottom_sheet_track_record_source;
                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout != null) {
                                            i = R.id.performance_bottom_sheet_track_record_subtitle;
                                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView5 != null) {
                                                i = R.id.performance_bottom_sheet_track_record_title;
                                                TextView textView6 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView6 != null) {
                                                    return new ScreenProductIntroPerformanceBottomSheetBinding((NestedScrollView) view, buttonSimple, featureList, textView, textView2, textView3, chipGroup, textView4, markdownView, linearLayout, textView5, textView6);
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
